
# ServiceServiceDetails

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **buildPlan** | [**BuildPlan**](BuildPlan.md) |  |  |
| **buildCommand** | **kotlin.String** |  |  [optional] |
| **ipAllowList** | [**kotlin.collections.List&lt;CidrBlockAndDescription&gt;**](CidrBlockAndDescription.md) |  |  [optional] |
| **parentServer** | [**Resource**](Resource.md) |  |  [optional] |
| **publishPath** | **kotlin.String** |  |  [optional] |
| **pullRequestPreviewsEnabled** | [**PullRequestPreviewsEnabled**](PullRequestPreviewsEnabled.md) |  |  [optional] |
| **previews** | [**Previews**](Previews.md) |  |  [optional] |
| **url** | **kotlin.String** |  |  [optional] |
| **renderSubdomainPolicy** | [**RenderSubdomainPolicy**](RenderSubdomainPolicy.md) |  |  [optional] |
| **autoscaling** | [**AutoscaleServiceRequest**](AutoscaleServiceRequest.md) |  |  [optional] |
| **cache** | [**Cache**](Cache.md) |  |  [optional] |
| **disk** | [**ServiceServiceDetailsDisk**](ServiceServiceDetailsDisk.md) |  |  [optional] |
| **env** | [**ServiceEnv**](ServiceEnv.md) |  |  [optional] |
| **envSpecificDetails** | [**EnvSpecificDetails**](EnvSpecificDetails.md) |  |  [optional] |
| **healthCheckPath** | **kotlin.String** |  |  [optional] |
| **maintenanceMode** | [**MaintenanceMode**](MaintenanceMode.md) |  |  [optional] |
| **numInstances** | **kotlin.Int** | For a *manually* scaled service, this is the number of instances the service is scaled to. DOES NOT indicate the number of running instances for an *autoscaled* service. |  [optional] |
| **openPorts** | [**kotlin.collections.List&lt;ServerPort&gt;**](ServerPort.md) |  |  [optional] |
| **plan** | [**Plan**](Plan.md) |  |  [optional] |
| **region** | [**Region**](Region.md) |  |  [optional] |
| **runtime** | [**ServiceRuntime**](ServiceRuntime.md) |  |  [optional] |
| **sshAddress** | **kotlin.String** | The SSH address for the service. Only present for services that have SSH enabled. |  [optional] |
| **maxShutdownDelaySeconds** | **kotlin.Int** | The maximum amount of time (in seconds) that Render waits for your application process to exit gracefully after sending it a SIGTERM signal.  Render&#39;s default: &#x60;30&#x60;. |  [optional] |
| **lastSuccessfulRunAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **schedule** | **kotlin.String** |  |  [optional] |



