# render-kotlin

A Kotlin client for the [Render public API](https://api-docs.render.com), for the JVM.

> **Unofficial.** This project is not made, endorsed or supported by Render. For Render's official
> SDKs (currently TypeScript and Python), see [render-oss/sdk](https://github.com/render-oss/sdk).

The client is generated from Render's OpenAPI spec with
[openapi-generator](https://openapi-generator.tech)'s Kotlin generator, using OkHttp and Moshi.
Each group of operations is a class such as `ServicesApi`, and each schema is a model class. A thin
hand-written layer, `RenderClient`, sets up bearer-token auth.

## Requirements

- JDK 17 or later

## Installation

The library isn't on Maven Central yet. Depend on a tag or commit through
[JitPack](https://jitpack.io):

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://jitpack.io")
    }
}

// build.gradle.kts
dependencies {
    implementation("com.github.amalgamated-tools:render-kotlin:<tag or commit>")
}
```

## Usage

```kotlin
import io.github.amalgamatedtools.render.RenderClient
import io.github.amalgamatedtools.render.apis.ServicesApi

val render = RenderClient(System.getenv("RENDER_API_KEY"))

val services = render.api<ServicesApi>().listServices(limit = 20)
services.forEach { println(it.service.name) }
```

`render.api<ServicesApi>()` is shorthand for `ServicesApi(render.baseUrl, render.httpClient)`.
Each `RenderClient` has its own OkHttp client carrying its key, so clients with different keys don't
share state. Pass `baseUrl` to point a client somewhere other than `https://api.render.com/v1`, and
`httpClient` to build on an OkHttp client of your own, for its timeouts, interceptors or connection
pool.

A response with an error status throws `ClientException` (4xx) or `ServerException` (5xx), with the
status in `statusCode`. The raw body is in `(e.response as ClientError<*>).body`.

`docs/` has a page for every API class and model, generated with the client.
`examples/ListServices.kt` walks every page of services. It's read-only:

```sh
RENDER_API_KEY=rnd_… ./gradlew runExample
```

## What to watch for

The client is generated from `openapi-kotlin.json`, a variant of the spec that openapi-generator's
Kotlin client can read. It differs from Render's spec in ways you can see in the generated types:

- The `input` field of task and flow runs is `Any?`, because the API sends either an array or an
  object there. Expect a `List<*>` or a `Map<*, *>`.
- An open enum, such as a sandbox's `plan`, is a `String`, so a value Render adds later is kept as
  sent. A value Render adds later to a closed enum decodes as `unknown_default_open_api` instead of
  failing.
- A union of object types, such as a service's `serviceDetails`, is one class with every member's
  fields, and only the fields every member requires are non-null.
- Fields have no default values. Leaving one out sends nothing, so an update changes only what you
  set, and Render applies its own defaults.

Some list endpoints (`GET /workflows`, `/workflowversions`, `/tasks`, `/logs/streams/resource` and
`/metrics/filters/path`) return `null` instead of an empty list. The generated methods return a
non-null `List`, so `RenderClient`'s OkHttp client turns that `null` into `[]`. An API class built
with an OkHttp client that didn't come from `RenderClient` throws a `NullPointerException` there.

See [render-openapi's README](https://github.com/amalgamated-tools/render-openapi#using-it) for
the other ways the patched spec differs from Render's.

## How the client is generated

Render's spec doesn't always match what the live API sends. The fixes live in
[render-openapi](https://github.com/amalgamated-tools/render-openapi), which patches the spec and
publishes it as dated releases shared by every SDK. This repo pins one release in
`render-openapi.version`. `Scripts/generate-api.sh` downloads that release's `openapi-kotlin.json`
and generates `src/main/kotlin/…/{apis,models,infrastructure}` and `docs/` from it, with the
generator image pinned in `Scripts/GENERATOR_VERSION`. The spec and the generated code are both
committed, so an update shows up as a reviewable diff. `RenderClient.kt` is the only hand-written
file under `src/main`.

The generator writes its own Gradle build, which isn't kept. `build.gradle.kts` declares the same
dependencies, and `Scripts/generate-api.sh` fails if the generated code needs one it doesn't
declare or a different version.

Regenerating needs Docker:

```sh
Scripts/generate-api.sh               # pinned release
Scripts/generate-api.sh 2026.12.20    # a specific release; updates the pin
./gradlew build
```

CI builds and tests on JDK 17 and 21, and fails if the generated code or `docs/` doesn't match what
the script generates. A scheduled workflow checks for a newer render-openapi release every day
and, if there is one, opens a pull request with the new operations listed and the build result.

## License

[MIT](LICENSE)
