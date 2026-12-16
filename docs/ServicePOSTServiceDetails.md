
# ServicePOSTServiceDetails

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **buildCommand** | **kotlin.String** |  |  [optional] |
| **headers** | [**kotlin.collections.List&lt;HeaderInput&gt;**](HeaderInput.md) |  |  [optional] |
| **publishPath** | **kotlin.String** | Defaults to \&quot;public\&quot; |  [optional] |
| **pullRequestPreviewsEnabled** | [**PullRequestPreviewsEnabled**](PullRequestPreviewsEnabled.md) |  |  [optional] |
| **previews** | [**Previews**](Previews.md) |  |  [optional] |
| **routes** | [**kotlin.collections.List&lt;RoutePost&gt;**](RoutePost.md) |  |  [optional] |
| **renderSubdomainPolicy** | [**RenderSubdomainPolicy**](RenderSubdomainPolicy.md) |  |  [optional] |
| **ipAllowList** | [**kotlin.collections.List&lt;CidrBlockAndDescription&gt;**](CidrBlockAndDescription.md) |  |  [optional] |
| **buildSourceId** | **kotlin.String** |  |  [optional] |
| **autoscaling** | [**AutoscaleServiceRequest**](AutoscaleServiceRequest.md) |  |  [optional] |
| **disk** | [**ServiceDisk**](ServiceDisk.md) |  |  [optional] |
| **env** | [**ServiceEnv**](ServiceEnv.md) |  |  [optional] |
| **runtime** | [**ServiceRuntime**](ServiceRuntime.md) |  |  [optional] |
| **envSpecificDetails** | [**ServicePOSTServiceDetailsEnvSpecificDetails**](ServicePOSTServiceDetailsEnvSpecificDetails.md) |  |  [optional] |
| **healthCheckPath** | **kotlin.String** |  |  [optional] |
| **maintenanceMode** | [**MaintenanceMode**](MaintenanceMode.md) |  |  [optional] |
| **numInstances** | **kotlin.Int** | Defaults to 1 |  [optional] |
| **plan** | [**inline**](#Plan) | The compute plan to use. If omitted, defaults to &#x60;0.5c-512mb&#x60; when creating a new service. |  [optional] |
| **preDeployCommand** | **kotlin.String** |  |  [optional] |
| **region** | [**Region**](Region.md) |  |  [optional] |
| **maxShutdownDelaySeconds** | **kotlin.Int** | The maximum amount of time (in seconds) that Render waits for your application process to exit gracefully after sending it a SIGTERM signal.  Render&#39;s default: &#x60;30&#x60;. |  [optional] |
| **schedule** | **kotlin.String** |  |  [optional] |


<a id="Plan"></a>
## Enum: plan
| Name | Value |
| ---- | ----- |
| plan | starter, starter_plus, standard, standard_plus, pro, pro_plus, pro_max, pro_ultra, free, custom, starter_legacy, standard_legacy, standard_plus_legacy, pro_legacy, pro_plus_legacy, 0.5c-512mb, 1c-2g, 2c-4g, 2c-8g, 2c-16g, 4c-8g, 4c-16g, 4c-32g, 8c-16g, 8c-32g, 8c-64g, 12c-24g, 12c-48g, 12c-96g |



