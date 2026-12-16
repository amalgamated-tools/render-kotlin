
# CreateBuildSourceRequestGit

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **runtime** | [**inline**](#Runtime) | Build runtime for the build source. Static sites are not supported for build sources.  |  |
| **branch** | **kotlin.String** |  |  [optional] |
| **buildCommand** | **kotlin.String** |  |  [optional] |
| **buildFilter** | [**ListBuildSources200ResponseInnerBuildSourceGitBuildFilter**](ListBuildSources200ResponseInnerBuildSourceGitBuildFilter.md) |  |  [optional] |
| **dockerContext** | **kotlin.String** | Directory passed to &#x60;docker build&#x60; as the build context, relative to the repository root. Only valid for the &#x60;docker&#x60; runtime. Defaults to \&quot;.\&quot;.  |  [optional] |
| **dockerfilePath** | **kotlin.String** |  |  [optional] |
| **registryCredentialId** | **kotlin.String** |  |  [optional] |
| **region** | [**inline**](#Region) | Defaults to \&quot;oregon\&quot; |  [optional] |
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



