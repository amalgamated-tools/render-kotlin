
# ScheduleWithCursorSchedule

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **workflowId** | **kotlin.String** |  |  |
| **taskName** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **cronExpression** | **kotlin.String** | A standard five-field cron expression: minute, hour, day of month, month, and day of week. Evaluated in UTC. |  |
| **input** | [**kotlin.Any**](.md) | Input data for a task. Can be either an array (for positional arguments) or an object (for named parameters). |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **description** | **kotlin.String** |  |  [optional] |
| **nextRunAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | When the schedule next runs. Absent if it has no future run. |  [optional] |
| **lastDispatchError** | **kotlin.String** | Why the schedule most recently failed to start a run. |  [optional] |
| **lastDispatchErrorAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | When the schedule most recently failed to start a run. |  [optional] |



