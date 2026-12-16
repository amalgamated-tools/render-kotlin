
# StartFlowRunRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **flow** | **kotlin.String** | A flow slug in the format workflow-slug/flow-name. An optional version can be appended (workflow-slug/flow-name:version). If no version is provided, the latest version is used. Cannot be blank. |  |
| **input** | [**kotlin.Any**](.md) | Input data for a flow. Can be either an array (for positional arguments) or an object (for named parameters). |  |
| **idempotencyKey** | **kotlin.String** | A client-generated key that makes starting a task run safe to retry. Repeating a request with the same key within 24 hours returns the task run that the first request started instead of starting another one; the repeated request&#39;s input is ignored. Keys are scoped to a workflow. Omit the key to always start a new run. |  [optional] |



