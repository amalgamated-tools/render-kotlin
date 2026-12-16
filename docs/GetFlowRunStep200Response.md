
# GetFlowRunStep200Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **seq** | **kotlin.Int** | The step&#39;s position in the flow run. Steps are numbered densely in the order the flow started them. |  |
| **stepKey** | **kotlin.String** | The SDK&#39;s key for the step. |  |
| **type** | [**inline**](#Type) | The kind of step. &#x60;inline&#x60; runs a function inside the flow&#39;s process and retries in place. &#x60;detached&#x60; runs a registered task as its own task run. &#x60;sleep&#x60; is a durable sleep. &#x60;signal&#x60; waits for a signal sent to the flow run. |  |
| **status** | [**inline**](#Status) | &#x60;running&#x60; until the step records an outcome, then &#x60;succeeded&#x60; or &#x60;failed&#x60;. |  |
| **startedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **failedAttempts** | [**kotlin.collections.List&lt;GetFlowRunStep200ResponseFailedAttemptsInner&gt;**](GetFlowRunStep200ResponseFailedAttemptsInner.md) |  |  [optional] |
| **name** | **kotlin.String** | The function, task or signal channel the step refers to. Omitted for steps that have none, such as sleeps. |  [optional] |
| **completedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **wakeAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | For sleep steps, when the sleep ends. |  [optional] |
| **childTaskRunId** | **kotlin.String** | For detached steps, the ID of the task run the step started. |  [optional] |
| **input** | [**kotlin.Any**](.md) | The step&#39;s input. For detached steps, the input of the child task run. |  [optional] |
| **result** | [**kotlin.Any**](.md) | The step&#39;s result. Present only when the step succeeded; null when the step returned no value. |  [optional] |
| **error** | **kotlin.String** | Error message if the step failed. |  [optional] |


<a id="Type"></a>
## Enum: type
| Name | Value |
| ---- | ----- |
| type | inline, detached, sleep, signal |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | running, succeeded, failed |



