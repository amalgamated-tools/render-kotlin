
# ListBuildSources200ResponseInnerBuildSourceGit

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **runtime** | **kotlin.String** | Free text: see Scripts/build-source-quirks.py. |  |
| **branch** | **kotlin.String** |  |  [optional] |
| **buildCommand** | **kotlin.String** |  |  [optional] |
| **buildFilter** | [**ListBuildSources200ResponseInnerBuildSourceGitBuildFilter**](ListBuildSources200ResponseInnerBuildSourceGitBuildFilter.md) |  |  [optional] |
| **dockerContext** | **kotlin.String** | Directory passed to &#x60;docker build&#x60; as the build context, relative to the repository root. Only valid for the &#x60;docker&#x60; runtime. Defaults to \&quot;.\&quot;.  |  [optional] |
| **dockerfilePath** | **kotlin.String** |  |  [optional] |
| **registryCredentialId** | **kotlin.String** |  |  [optional] |
| **region** | **kotlin.String** | Free text: see Scripts/build-source-quirks.py. |  [optional] |
| **repoUrl** | **kotlin.String** |  |  [optional] |
| **rootDir** | **kotlin.String** |  |  [optional] |



