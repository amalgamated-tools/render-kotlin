
# UpdateBlueprintRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** |  |  [optional] |
| **autoSync** | **kotlin.Boolean** | Configuration value that controls whether or not this blueprint will be re-synced on each git push to the configured branch. Even when true, autoSync will not apply when the blueprint has the Created status, which indicates its first sync has not yet been approved. Other conditions, such as a locked workspace, can also prevent automatic syncing even when this is true.  |  [optional] |
| **path** | **kotlin.String** | Path to the Blueprint file in the repository |  [optional] |
| **branch** | **kotlin.String** | The Git branch to read the Blueprint file from. Requires Blueprint onboarding early access. The branch must contain a Blueprint file at the configured path. Updating this field does not plan a sync.  |  [optional] |



