
# CreateWorkflowRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** |  |  |
| **ownerId** | **kotlin.String** |  |  |
| **buildConfig** | [**CreateWorkflowRequestBuildConfig**](CreateWorkflowRequestBuildConfig.md) |  |  |
| **runCommand** | **kotlin.String** | The command to run the workflow. Cannot be blank. |  |
| **region** | [**inline**](#Region) | Defaults to \&quot;oregon\&quot; |  |
| **autoDeployTrigger** | [**inline**](#AutoDeployTrigger) | Controls autodeploy behavior. \&quot;commit\&quot; deploys when a commit is pushed to the branch. \&quot;checksPass\&quot; waits for CI checks to pass before deploying. \&quot;off\&quot; disables autodeploy.  Render&#39;s default: &#x60;\&quot;commit\&quot;&#x60;. |  [optional] |
| **envVars** | [**kotlin.collections.List&lt;UpdateEnvVarsForServiceRequestInner&gt;**](UpdateEnvVarsForServiceRequestInner.md) |  |  [optional] |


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



