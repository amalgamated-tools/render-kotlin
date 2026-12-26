
# CreateSandboxRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String** | The ID of the workspace the sandbox belongs to. |  |
| **sandboxGroupId** | **kotlin.String** | The ID of the sandbox group. |  [optional] |
| **name** | **kotlin.String** | A label for the sandbox, such as &#x60;my-agent&#x60;, up to 64 characters. Names do not have to be unique; use the sandbox ID to identify a specific sandbox. Must not start with &#x60;sbx-&#x60;.  |  [optional] |
| **networkPolicy** | [**CreateSandboxRequestNetworkPolicy**](CreateSandboxRequestNetworkPolicy.md) |  |  [optional] |
| **exposedPorts** | [**kotlin.collections.Set&lt;CreateSandboxRequestExposedPortsInner&gt;**](CreateSandboxRequestExposedPortsInner.md) | Ports exposed through public HTTP/WebSocket ingress, not arbitrary TCP forwarding. Each port may appear once, and at most 10 ports may be exposed.  |  [optional] |
| **plan** | **kotlin.String** | The compute plan for the sandbox. Known values: &#x60;starter&#x60;, &#x60;standard&#x60;, &#x60;pro&#x60;, &#x60;1c-2g&#x60;, &#x60;2c-4g&#x60;, &#x60;4c-8g&#x60;, &#x60;8c-16g&#x60;, &#x60;16c-32g&#x60;, &#x60;32c-64g&#x60;, &#x60;32c-128g&#x60;. The compute plan for the sandbox. The &#x60;starter&#x60;, &#x60;standard&#x60;, and &#x60;pro&#x60; plans are deprecated. |  [optional] |
| **timeoutSeconds** | **kotlin.Int** | The maximum time the sandbox can run continuously, in seconds. The sandbox terminates when this time elapses. If the sandbox is suspended and later resumed, this timeout restarts.  Use 0 to disable the runtime timeout. Positive values must be between 60 and 2592000 (30 days). Defaults to 86400, or to the source sandbox&#39;s runtime timeout when creating a sandbox from a snapshot.  |  [optional] |
| **idleTimeoutSeconds** | **kotlin.Int** | The number of seconds of inactivity before Render suspends the sandbox. Use 0 to disable automatic idle suspension. Positive values must be between 60 and 86400. Defaults to 900, or to the source sandbox&#39;s idle timeout when creating a sandbox from a snapshot.  |  [optional] |
| **env** | **kotlin.collections.Map&lt;kotlin.String, kotlin.String&gt;** | The environment variables to set when creating the sandbox. |  [optional] |
| **snapshotId** | **kotlin.String** | The ID of the sandbox snapshot. |  [optional] |
| **snapshotName** | **kotlin.String** | A case-sensitive name for snapshots in a sandbox group, up to 64 characters. Must not start with &#x60;snp-&#x60;. Multiple snapshots can share a name. When creating a sandbox by snapshot name, Render uses the most recently created snapshot with that name that is &#x60;available&#x60; and unexpired.  |  [optional] |
| **buildId** | **kotlin.String** | The ID of the sandbox build. |  [optional] |
| **buildName** | **kotlin.String** | The name of the build to create the sandbox from instead of the base image. Uses the newest successful build with this name in the sandbox group. Cannot be combined with &#x60;buildId&#x60;, &#x60;snapshotId&#x60;, or &#x60;snapshotName&#x60;.  |  [optional] |



