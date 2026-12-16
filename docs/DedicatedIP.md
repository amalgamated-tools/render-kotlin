
# DedicatedIP

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | Unique identifier for this dedicated IP set. |  |
| **name** | **kotlin.String** | Descriptive name for this dedicated IP set. |  |
| **description** | **kotlin.String** | Free-form description for this dedicated IP set. |  |
| **ownerId** | **kotlin.String** | The ID of the workspace that owns this dedicated IP set. |  |
| **region** | **kotlin.String** | Free text: see Scripts/registry-ip-quirks.py. |  |
| **environmentIds** | **kotlin.collections.List&lt;kotlin.String&gt;** | Environments this dedicated IP set applies to. If empty, it applies to all services in the workspace within its region.  |  |
| **ips** | **kotlin.collections.List&lt;kotlin.String&gt;** | The IPv4 addresses assigned to this dedicated IP set.  |  |
| **status** | **kotlin.String** | Free text: see Scripts/registry-ip-quirks.py. |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | Time the dedicated IP set was created. |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | Time the dedicated IP set was last updated. |  [optional] |



