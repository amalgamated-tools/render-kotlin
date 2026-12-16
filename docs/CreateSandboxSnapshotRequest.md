
# CreateSandboxSnapshotRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **kind** | [**inline**](#Kind) | The state to capture. A &#x60;filesystem&#x60; snapshot captures the writable filesystem and can be restored to any plan. A &#x60;runtime&#x60; snapshot also captures memory and CPU state and must be restored to the source sandbox plan.  Render&#39;s default: &#x60;\&quot;runtime\&quot;&#x60;. |  [optional] |
| **name** | **kotlin.String** | A case-sensitive name for snapshots in a sandbox group, up to 64 characters. Must not start with &#x60;snp-&#x60;. Multiple snapshots can share a name. When creating a sandbox by snapshot name, Render uses the most recently created snapshot with that name that is &#x60;available&#x60; and unexpired.  |  [optional] |
| **ttlSeconds** | **kotlin.Int** | The snapshot&#39;s lifetime after its last use, in seconds. Creating a sandbox from this snapshot resets its remaining lifetime to this duration. Use 0 to keep the snapshot until you delete it. Defaults to Render&#39;s snapshot lifetime. Cannot be combined with &#x60;expiresAt&#x60;.  |  [optional] |
| **expiresAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The expiration timestamp, in ISO 8601 format. Deprecated; use &#x60;ttlSeconds&#x60; instead. Must be in the future. Render sets the snapshot lifetime to the duration between the request and this timestamp.  |  [optional] |


<a id="Kind"></a>
## Enum: kind
| Name | Value |
| ---- | ----- |
| kind | filesystem, runtime |



