
# TriggerBuildSourceBuild201ResponseAllOfSkippedServicesInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String** |  |  |
| **reason** | [**inline**](#Reason) | Why the service did not get a deploy:  - &#x60;suspended&#x60;: the service is suspended. - &#x60;deploys_shut_off&#x60;: Render has temporarily paused deploys for the service&#39;s plan tier.  |  |


<a id="Reason"></a>
## Enum: reason
| Name | Value |
| ---- | ----- |
| reason | suspended, deploys_shut_off |



