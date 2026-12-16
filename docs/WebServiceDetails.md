
# WebServiceDetails

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **env** | [**ServiceEnv**](ServiceEnv.md) |  |  |
| **envSpecificDetails** | [**EnvSpecificDetails**](EnvSpecificDetails.md) |  |  |
| **healthCheckPath** | **kotlin.String** |  |  |
| **numInstances** | **kotlin.Int** | For a *manually* scaled service, this is the number of instances the service is scaled to. DOES NOT indicate the number of running instances for an *autoscaled* service. |  |
| **plan** | [**Plan**](Plan.md) |  |  |
| **region** | [**Region**](Region.md) |  |  |
| **runtime** | [**ServiceRuntime**](ServiceRuntime.md) |  |  |
| **url** | **kotlin.String** |  |  |
| **buildPlan** | [**BuildPlan**](BuildPlan.md) |  |  |
| **autoscaling** | [**AutoscaleServiceRequest**](AutoscaleServiceRequest.md) |  |  [optional] |
| **cache** | [**Cache**](Cache.md) |  |  [optional] |
| **disk** | [**ServiceServiceDetailsDisk**](ServiceServiceDetailsDisk.md) |  |  [optional] |
| **ipAllowList** | [**kotlin.collections.List&lt;CidrBlockAndDescription&gt;**](CidrBlockAndDescription.md) |  |  [optional] |
| **maintenanceMode** | [**MaintenanceMode**](MaintenanceMode.md) |  |  [optional] |
| **openPorts** | [**kotlin.collections.List&lt;ServerPort&gt;**](ServerPort.md) |  |  [optional] |
| **parentServer** | [**Resource**](Resource.md) |  |  [optional] |
| **pullRequestPreviewsEnabled** | [**PullRequestPreviewsEnabled**](PullRequestPreviewsEnabled.md) |  |  [optional] |
| **previews** | [**Previews**](Previews.md) |  |  [optional] |
| **sshAddress** | **kotlin.String** | The SSH address for the service. Only present for services that have SSH enabled. |  [optional] |
| **maxShutdownDelaySeconds** | **kotlin.Int** | The maximum amount of time (in seconds) that Render waits for your application process to exit gracefully after sending it a SIGTERM signal.  Render&#39;s default: &#x60;30&#x60;. |  [optional] |
| **renderSubdomainPolicy** | [**RenderSubdomainPolicy**](RenderSubdomainPolicy.md) |  |  [optional] |



