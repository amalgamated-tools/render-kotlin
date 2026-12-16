
# RetrieveBlueprint200Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **ownerId** | **kotlin.String** | ID of the workspace that owns this Blueprint. |  |
| **name** | **kotlin.String** |  |  |
| **status** | **kotlin.String** | A Blueprint has status &#x60;created&#x60; until its first Sync is approved. Free text: see Scripts/blueprint-quirks.py. |  |
| **autoSync** | **kotlin.Boolean** | Configuration value that controls whether or not this blueprint will be re-synced on each git push to the configured branch. Even when true, autoSync will not apply when the blueprint has the Created status, which indicates its first sync has not yet been approved. Other conditions, such as a locked workspace, can also prevent automatic syncing even when this is true.  |  |
| **repo** | **kotlin.String** |  |  |
| **branch** | **kotlin.String** |  |  |
| **path** | **kotlin.String** | Path to the Blueprint file in the repository |  |
| **resources** | [**kotlin.collections.List&lt;RetrieveBlueprint200ResponseResourcesInner&gt;**](RetrieveBlueprint200ResponseResourcesInner.md) |  |  |
| **lastSync** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |



