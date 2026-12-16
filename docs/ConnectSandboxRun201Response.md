
# ConnectSandboxRun201Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **executionId** | **kotlin.String** | The ID of the sandbox execution. |  |
| **token** | **kotlin.String** | A short-lived bearer token that authorizes only the requested operation on this sandbox. |  |
| **uri** | [**java.net.URI**](java.net.URI.md) | The URL to send the authorized command run or file transfer request to. |  |
| **method** | **kotlin.String** | The HTTP method to use when sending the request to &#x60;uri&#x60;. A &#x60;session&#x60; is a WebSocket upgrade, so it is &#x60;GET&#x60;. |  |
| **expiresAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when the token expires, in ISO 8601 format. Start the authorized operation before this time. |  |



