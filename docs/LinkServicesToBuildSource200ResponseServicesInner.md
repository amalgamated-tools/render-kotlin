
# LinkServicesToBuildSource200ResponseServicesInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String** |  |  |
| **status** | **kotlin.String** | Free text: see Scripts/build-source-quirks.py. |  |
| **deployId** | **kotlin.String** | The deploy the link started. Absent when it started none, or when &#x60;status&#x60; is &#x60;linked_deploy_queued&#x60;. |  [optional] |
| **deploySkippedReason** | [**inline**](#DeploySkippedReason) | Why the service did not get a deploy:  - &#x60;suspended&#x60;: the service is suspended. - &#x60;deploys_shut_off&#x60;: Render has temporarily paused deploys for the service&#39;s plan tier.  |  [optional] |
| **error** | **kotlin.String** | Why the service is &#x60;not_linked&#x60;, or why its deploy didn&#39;t start. Absent when &#x60;linked&#x60; or &#x60;linked_deploy_queued&#x60;. |  [optional] |


<a id="DeploySkippedReason"></a>
## Enum: deploySkippedReason
| Name | Value |
| ---- | ----- |
| deploySkippedReason | suspended, deploys_shut_off |



