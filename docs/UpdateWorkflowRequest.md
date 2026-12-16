
# UpdateWorkflowRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** |  |  [optional] |
| **buildConfig** | [**UpdateWorkflowRequestBuildConfig**](UpdateWorkflowRequestBuildConfig.md) |  |  [optional] |
| **runCommand** | **kotlin.String** | The command to run the workflow. Cannot be blank. |  [optional] |
| **autoDeployTrigger** | [**inline**](#AutoDeployTrigger) | Controls autodeploy behavior. \&quot;commit\&quot; deploys when a commit is pushed to the branch. \&quot;checksPass\&quot; waits for CI checks to pass before deploying. \&quot;off\&quot; disables autodeploy.  Render&#39;s default: &#x60;\&quot;commit\&quot;&#x60;. |  [optional] |


<a id="AutoDeployTrigger"></a>
## Enum: autoDeployTrigger
| Name | Value |
| ---- | ----- |
| autoDeployTrigger | commit, off, checksPass |



