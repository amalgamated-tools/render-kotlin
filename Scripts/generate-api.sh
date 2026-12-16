#!/bin/bash
# Fetch the pinned patched spec from render-openapi and regenerate the Kotlin client.
#
# The spec patches live in amalgamated-tools/render-openapi, shared with the other SDKs. This repo
# pins one of its releases in render-openapi.version and generates from that release's
# openapi-kotlin.json, the variant of the spec that openapi-generator's Kotlin client can read. Both
# the spec and the generated Kotlin are committed, so an update turns into two reviewable diffs
# rather than a surprise break.
#
# Needs Docker. The generator image is pinned, by tag and digest, in Scripts/GENERATOR_VERSION.
#
# Usage: Scripts/generate-api.sh [release-tag]   (defaults to the pinned tag)
set -euo pipefail

PKG="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
SPEC="$PKG/openapi-kotlin.json"
TAG="${1:-$(tr -d '[:space:]' < "$PKG/render-openapi.version")}"
PACKAGE=io.github.amalgamatedtools.render
SRC="$PKG/src/main/kotlin/${PACKAGE//.//}"

# The generator image isn't a Docker official image, so it comes from mirror.gcr.io, Google's cache
# of Docker Hub, with Docker Hub as the fallback. Pulls from Docker Hub without a login are rate
# limited on shared CI runners.
source "$PKG/Scripts/pull-image.sh"
GENERATOR_VERSION="$(tr -d '[:space:]' < "$PKG/Scripts/GENERATOR_VERSION")"
IMAGE=$(pull_image "mirror.gcr.io/openapitools/openapi-generator-cli:$GENERATOR_VERSION" \
  "openapitools/openapi-generator-cli:$GENERATOR_VERSION")

echo "==> Downloading render-openapi $TAG"
curl -sSfL -o "$SPEC" \
  "https://github.com/amalgamated-tools/render-openapi/releases/download/$TAG/openapi-kotlin.json"
echo "$TAG" > "$PKG/render-openapi.version"

echo "==> Generating Kotlin client"
# The generator writes a whole Gradle project. Only the sources and docs/ are kept; this repo's own
# build.gradle.kts declares the dependencies, and the check below makes sure they still cover what
# the generated code needs. enumUnknownDefaultCase=true is what render-openapi's openapi-kotlin.json
# expects: a value Render adds later to a closed enum decodes as unknown_default_open_api instead
# of failing. Run as the calling user so the generated files belong to them.
TMP="$(mktemp -d)"
trap 'rm -rf "$TMP"' EXIT
if ! docker run --rm --user "$(id -u):$(id -g)" -v "$SPEC:/spec.json:ro" -v "$TMP:/out" "$IMAGE" \
  generate -i /spec.json -g kotlin -o /out/client \
  --additional-properties="packageName=$PACKAGE,enumUnknownDefaultCase=true" \
  >"$TMP/generator.log" 2>&1; then
  tail -n 40 "$TMP/generator.log" >&2
  echo "error: openapi-generator couldn't generate a Kotlin client from openapi-kotlin.json" >&2
  exit 1
fi

# Replace everything generated last time. RenderClient.kt is hand-written and kept.
rm -rf "$PKG/docs" "$SRC/apis" "$SRC/models" "$SRC/infrastructure"
cp -R "$TMP/client/docs" "$PKG/docs"
for dir in apis models infrastructure; do
  cp -R "$TMP/client/src/main/kotlin/${PACKAGE//.//}/$dir" "$SRC/$dir"
done

# The Kotlin plugin version and each dependency of the generated project, as group:artifact:version,
# must be declared in build.gradle.kts with the same version.
KOTLIN="$(sed -n "s/^ *ext.kotlin_version = '\(.*\)'/\1/p" "$TMP/client/build.gradle")"
if ! grep -qF "kotlin(\"jvm\") version \"$KOTLIN\"" "$PKG/build.gradle.kts"; then
  echo "error: the generated code now targets Kotlin $KOTLIN; update the plugin in build.gradle.kts" >&2
  exit 1
fi
for dep in $(sed -n 's/^ *implementation "\([^"]*\)".*/\1/p' "$TMP/client/build.gradle"); do
  dep="${dep//\$kotlin_version/$KOTLIN}"
  if ! grep -qF "\"$dep\"" "$PKG/build.gradle.kts"; then
    echo "error: the generated code now needs $dep; add it to build.gradle.kts" >&2
    exit 1
  fi
done

echo "==> Generated: $(find "$SRC" -name '*.kt' | wc -l | tr -d ' ') Kotlin files"
echo "==> Done. Review with: git diff --stat"
