
# KeyValueDetailMaintenance

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **type** | **kotlin.String** |  |  |
| **scheduledAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **state** | [**inline**](#State) |  |  |
| **pendingMaintenanceBy** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | If present, the maintenance run cannot be scheduled for later than this date-time. |  [optional] |


<a id="State"></a>
## Enum: state
| Name | Value |
| ---- | ----- |
| state | scheduled, in_progress, user_fix_required, cancelled, succeeded, failed |



