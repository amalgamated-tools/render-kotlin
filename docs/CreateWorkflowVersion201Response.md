
# CreateWorkflowVersion201Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **workflowId** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **status** | [**inline**](#Status) |  |  |
| **commitId** | **kotlin.String** | The full Git commit ID used to build this workflow version. Omitted for image-backed versions. |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | created, building, registering, build_failed, registration_failed, ready |



