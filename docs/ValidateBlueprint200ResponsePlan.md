
# ValidateBlueprint200ResponsePlan

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **services** | **kotlin.collections.List&lt;kotlin.String&gt;** | The names of services that would be created as part of the Blueprint. |  [optional] |
| **databases** | **kotlin.collections.List&lt;kotlin.String&gt;** | The names of Render Postgres databases that would be created as part of the Blueprint. |  [optional] |
| **keyValue** | **kotlin.collections.List&lt;kotlin.String&gt;** | The names of Render Key Value instances that would be created as part of the Blueprint. |  [optional] |
| **envGroups** | **kotlin.collections.List&lt;kotlin.String&gt;** | The names of environment groups that would be created as part of the Blueprint. |  [optional] |
| **workflows** | **kotlin.collections.List&lt;kotlin.String&gt;** | The names of workflows that would be created as part of the Blueprint. |  [optional] |
| **totalActions** | **kotlin.Int** | The total number of actions that would be performed by the Blueprint. In addition to created resources, this includes modifications to individual configuration fields. |  [optional] |



