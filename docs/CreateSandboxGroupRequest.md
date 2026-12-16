
# CreateSandboxGroupRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String** | The ID of the workspace to create the sandbox group in. |  |
| **name** | **kotlin.String** | The sandbox group&#39;s name. Must be unique within the workspace. |  |
| **region** | **kotlin.String** | The Render region where the group&#39;s sandboxes run. Defaults to &#x60;oregon&#x60;. |  [optional] |
| **environmentId** | **kotlin.String** | The ID of an environment in the workspace to create the group in. If you omit it, the group isn&#39;t in a project. Creating a group in a protected environment requires an admin. |  [optional] |



