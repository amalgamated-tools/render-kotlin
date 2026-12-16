
# Service

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **autoDeploy** | [**AutoDeploy**](AutoDeploy.md) |  |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **dashboardUrl** | **kotlin.String** | The URL to view the service in the Render Dashboard |  |
| **name** | **kotlin.String** |  |  |
| **notifyOnFail** | [**NotifySetting**](NotifySetting.md) |  |  |
| **ownerId** | **kotlin.String** |  |  |
| **rootDir** | **kotlin.String** |  |  |
| **slug** | **kotlin.String** |  |  |
| **suspended** | [**inline**](#Suspended) |  |  |
| **suspenders** | [**kotlin.collections.List&lt;SuspenderType&gt;**](SuspenderType.md) |  |  |
| **type** | [**ServiceType**](ServiceType.md) |  |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **serviceDetails** | [**ServiceServiceDetails**](ServiceServiceDetails.md) |  |  |
| **buildSourceId** | **kotlin.String** |  |  [optional] |
| **autoDeployTrigger** | [**inline**](#AutoDeployTrigger) | Controls autodeploy behavior.  - &#x60;commit&#x60;: Deploy each time a commit is pushed to the service&#39;s linked branch. - &#x60;checksPass&#x60;: Deploy each time a commit is pushed to the linked branch, but only after the commit&#39;s CI checks pass. - &#x60;off&#x60;: Disable autodeploys.  |  [optional] |
| **branch** | **kotlin.String** |  |  [optional] |
| **buildFilter** | [**BuildFilter**](BuildFilter.md) |  |  [optional] |
| **environmentId** | **kotlin.String** |  |  [optional] |
| **imagePath** | **kotlin.String** |  |  [optional] |
| **registryCredential** | [**RegistryCredentialSummary**](RegistryCredentialSummary.md) |  |  [optional] |
| **repo** | **kotlin.String** |  |  [optional] |


<a id="Suspended"></a>
## Enum: suspended
| Name | Value |
| ---- | ----- |
| suspended | suspended, not_suspended |


<a id="AutoDeployTrigger"></a>
## Enum: autoDeployTrigger
| Name | Value |
| ---- | ----- |
| autoDeployTrigger | commit, off, checksPass |



