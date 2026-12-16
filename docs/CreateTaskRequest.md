
# CreateTaskRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **task** | **kotlin.String** | A task slug in the format workflow-slug/task-name. An optional version can be appended (workflow-slug/task-name:version). If no version is provided, the latest version is used. Cannot be blank. |  |
| **input** | [**kotlin.Any**](.md) | Input data for a task. Can be either an array (for positional arguments) or an object (for named parameters). |  |
| **idempotencyKey** | **kotlin.String** | A client-generated key that makes starting a task run safe to retry. Repeating a request with the same key within 24 hours returns the task run that the first request started instead of starting another one; the repeated request&#39;s input is ignored. Keys are scoped to a workflow. Omit the key to always start a new run. |  [optional] |



