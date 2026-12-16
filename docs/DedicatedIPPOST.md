
# DedicatedIPPOST

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** | Name for the dedicated IP set. |  |
| **ownerId** | **kotlin.String** | The ID of the workspace that will own this dedicated IP set. |  |
| **region** | [**Region**](Region.md) |  |  |
| **description** | **kotlin.String** | Free-form description for the dedicated IP set. |  [optional] |
| **environmentIds** | **kotlin.collections.List&lt;kotlin.String&gt;** | Environments to scope the dedicated IP set to. If omitted or empty, it applies to all services in the workspace within its region.  |  [optional] |



