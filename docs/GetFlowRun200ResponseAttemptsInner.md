
# GetFlowRun200ResponseAttemptsInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **attempt** | **kotlin.Int** | The 0-indexed attempt number. |  |
| **status** | [**inline**](#Status) | The status of a flow run. |  |
| **startedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **completedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **error** | **kotlin.String** | Error message if the attempt failed. |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | pending, running, succeeded, failed, canceled, paused, suspended, sleeping |



