
# AuditLog

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | Unique identifier for the audit log entry |  |
| **timestamp** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | When the event occurred (ISO 8601 format) |  |
| **event** | **kotlin.String** | The type of event, such as CreateServerEvent. Free text: see Scripts/workspace-quirks.py. |  |
| **status** | **kotlin.String** | success or error. Free text: see Scripts/workspace-quirks.py. |  |
| **actor** | [**AuditLogActor**](AuditLogActor.md) |  |  |
| **metadata** | **kotlin.collections.Map&lt;kotlin.String, kotlin.String&gt;** | Additional context information about the event |  |



