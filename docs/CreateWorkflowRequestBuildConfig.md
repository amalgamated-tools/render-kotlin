
# CreateWorkflowRequestBuildConfig

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **buildCommand** | **kotlin.String** | The command to run to build the workflow. Required for every runtime except docker, which builds from its Dockerfile. |  |
| **repo** | **kotlin.String** | The repository URL to use for the build. Cannot be blank. |  |
| **runtime** | [**inline**](#Runtime) | The runtime environment for the workflow (e.g., node, python, etc.). |  |
| **branch** | **kotlin.String** | The branch to use for the build, if applicable. |  [optional] |
| **rootDir** | **kotlin.String** | The root directory of the repository to use for the build, if applicable. |  [optional] |


<a id="Runtime"></a>
## Enum: runtime
| Name | Value |
| ---- | ----- |
| runtime | elixir, go, node, python, ruby |



