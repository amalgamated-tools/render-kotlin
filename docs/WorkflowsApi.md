# WorkflowsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createWorkflow**](WorkflowsApi.md#createWorkflow) | **POST** /workflows | Create a workflow |
| [**createWorkflowVersion**](WorkflowsApi.md#createWorkflowVersion) | **POST** /workflowversions | Deploy a workflow version |
| [**deleteWorkflow**](WorkflowsApi.md#deleteWorkflow) | **DELETE** /workflows/{workflowId} | Delete workflow |
| [**getWorkflow**](WorkflowsApi.md#getWorkflow) | **GET** /workflows/{workflowId} | Retrieve workflow |
| [**getWorkflowVersion**](WorkflowsApi.md#getWorkflowVersion) | **GET** /workflowversions/{workflowVersionId} | Retrieve workflow version |
| [**listWorkflowVersions**](WorkflowsApi.md#listWorkflowVersions) | **GET** /workflowversions | List workflow versions |
| [**listWorkflows**](WorkflowsApi.md#listWorkflows) | **GET** /workflows | List workflows |
| [**updateWorkflow**](WorkflowsApi.md#updateWorkflow) | **PATCH** /workflows/{workflowId} | Update workflow |


<a id="createWorkflow"></a>
# **createWorkflow**
> CreateWorkflow201Response createWorkflow(createWorkflowRequest)

Create a workflow

Create a new workflow service with the specified configuration.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowsApi()
val createWorkflowRequest : CreateWorkflowRequest =  // CreateWorkflowRequest | 
try {
    val result : CreateWorkflow201Response = apiInstance.createWorkflow(createWorkflowRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#createWorkflow")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#createWorkflow")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createWorkflowRequest** | [**CreateWorkflowRequest**](CreateWorkflowRequest.md)|  | |

### Return type

[**CreateWorkflow201Response**](CreateWorkflow201Response.md)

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

<a id="createWorkflowVersion"></a>
# **createWorkflowVersion**
> CreateWorkflowVersion201Response createWorkflowVersion(createWorkflowVersionRequest)

Deploy a workflow version

Creates and deploys a new version of a workflow.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowsApi()
val createWorkflowVersionRequest : CreateWorkflowVersionRequest =  // CreateWorkflowVersionRequest | 
try {
    val result : CreateWorkflowVersion201Response = apiInstance.createWorkflowVersion(createWorkflowVersionRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#createWorkflowVersion")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#createWorkflowVersion")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createWorkflowVersionRequest** | [**CreateWorkflowVersionRequest**](CreateWorkflowVersionRequest.md)|  | |

### Return type

[**CreateWorkflowVersion201Response**](CreateWorkflowVersion201Response.md)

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

<a id="deleteWorkflow"></a>
# **deleteWorkflow**
> deleteWorkflow(workflowId)

Delete workflow

Delete the workflow service with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowsApi()
val workflowId : kotlin.String = workflowId_example // kotlin.String | The ID of the workflow
try {
    apiInstance.deleteWorkflow(workflowId)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#deleteWorkflow")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#deleteWorkflow")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **workflowId** | **kotlin.String**| The ID of the workflow | |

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

<a id="getWorkflow"></a>
# **getWorkflow**
> CreateWorkflow201Response getWorkflow(workflowId)

Retrieve workflow

Retrieve the workflow service with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowsApi()
val workflowId : kotlin.String = workflowId_example // kotlin.String | The ID of the workflow
try {
    val result : CreateWorkflow201Response = apiInstance.getWorkflow(workflowId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#getWorkflow")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#getWorkflow")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **workflowId** | **kotlin.String**| The ID of the workflow | |

### Return type

[**CreateWorkflow201Response**](CreateWorkflow201Response.md)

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

<a id="getWorkflowVersion"></a>
# **getWorkflowVersion**
> CreateWorkflowVersion201Response getWorkflowVersion(workflowVersionId)

Retrieve workflow version

Retrieve the specific workflow service version with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowsApi()
val workflowVersionId : kotlin.String = workflowVersionId_example // kotlin.String | The ID of the workflow version
try {
    val result : CreateWorkflowVersion201Response = apiInstance.getWorkflowVersion(workflowVersionId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#getWorkflowVersion")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#getWorkflowVersion")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **workflowVersionId** | **kotlin.String**| The ID of the workflow version | |

### Return type

[**CreateWorkflowVersion201Response**](CreateWorkflowVersion201Response.md)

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

<a id="listWorkflowVersions"></a>
# **listWorkflowVersions**
> kotlin.collections.List&lt;WorkflowVersionWithCursor&gt; listWorkflowVersions(ownerId, workflowID, workflowVersionId, cursor, limit)

List workflow versions

List known versions of the workflow service with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowsApi()
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val workflowID : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The IDs of the workflows to return resources for
val workflowVersionId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The IDs of the workflow versions to return resources for
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<WorkflowVersionWithCursor> = apiInstance.listWorkflowVersions(ownerId, workflowID, workflowVersionId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#listWorkflowVersions")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#listWorkflowVersions")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **workflowID** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The IDs of the workflows to return resources for | [optional] |
| **workflowVersionId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The IDs of the workflow versions to return resources for | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;WorkflowVersionWithCursor&gt;**](WorkflowVersionWithCursor.md)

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

<a id="listWorkflows"></a>
# **listWorkflows**
> kotlin.collections.List&lt;WorkflowWithCursor&gt; listWorkflows(name, ownerId, workflowID, environmentId, cursor, limit)

List workflows

List workflows that match the provided filters. If no filters are provided, all workflows accessible by the authenticated user are returned.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowsApi()
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by name
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val workflowID : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The IDs of the workflows to return resources for
val environmentId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for resources that belong to an environment
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<WorkflowWithCursor> = apiInstance.listWorkflows(name, ownerId, workflowID, environmentId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#listWorkflows")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#listWorkflows")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by name | [optional] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **workflowID** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The IDs of the workflows to return resources for | [optional] |
| **environmentId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for resources that belong to an environment | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;WorkflowWithCursor&gt;**](WorkflowWithCursor.md)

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

<a id="updateWorkflow"></a>
# **updateWorkflow**
> CreateWorkflow201Response updateWorkflow(workflowId, updateWorkflowRequest)

Update workflow

Update the workflow service with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowsApi()
val workflowId : kotlin.String = workflowId_example // kotlin.String | The ID of the workflow
val updateWorkflowRequest : UpdateWorkflowRequest =  // UpdateWorkflowRequest | 
try {
    val result : CreateWorkflow201Response = apiInstance.updateWorkflow(workflowId, updateWorkflowRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowsApi#updateWorkflow")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowsApi#updateWorkflow")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **workflowId** | **kotlin.String**| The ID of the workflow | |
| **updateWorkflowRequest** | [**UpdateWorkflowRequest**](UpdateWorkflowRequest.md)|  | |

### Return type

[**CreateWorkflow201Response**](CreateWorkflow201Response.md)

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

