
# CreateSandboxBuildRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** | The name used to select this image when creating a sandbox, between 1 and 255 characters. Can&#39;t start with &#x60;sbb-&#x60;, the prefix reserved for build IDs. Multiple builds can share a name. |  |
| **sourceImage** | **kotlin.String** | The container image to convert, specified by tag or digest. |  |
| **registryCredential** | [**CreateSandboxBuildRequestRegistryCredential**](CreateSandboxBuildRequestRegistryCredential.md) |  |  [optional] |



