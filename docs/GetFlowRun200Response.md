
# GetFlowRun200Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **flowId** | **kotlin.String** |  |  |
| **status** | [**inline**](#Status) | The status of a flow run. |  |
| **input** | [**kotlin.Any**](.md) | Input data for a flow. Can be either an array (for positional arguments) or an object (for named parameters). |  |
| **results** | [**kotlin.collections.List&lt;kotlin.Any&gt;**](kotlin.Any.md) |  |  |
| **attempts** | [**kotlin.collections.List&lt;GetFlowRun200ResponseAttemptsInner&gt;**](GetFlowRun200ResponseAttemptsInner.md) | The flow run&#39;s attempts. A flow run gets a new attempt when it resumes after its process is interrupted; it replays completed steps instead of rerunning them. |  |
| **startedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **completedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **error** | **kotlin.String** | Error message if the flow run failed. |  [optional] |
| **errorDetails** | [**GetFlowRun200ResponseErrorDetails**](GetFlowRun200ResponseErrorDetails.md) |  |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | pending, running, succeeded, failed, canceled, paused, suspended, sleeping |



