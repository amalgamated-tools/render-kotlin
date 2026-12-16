
# RetrieveSandboxExecution200Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The ID of the sandbox execution. |  |
| **sandboxId** | **kotlin.String** | The ID of the sandbox. |  |
| **type** | **kotlin.String** | Whether the execution is a command run or a file transfer. Free text: see Scripts/sandbox-quirks.py. |  |
| **operation** | **kotlin.String** | The command run or file transfer operation authorized by the connect token. Free text: see Scripts/sandbox-quirks.py. |  |
| **userId** | **kotlin.String** | The ID of the user the execution token was created for. |  |
| **startedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when the execution token was created, in ISO 8601 format. |  |
| **command** | **kotlin.String** | The command run in the sandbox, or the target path for a file transfer. Command text may be redacted or truncated. Omitted if you do not have permission to view execution commands.  |  [optional] |
| **stoppedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when the execution stopped, in ISO 8601 format. Omitted until a result is available. |  [optional] |
| **exitCode** | **kotlin.Int** | The execution exit code. Omitted until a result is available. |  [optional] |



