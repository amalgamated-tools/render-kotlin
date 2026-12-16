
# UpdateBuildSourceRequestGit

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **branch** | **kotlin.String** |  |  [optional] |
| **buildCommand** | **kotlin.String** |  |  [optional] |
| **buildFilter** | [**ListBuildSources200ResponseInnerBuildSourceGitBuildFilter**](ListBuildSources200ResponseInnerBuildSourceGitBuildFilter.md) |  |  [optional] |
| **dockerContext** | **kotlin.String** | Directory passed to &#x60;docker build&#x60; as the build context, relative to the repository root. Only valid for the &#x60;docker&#x60; runtime.  |  [optional] |
| **dockerfilePath** | **kotlin.String** |  |  [optional] |
| **runtime** | [**inline**](#Runtime) | Build runtime for the build source. Static sites are not supported for build sources.  |  [optional] |
| **registryCredentialId** | **kotlin.String** | Optional reference to the registry credential for this build. Omit the field to leave the stored credential unchanged; send an empty string to clear it.  |  [optional] |
| **region** | [**inline**](#Region) | Region for the build. Honored only when this PATCH performs an image→build transition; rejected on a pure build patch (the cluster is pinned for an existing build), and must match the prior build region when switching back to build after time as an external image. Defaults to \&quot;oregon\&quot; for first-time builds.  |  [optional] |
| **repoUrl** | **kotlin.String** |  |  [optional] |
| **rootDir** | **kotlin.String** |  |  [optional] |


<a id="Runtime"></a>
## Enum: runtime
| Name | Value |
| ---- | ----- |
| runtime | docker, elixir, go, node, python, ruby, rust |


<a id="Region"></a>
## Enum: region
| Name | Value |
| ---- | ----- |
| region | frankfurt, oregon, ohio, singapore, virginia |



