# WorkflowTasksApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**cancelTaskRun**](WorkflowTasksApi.md#cancelTaskRun) | **DELETE** /task-runs/{taskRunId} | Cancel task run |
| [**createTask**](WorkflowTasksApi.md#createTask) | **POST** /task-runs | Run task |
| [**getTask**](WorkflowTasksApi.md#getTask) | **GET** /tasks/{taskId} | Retrieve task |
| [**getTaskRun**](WorkflowTasksApi.md#getTaskRun) | **GET** /task-runs/{taskRunId} | Retrieve task run |
| [**listTaskRuns**](WorkflowTasksApi.md#listTaskRuns) | **GET** /task-runs | List task runs |
| [**listTasks**](WorkflowTasksApi.md#listTasks) | **GET** /tasks | List tasks |
| [**streamTaskRunsEvents**](WorkflowTasksApi.md#streamTaskRunsEvents) | **GET** /task-runs/events | Stream realtime events (SSE) |


<a id="cancelTaskRun"></a>
# **cancelTaskRun**
> cancelTaskRun(taskRunId)

Cancel task run

Cancel a running task run with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowTasksApi()
val taskRunId : kotlin.String = taskRunId_example // kotlin.String | The ID of the task run
try {
    apiInstance.cancelTaskRun(taskRunId)
} catch (e: ClientException) {
    println("4xx response calling WorkflowTasksApi#cancelTaskRun")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowTasksApi#cancelTaskRun")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **taskRunId** | **kotlin.String**| The ID of the task run | |

### Return type

null (empty response body)

### Authorization


Configure BearerAuth statically:
```kotlin
ApiClient.accessToken = ""
```
Configure BearerAuth dynamically:
```kotlin
apiInstance.accessTokenProvider = { "" }
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="createTask"></a>
# **createTask**
> CreateTask202Response createTask(createTaskRequest)

Run task

Kicks off a run of the workflow task with the provided ID, passing the provided input data.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowTasksApi()
val createTaskRequest : CreateTaskRequest =  // CreateTaskRequest | 
try {
    val result : CreateTask202Response = apiInstance.createTask(createTaskRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowTasksApi#createTask")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowTasksApi#createTask")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createTaskRequest** | [**CreateTaskRequest**](CreateTaskRequest.md)|  | |

### Return type

[**CreateTask202Response**](CreateTask202Response.md)

### Authorization


Configure BearerAuth statically:
```kotlin
ApiClient.accessToken = ""
```
Configure BearerAuth dynamically:
```kotlin
apiInstance.accessTokenProvider = { "" }
```

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="getTask"></a>
# **getTask**
> GetTask200Response getTask(taskId)

Retrieve task

Retrieve the workflow task with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowTasksApi()
val taskId : kotlin.String = taskId_example // kotlin.String | The ID of the task
try {
    val result : GetTask200Response = apiInstance.getTask(taskId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowTasksApi#getTask")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowTasksApi#getTask")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **taskId** | **kotlin.String**| The ID of the task | |

### Return type

[**GetTask200Response**](GetTask200Response.md)

### Authorization


Configure BearerAuth statically:
```kotlin
ApiClient.accessToken = ""
```
Configure BearerAuth dynamically:
```kotlin
apiInstance.accessTokenProvider = { "" }
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="getTaskRun"></a>
# **getTaskRun**
> CreateTask202Response getTaskRun(taskRunId)

Retrieve task run

Retrieve the workflow task run with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowTasksApi()
val taskRunId : kotlin.String = taskRunId_example // kotlin.String | The ID of the task run
try {
    val result : CreateTask202Response = apiInstance.getTaskRun(taskRunId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowTasksApi#getTaskRun")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowTasksApi#getTaskRun")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **taskRunId** | **kotlin.String**| The ID of the task run | |

### Return type

[**CreateTask202Response**](CreateTask202Response.md)

### Authorization


Configure BearerAuth statically:
```kotlin
ApiClient.accessToken = ""
```
Configure BearerAuth dynamically:
```kotlin
apiInstance.accessTokenProvider = { "" }
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="listTaskRuns"></a>
# **listTaskRuns**
> kotlin.collections.List&lt;TaskRunWithCursor&gt; listTaskRuns(cursor, limit, taskSlug, rootTaskRunId, ownerId, workflowVersionId, workflowId, project, environment, region)

List task runs

List task runs that match the provided filters. If no filters are provided, all task runs accessible by the authenticated user are returned.  &#x60;project&#x60; and &#x60;environment&#x60; return task runs from the workflows in that project or environment. Other filters narrow the result further: a &#x60;workflowId&#x60; outside the project is rejected, and a &#x60;workflowId&#x60; or &#x60;taskSlug&#x60; that names a workflow outside the environment matches nothing. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowTasksApi()
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val taskSlug : kotlin.collections.List<kotlin.String> = ["my-workflow-slug/my-task","my-workflow-slug/my-task:SHA123"] // kotlin.collections.List<kotlin.String> | An array of task slugs in the format workflow-slug/task-name. An optional version can be appended (workflow-slug/task-name:version). If no version is provided, the latest version is used.
val rootTaskRunId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of root task run IDs to filter on
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val workflowVersionId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of workflow version IDs
val workflowId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of workflow IDs
val project : kotlin.String = prj-d0hp8fs9c44c73a6f1qg // kotlin.String | The ID of a project. Returns only task runs from workflows in this project.
val environment : kotlin.String = evm-d0hp8fs9c44c73a6f1qg // kotlin.String | The ID of an environment. Returns only task runs from workflows in this environment.
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<TaskRunWithCursor> = apiInstance.listTaskRuns(cursor, limit, taskSlug, rootTaskRunId, ownerId, workflowVersionId, workflowId, project, environment, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowTasksApi#listTaskRuns")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowTasksApi#listTaskRuns")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **taskSlug** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of task slugs in the format workflow-slug/task-name. An optional version can be appended (workflow-slug/task-name:version). If no version is provided, the latest version is used. | [optional] |
| **rootTaskRunId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of root task run IDs to filter on | [optional] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **workflowVersionId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of workflow version IDs | [optional] |
| **workflowId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of workflow IDs | [optional] |
| **project** | **kotlin.String**| The ID of a project. Returns only task runs from workflows in this project. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment. Returns only task runs from workflows in this environment. | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;TaskRunWithCursor&gt;**](TaskRunWithCursor.md)

### Authorization


Configure BearerAuth statically:
```kotlin
ApiClient.accessToken = ""
```
Configure BearerAuth dynamically:
```kotlin
apiInstance.accessTokenProvider = { "" }
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="listTasks"></a>
# **listTasks**
> kotlin.collections.List&lt;TaskWithCursor&gt; listTasks(ownerId, taskSlug, workflowVersionId, workflowId, cursor, limit)

List tasks

List workflow tasks that match the provided filters. If no filters are provided, all task definitions accessible by the authenticated user are returned.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowTasksApi()
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val taskSlug : kotlin.collections.List<kotlin.String> = ["my-workflow-slug/my-task","my-workflow-slug/my-task:SHA123"] // kotlin.collections.List<kotlin.String> | An array of task slugs in the format workflow-slug/task-name. An optional version can be appended (workflow-slug/task-name:version). If no version is provided, the latest version is used.
val workflowVersionId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of workflow version IDs
val workflowId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of workflow IDs
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<TaskWithCursor> = apiInstance.listTasks(ownerId, taskSlug, workflowVersionId, workflowId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowTasksApi#listTasks")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowTasksApi#listTasks")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **taskSlug** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of task slugs in the format workflow-slug/task-name. An optional version can be appended (workflow-slug/task-name:version). If no version is provided, the latest version is used. | [optional] |
| **workflowVersionId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of workflow version IDs | [optional] |
| **workflowId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of workflow IDs | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;TaskWithCursor&gt;**](TaskWithCursor.md)

### Authorization


Configure BearerAuth statically:
```kotlin
ApiClient.accessToken = ""
```
Configure BearerAuth dynamically:
```kotlin
apiInstance.accessTokenProvider = { "" }
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="streamTaskRunsEvents"></a>
# **streamTaskRunsEvents**
> kotlin.String streamTaskRunsEvents(taskRunIds, accept)

Stream realtime events (SSE)

Establishes a unidirectional event stream. The server sends events as lines formatted per the SSE spec. Clients should set &#x60;Accept: text/event-stream&#x60; and keep the connection open.  The server sends a &#x60;task.completed&#x60; event whenever a requested task run reaches any terminal state (&#x60;completed&#x60;, &#x60;failed&#x60;, or &#x60;canceled&#x60;). The &#x60;status&#x60; field of the payload indicates which state was reached.  The server automatically closes the stream in the following cases:  - All requested task runs have reached a terminal state. - The stream has not sent any events for 30 minutes.  For tasks with a timeout higher than 30 minutes, waiting clients should fall back to polling with the [Retrieve task run](https://api-docs.render.com/reference/gettaskrun) endpoint. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowTasksApi()
val taskRunIds : kotlin.collections.List<kotlin.String> = ["trn-1234","trn-5678"] // kotlin.collections.List<kotlin.String> | Filter to a subset of task run IDs.
val accept : kotlin.String = accept_example // kotlin.String | Must be `text/event-stream`.
try {
    val result : kotlin.String = apiInstance.streamTaskRunsEvents(taskRunIds, accept)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowTasksApi#streamTaskRunsEvents")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowTasksApi#streamTaskRunsEvents")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **taskRunIds** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter to a subset of task run IDs. | |
| **accept** | **kotlin.String**| Must be &#x60;text/event-stream&#x60;. | [optional] [enum: text/event-stream] |

### Return type

**kotlin.String**

### Authorization


Configure BearerAuth statically:
```kotlin
ApiClient.accessToken = ""
```
Configure BearerAuth dynamically:
```kotlin
apiInstance.accessTokenProvider = { "" }
```

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

