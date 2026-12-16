
# ServicePATCH

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String** |  |  [optional] |
| **autoDeploy** | [**AutoDeploy**](AutoDeploy.md) |  |  [optional] |
| **autoDeployTrigger** | [**inline**](#AutoDeployTrigger) | Controls autodeploy behavior.  - &#x60;commit&#x60;: Deploy each time a commit is pushed to the service&#39;s linked branch. - &#x60;checksPass&#x60;: Deploy each time a commit is pushed to the linked branch, but only after the commit&#39;s CI checks pass. - &#x60;off&#x60;: Disable autodeploys.  |  [optional] |
| **repo** | **kotlin.String** |  |  [optional] |
| **branch** | **kotlin.String** |  |  [optional] |
| **image** | [**Image**](Image.md) |  |  [optional] |
| **name** | **kotlin.String** |  |  [optional] |
| **buildFilter** | [**BuildFilter**](BuildFilter.md) |  |  [optional] |
| **rootDir** | **kotlin.String** |  |  [optional] |
| **serviceDetails** | [**ServicePATCHServiceDetails**](ServicePATCHServiceDetails.md) |  |  [optional] |


<a id="AutoDeployTrigger"></a>
## Enum: autoDeployTrigger
| Name | Value |
| ---- | ----- |
| autoDeployTrigger | commit, off, checksPass |



