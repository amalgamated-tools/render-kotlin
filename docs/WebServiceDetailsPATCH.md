
# WebServiceDetailsPATCH

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **envSpecificDetails** | [**EnvSpecificDetailsPATCH**](EnvSpecificDetailsPATCH.md) |  |  [optional] |
| **healthCheckPath** | **kotlin.String** |  |  [optional] |
| **maintenanceMode** | [**MaintenanceMode**](MaintenanceMode.md) |  |  [optional] |
| **plan** | [**Plan**](Plan.md) |  |  [optional] |
| **preDeployCommand** | **kotlin.String** |  |  [optional] |
| **pullRequestPreviewsEnabled** | [**PullRequestPreviewsEnabled**](PullRequestPreviewsEnabled.md) |  |  [optional] |
| **previews** | [**Previews**](Previews.md) |  |  [optional] |
| **runtime** | [**ServiceRuntime**](ServiceRuntime.md) |  |  [optional] |
| **maxShutdownDelaySeconds** | **kotlin.Int** | The maximum amount of time (in seconds) that Render waits for your application process to exit gracefully after sending it a SIGTERM signal.  Render&#39;s default: &#x60;30&#x60;. |  [optional] |
| **renderSubdomainPolicy** | [**RenderSubdomainPolicy**](RenderSubdomainPolicy.md) |  |  [optional] |
| **ipAllowList** | [**kotlin.collections.List&lt;CidrBlockAndDescription&gt;**](CidrBlockAndDescription.md) |  |  [optional] |
| **cache** | [**Cache**](Cache.md) |  |  [optional] |



