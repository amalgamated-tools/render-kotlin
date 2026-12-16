
# TriggerBuildSourceBuild201Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **buildSourceId** | **kotlin.String** |  |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **deploys** | [**kotlin.collections.List&lt;TriggerBuildSourceBuild201ResponseAllOfDeploysInner&gt;**](TriggerBuildSourceBuild201ResponseAllOfDeploysInner.md) | The deploys that the build started, one for each service. |  |
| **skippedServices** | [**kotlin.collections.List&lt;TriggerBuildSourceBuild201ResponseAllOfSkippedServicesInner&gt;**](TriggerBuildSourceBuild201ResponseAllOfSkippedServicesInner.md) | Services in &#x60;deploy.serviceScope&#x60; that did not get a deploy, with the reason for each. The build still runs for the other services. For &#x60;autodeploy_only&#x60;, suspended services are not listed.  |  |
| **buildRun** | [**ListBuildsInBuildSource200ResponseInnerBuildBuildRun**](ListBuildsInBuildSource200ResponseInnerBuildBuildRun.md) |  |  [optional] |
| **image** | [**ListBuildsInBuildSource200ResponseInnerBuildImage**](ListBuildsInBuildSource200ResponseInnerBuildImage.md) |  |  [optional] |
| **assetsDeletedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **queuedServices** | [**kotlin.collections.List&lt;TriggerBuildSourceBuild201ResponseAllOfQueuedServicesInner&gt;**](TriggerBuildSourceBuild201ResponseAllOfQueuedServicesInner.md) | Services in &#x60;deploy.serviceScope&#x60; whose deploy waits in the service&#39;s queue behind a deploy in progress, because the workspace&#39;s overlapping deploy policy is Wait. The queued deploy starts when the one in progress ends.  |  [optional] |



