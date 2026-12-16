
# CreateBuildSourceRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **projectId** | **kotlin.String** |  |  [optional] |
| **git** | [**CreateBuildSourceRequestGit**](CreateBuildSourceRequestGit.md) |  |  [optional] |
| **image** | [**CreateBuildSourceRequestImage**](CreateBuildSourceRequestImage.md) |  |  [optional] |
| **serviceIds** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  [optional] |
| **envVars** | [**kotlin.collections.List&lt;UpdateEnvVarsForServiceRequestInner&gt;**](UpdateEnvVarsForServiceRequestInner.md) |  |  [optional] |
| **secretFiles** | [**kotlin.collections.List&lt;UpdateSecretFilesForServiceRequestInner&gt;**](UpdateSecretFilesForServiceRequestInner.md) | Secret files for the build source&#39;s build. Only valid for &#x60;git&#x60; sources.  |  [optional] |
| **envGroupIds** | **kotlin.collections.List&lt;kotlin.String&gt;** | IDs of env groups to link to the build source. Only valid for &#x60;git&#x60; sources; env groups must belong to the same workspace and must not be scoped to an environment.  |  [optional] |



