
# WebServiceDetailsPOST

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String** |  |  [optional] |
| **autoscaling** | [**AutoscaleServiceRequest**](AutoscaleServiceRequest.md) |  |  [optional] |
| **disk** | [**ServiceDisk**](ServiceDisk.md) |  |  [optional] |
| **env** | [**ServiceEnv**](ServiceEnv.md) |  |  [optional] |
| **runtime** | [**ServiceRuntime**](ServiceRuntime.md) |  |  [optional] |
| **envSpecificDetails** | [**EnvSpecificDetailsPOST**](EnvSpecificDetailsPOST.md) |  |  [optional] |
| **healthCheckPath** | **kotlin.String** |  |  [optional] |
| **maintenanceMode** | [**MaintenanceMode**](MaintenanceMode.md) |  |  [optional] |
| **numInstances** | **kotlin.Int** | Defaults to 1 |  [optional] |
| **plan** | [**Plan**](Plan.md) |  |  [optional] |
| **preDeployCommand** | **kotlin.String** |  |  [optional] |
| **pullRequestPreviewsEnabled** | [**PullRequestPreviewsEnabled**](PullRequestPreviewsEnabled.md) |  |  [optional] |
| **previews** | [**Previews**](Previews.md) |  |  [optional] |
| **region** | [**Region**](Region.md) |  |  [optional] |
| **maxShutdownDelaySeconds** | **kotlin.Int** | The maximum amount of time (in seconds) that Render waits for your application process to exit gracefully after sending it a SIGTERM signal.  Render&#39;s default: &#x60;30&#x60;. |  [optional] |
| **renderSubdomainPolicy** | [**RenderSubdomainPolicy**](RenderSubdomainPolicy.md) |  |  [optional] |
| **ipAllowList** | [**kotlin.collections.List&lt;CidrBlockAndDescription&gt;**](CidrBlockAndDescription.md) |  |  [optional] |



