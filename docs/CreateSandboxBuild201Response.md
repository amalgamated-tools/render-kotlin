
# CreateSandboxBuild201Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The ID of the sandbox build. |  |
| **sandboxGroupId** | **kotlin.String** | The ID of the sandbox group. |  |
| **name** | **kotlin.String** | The name used to select this image when creating a sandbox. Multiple builds can share a name. |  |
| **source** | [**CreateSandboxBuild201ResponseSource**](CreateSandboxBuild201ResponseSource.md) |  |  |
| **sourceDigest** | **kotlin.String** | The digest of the source image converted by this build. |  |
| **status** | [**inline**](#Status) | The sandbox build&#39;s current status. |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when the sandbox build was created, in ISO 8601 format. |  |
| **failureReason** | **kotlin.String** | A description of why the build failed. Null unless the status is &#x60;failed&#x60;. May include error text from the image registry. When displaying errors, use &#x60;failureCode&#x60; to select the main message and show this value as additional detail.  |  [optional] |
| **failureCode** | **kotlin.String** | A machine-readable reason the build failed. Null unless the status is &#x60;failed&#x60;. See &#x60;sandboxBuildFailureCode&#x60; for known codes. Treat unrecognized codes as &#x60;internal_error&#x60;.  |  [optional] |
| **finishedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when the build succeeded or failed, in ISO 8601 format. Null while the build is pending or running. |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | pending, running, succeeded, failed |



