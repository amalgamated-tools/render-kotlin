
# ListMaintenance200ResponseInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **type** | **kotlin.String** |  |  |
| **scheduledAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **state** | **kotlin.String** | scheduled, in_progress, user_fix_required, cancelled, succeeded or failed. Free text: see Scripts/maintenance-quirks.py. |  |
| **resourceId** | **kotlin.String** | The Id of a resource that can undergo maintenance (Id of a service, a Postgres instance, or a Redis instance) |  |
| **pendingMaintenanceBy** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | If present, the maintenance run cannot be scheduled for later than this date-time. |  [optional] |



