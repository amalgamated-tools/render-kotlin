
# CreateSandbox201Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The ID of the sandbox. |  |
| **status** | [**inline**](#Status) | The sandbox&#39;s current status. |  |
| **plan** | **kotlin.String** | The sandbox&#39;s compute plan. Known values: &#x60;starter&#x60;, &#x60;standard&#x60;, &#x60;pro&#x60;, &#x60;1c-2g&#x60;, &#x60;2c-4g&#x60;, &#x60;4c-8g&#x60;, &#x60;8c-16g&#x60;, &#x60;16c-32g&#x60;, &#x60;32c-64g&#x60;, &#x60;32c-128g&#x60;. The compute plan for the sandbox. The &#x60;starter&#x60;, &#x60;standard&#x60;, and &#x60;pro&#x60; plans are deprecated. |  |
| **networkPolicy** | [**CreateSandbox201ResponseAllOfNetworkPolicy**](CreateSandbox201ResponseAllOfNetworkPolicy.md) |  |  |
| **region** | **kotlin.String** | The Render region where the sandbox runs. |  |
| **timeoutSeconds** | **kotlin.Int** | The maximum time the sandbox can run continuously, in seconds. The sandbox terminates when this time elapses. If the sandbox is suspended and later resumed, this timeout restarts. A value of 0 disables the runtime timeout.  |  |
| **idleTimeoutSeconds** | **kotlin.Int** | The number of seconds of inactivity before Render suspends the sandbox. A value of 0 disables automatic idle suspension. |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when the sandbox was created, in ISO 8601 format. |  |
| **name** | **kotlin.String** | The label set when the sandbox was created. |  [optional] |
| **sandboxGroupId** | **kotlin.String** | The ID of the sandbox group. |  [optional] |
| **terminatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when the sandbox was terminated, in ISO 8601 format. Null if the sandbox has not been terminated. |  [optional] |
| **exposedPorts** | [**kotlin.collections.List&lt;CreateSandbox201ResponseAllOfExposedPortsInner&gt;**](CreateSandbox201ResponseAllOfExposedPortsInner.md) | The exposed ports and their URLs, present when the workspace can use sandbox ingress. |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | creating, running, suspending, suspended, resuming, errored, terminated |



