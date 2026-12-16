
# CreateSandboxGroup201Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The ID of the sandbox group. |  |
| **ownerId** | **kotlin.String** | The ID of the workspace this group belongs to. |  |
| **name** | **kotlin.String** | The sandbox group&#39;s name. |  |
| **region** | **kotlin.String** | The Render region where the group&#39;s sandboxes run. |  |
| **isDefault** | **kotlin.Boolean** | Whether this is the workspace&#39;s default sandbox group. Create requests that omit &#x60;sandboxGroupId&#x60; use this group. |  |
| **concurrencyLimit** | **kotlin.Int** | The maximum number of active sandboxes allowed in this group, capped by Render&#39;s limit for the workspace. |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when the sandbox group was created, in ISO 8601 format. |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when the sandbox group was last updated, in ISO 8601 format. |  |
| **environmentId** | **kotlin.String** | The ID of the environment that contains this group. Null if the group isn&#39;t in a project. To move a group, add it to or remove it from an environment with &#x60;/environments/{environmentId}/resources&#x60;. |  [optional] |



