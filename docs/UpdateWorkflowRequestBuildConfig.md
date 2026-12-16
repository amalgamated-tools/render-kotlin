
# UpdateWorkflowRequestBuildConfig

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **branch** | **kotlin.String** | The branch to use for the build, if applicable. |  [optional] |
| **buildCommand** | **kotlin.String** | The command to run to build the workflow. Required for every runtime except docker, which builds from its Dockerfile. |  [optional] |
| **repo** | **kotlin.String** | The repository URL to use for the build. Cannot be blank. |  [optional] |
| **rootDir** | **kotlin.String** | The root directory of the repository to use for the build, if applicable. |  [optional] |
| **runtime** | [**inline**](#Runtime) | The runtime environment for the workflow (e.g., node, python, etc.). |  [optional] |


<a id="Runtime"></a>
## Enum: runtime
| Name | Value |
| ---- | ----- |
| runtime | elixir, go, node, python, ruby |



