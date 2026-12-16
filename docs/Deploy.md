
# Deploy

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **buildId** | **kotlin.String** | The ID of the build this deploy shipped. Only present for deploys of a build from a Build Source. |  [optional] |
| **commit** | [**DeployCommit**](DeployCommit.md) |  |  [optional] |
| **image** | [**DeployImage**](DeployImage.md) |  |  [optional] |
| **status** | [**DeployStatus**](DeployStatus.md) |  |  [optional] |
| **trigger** | [**inline**](#Trigger) |  |  [optional] |
| **startedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **finishedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |


<a id="Trigger"></a>
## Enum: trigger
| Name | Value |
| ---- | ----- |
| trigger | api, blueprint_sync, deploy_hook, deployed_by_render, manual, other, new_commit, rollback, service_resumed, service_updated |



