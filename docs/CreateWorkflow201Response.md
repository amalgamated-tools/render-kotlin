
# CreateWorkflow201Response

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **ownerId** | **kotlin.String** |  |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **buildConfig** | [**CreateWorkflowRequestBuildConfig**](CreateWorkflowRequestBuildConfig.md) |  |  |
| **runCommand** | **kotlin.String** | Command to run the workflow. |  |
| **region** | [**inline**](#Region) | Defaults to \&quot;oregon\&quot; |  |
| **environmentId** | **kotlin.String** |  |  [optional] |
| **slug** | **kotlin.String** |  |  [optional] |
| **autoDeployTrigger** | [**inline**](#AutoDeployTrigger) | Controls autodeploy behavior. \&quot;commit\&quot; deploys when a commit is pushed to the branch. \&quot;checksPass\&quot; waits for CI checks to pass before deploying. \&quot;off\&quot; disables autodeploy.  Render&#39;s default: &#x60;\&quot;commit\&quot;&#x60;. |  [optional] |
| **defaultVersionId** | **kotlin.String** | ID of the workflow version that new task runs use by default. Omitted until a version has been registered. |  [optional] |


<a id="Region"></a>
## Enum: region
| Name | Value |
| ---- | ----- |
| region | frankfurt, oregon, ohio, singapore, virginia |


<a id="AutoDeployTrigger"></a>
## Enum: autoDeployTrigger
| Name | Value |
| ---- | ----- |
| autoDeployTrigger | commit, off, checksPass |



