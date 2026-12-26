
# CreateSandboxSnapshot202Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The ID of the sandbox snapshot. |  |
| **sandboxGroupId** | **kotlin.String** | The ID of the sandbox group. |  |
| **sourceSandboxId** | **kotlin.String** | The ID of the sandbox. |  |
| **kind** | [**inline**](#Kind) | The state to capture. A &#x60;filesystem&#x60; snapshot captures the writable filesystem and can be restored to any plan. A &#x60;runtime&#x60; snapshot also captures memory and CPU state and must be restored to the source sandbox plan.  |  |
| **status** | [**inline**](#Status) | The snapshot&#39;s current status. |  |
| **plan** | **kotlin.String** | The source sandbox&#39;s compute plan when the snapshot was captured. Known values: &#x60;starter&#x60;, &#x60;standard&#x60;, &#x60;pro&#x60;, &#x60;1c-2g&#x60;, &#x60;2c-4g&#x60;, &#x60;4c-8g&#x60;, &#x60;8c-16g&#x60;, &#x60;16c-32g&#x60;, &#x60;32c-64g&#x60;, &#x60;32c-128g&#x60;. The compute plan for the sandbox. The &#x60;starter&#x60;, &#x60;standard&#x60;, and &#x60;pro&#x60; plans are deprecated. |  |
| **requestedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when the snapshot was requested, in ISO 8601 format. |  |
| **expiresAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp after which the snapshot can no longer be retrieved or restored, in ISO 8601 format. Each time you create a sandbox from this snapshot, Render resets its expiration to &#x60;ttlSeconds&#x60; seconds after that use. For snapshots with no expiration (&#x60;ttlSeconds: 0&#x60;), this is &#x60;9999-12-31T23:59:59Z&#x60;.  |  |
| **name** | **kotlin.String** | A case-sensitive name for snapshots in a sandbox group, up to 64 characters. Must not start with &#x60;snp-&#x60;. Multiple snapshots can share a name. When creating a sandbox by snapshot name, Render uses the most recently created snapshot with that name that is &#x60;available&#x60; and unexpired.  |  [optional] |
| **capturedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when capture completed, in ISO 8601 format. Null until the snapshot is &#x60;available&#x60;. |  [optional] |
| **ttlSeconds** | **kotlin.Int** | The snapshot&#39;s lifetime after its last use, in seconds. A value of 0 means the snapshot does not expire. If omitted, Render&#39;s default snapshot lifetime applies.  |  [optional] |
| **sizeBytes** | **kotlin.Long** | The size of the snapshot, in bytes. Null until the snapshot is &#x60;available&#x60;. |  [optional] |
| **error** | **kotlin.String** | The reason the snapshot failed. Null unless its status is &#x60;failed&#x60;. |  [optional] |


<a id="Kind"></a>
## Enum: kind
| Name | Value |
| ---- | ----- |
| kind | filesystem, runtime |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | creating, available, failed |



