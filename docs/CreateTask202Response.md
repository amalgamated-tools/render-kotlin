
# CreateTask202Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **taskId** | **kotlin.String** |  |  |
| **status** | [**inline**](#Status) |  |  |
| **input** | [**kotlin.Any**](.md) | Input data for a task. Can be either an array (for positional arguments) or an object (for named parameters). |  |
| **parentTaskRunId** | **kotlin.String** |  |  |
| **rootTaskRunId** | **kotlin.String** |  |  |
| **retries** | **kotlin.Int** |  |  |
| **attempts** | [**kotlin.collections.List&lt;CreateTask202ResponseAttemptsInner&gt;**](CreateTask202ResponseAttemptsInner.md) |  |  |
| **results** | [**kotlin.collections.List&lt;kotlin.Any&gt;**](kotlin.Any.md) |  |  [optional] |
| **error** | **kotlin.String** | Error message if the task run failed. |  [optional] |
| **startedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **completedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **parentTaskAttempt** | **kotlin.Int** | The 0-indexed attempt of the parent task run that spawned this task run. Omitted for root task runs and for task runs created before this field was introduced. |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | pending, running, completed, succeeded, failed, canceled, paused, suspended, sleeping |



