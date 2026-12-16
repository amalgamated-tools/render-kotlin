
# TaskRunWithCursorTaskRunAttemptsInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **attempt** | **kotlin.Int** | The 0-indexed attempt number. |  |
| **status** | [**inline**](#Status) |  |  |
| **startedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **taskRunId** | **kotlin.String** | The ID of the task run this attempt belongs to. |  [optional] |
| **enqueuedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **completedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | pending, running, completed, succeeded, failed, canceled, paused, suspended, sleeping |



