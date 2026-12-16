# WorkflowFlowsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**cancelFlowRun**](WorkflowFlowsApi.md#cancelFlowRun) | **DELETE** /flow-runs/{flowRunId} | Cancel flow run |
| [**deliverFlowRunSignal**](WorkflowFlowsApi.md#deliverFlowRunSignal) | **POST** /flow-runs/{flowRunId}/signals/{channelName} | Deliver flow run signal |
| [**getFlow**](WorkflowFlowsApi.md#getFlow) | **GET** /flows/{flowId} | Retrieve flow |
| [**getFlowRun**](WorkflowFlowsApi.md#getFlowRun) | **GET** /flow-runs/{flowRunId} | Retrieve flow run |
| [**getFlowRunStep**](WorkflowFlowsApi.md#getFlowRunStep) | **GET** /flow-runs/{flowRunId}/steps/{stepSeq} | Retrieve flow run step |
| [**getFlowRunStepAttempt**](WorkflowFlowsApi.md#getFlowRunStepAttempt) | **GET** /flow-runs/{flowRunId}/steps/{stepSeq}/attempts/{attempt} | Retrieve recorded failed step attempt |
| [**listFlowRunSteps**](WorkflowFlowsApi.md#listFlowRunSteps) | **GET** /flow-runs/{flowRunId}/steps | List flow run steps |
| [**listFlowRuns**](WorkflowFlowsApi.md#listFlowRuns) | **GET** /flow-runs | List flow runs |
| [**listFlows**](WorkflowFlowsApi.md#listFlows) | **GET** /flows | List flows |
| [**startFlowRun**](WorkflowFlowsApi.md#startFlowRun) | **POST** /flow-runs | Start flow run |


<a id="cancelFlowRun"></a>
# **cancelFlowRun**
> cancelFlowRun(flowRunId)

Cancel flow run

Cancel a running flow run with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowFlowsApi()
val flowRunId : kotlin.String = frn-d0hp8fs9c44c73a6f1qg // kotlin.String | The ID of the flow run
try {
    apiInstance.cancelFlowRun(flowRunId)
} catch (e: ClientException) {
    println("4xx response calling WorkflowFlowsApi#cancelFlowRun")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowFlowsApi#cancelFlowRun")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **flowRunId** | **kotlin.String**| The ID of the flow run | |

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

<a id="deliverFlowRunSignal"></a>
# **deliverFlowRunSignal**
> DeliverFlowRunSignal201Response deliverFlowRunSignal(flowRunId, channelName, deliverFlowRunSignalRequest)

Deliver flow run signal

Deliver a signal to an active flow run on the provided channel. The flow receives the signal&#39;s payload when it waits on that channel. Returns 404 if the flow run doesn&#39;t exist, and 409 if it has already finished.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowFlowsApi()
val flowRunId : kotlin.String = frn-d0hp8fs9c44c73a6f1qg // kotlin.String | The ID of the flow run
val channelName : kotlin.String = approval // kotlin.String | The channel to deliver the signal on. The flow receives it by waiting on this channel. Use 1 to 128 letters, digits, spaces, `.`, `_` or `-`. URL-encode spaces, as in `hello%20world`.
val deliverFlowRunSignalRequest : DeliverFlowRunSignalRequest =  // DeliverFlowRunSignalRequest | 
try {
    val result : DeliverFlowRunSignal201Response = apiInstance.deliverFlowRunSignal(flowRunId, channelName, deliverFlowRunSignalRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowFlowsApi#deliverFlowRunSignal")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowFlowsApi#deliverFlowRunSignal")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **flowRunId** | **kotlin.String**| The ID of the flow run | |
| **channelName** | **kotlin.String**| The channel to deliver the signal on. The flow receives it by waiting on this channel. Use 1 to 128 letters, digits, spaces, &#x60;.&#x60;, &#x60;_&#x60; or &#x60;-&#x60;. URL-encode spaces, as in &#x60;hello%20world&#x60;. | |
| **deliverFlowRunSignalRequest** | [**DeliverFlowRunSignalRequest**](DeliverFlowRunSignalRequest.md)|  | [optional] |

### Return type

[**DeliverFlowRunSignal201Response**](DeliverFlowRunSignal201Response.md)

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

<a id="getFlow"></a>
# **getFlow**
> GetFlow200Response getFlow(flowId)

Retrieve flow

Retrieve the workflow flow with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowFlowsApi()
val flowId : kotlin.String = flw-d0hp8fs9c44c73a6f1qg // kotlin.String | The ID of the flow
try {
    val result : GetFlow200Response = apiInstance.getFlow(flowId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowFlowsApi#getFlow")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowFlowsApi#getFlow")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **flowId** | **kotlin.String**| The ID of the flow | |

### Return type

[**GetFlow200Response**](GetFlow200Response.md)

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

<a id="getFlowRun"></a>
# **getFlowRun**
> GetFlowRun200Response getFlowRun(flowRunId)

Retrieve flow run

Retrieve the flow run with the provided ID, including its input and results.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowFlowsApi()
val flowRunId : kotlin.String = frn-d0hp8fs9c44c73a6f1qg // kotlin.String | The ID of the flow run
try {
    val result : GetFlowRun200Response = apiInstance.getFlowRun(flowRunId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowFlowsApi#getFlowRun")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowFlowsApi#getFlowRun")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **flowRunId** | **kotlin.String**| The ID of the flow run | |

### Return type

[**GetFlowRun200Response**](GetFlowRun200Response.md)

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

<a id="getFlowRunStep"></a>
# **getFlowRunStep**
> GetFlowRunStep200Response getFlowRunStep(flowRunId, stepSeq, stepKey, includeAttempts)

Retrieve flow run step

Retrieve a single step of a flow run, including its input, result and error. A sequence number can cover more than one step, so pass the &#x60;stepKey&#x60; the step listing reported to address one of those.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowFlowsApi()
val flowRunId : kotlin.String = frn-d0hp8fs9c44c73a6f1qg // kotlin.String | The ID of the flow run
val stepSeq : kotlin.Int = 56 // kotlin.Int | The sequence number of the step within its flow run
val stepKey : kotlin.String = stepKey_example // kotlin.String | The SDK's key for the step, as `stepKey` reports it in the step listing. Steps that share a sequence number are told apart by it. Omit it for a step the SDK recorded without one.
val includeAttempts : kotlin.Boolean = true // kotlin.Boolean | 
try {
    val result : GetFlowRunStep200Response = apiInstance.getFlowRunStep(flowRunId, stepSeq, stepKey, includeAttempts)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowFlowsApi#getFlowRunStep")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowFlowsApi#getFlowRunStep")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **flowRunId** | **kotlin.String**| The ID of the flow run | |
| **stepSeq** | **kotlin.Int**| The sequence number of the step within its flow run | |
| **stepKey** | **kotlin.String**| The SDK&#39;s key for the step, as &#x60;stepKey&#x60; reports it in the step listing. Steps that share a sequence number are told apart by it. Omit it for a step the SDK recorded without one. | [optional] |
| **includeAttempts** | **kotlin.Boolean**|  | [optional] |

### Return type

[**GetFlowRunStep200Response**](GetFlowRunStep200Response.md)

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

<a id="getFlowRunStepAttempt"></a>
# **getFlowRunStepAttempt**
> GetFlowRunStepAttempt200Response getFlowRunStepAttempt(flowRunId, stepSeq, attempt, stepKey)

Retrieve recorded failed step attempt

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowFlowsApi()
val flowRunId : kotlin.String = frn-d0hp8fs9c44c73a6f1qg // kotlin.String | The ID of the flow run
val stepSeq : kotlin.Int = 56 // kotlin.Int | The sequence number of the step within its flow run
val attempt : kotlin.Long = 789 // kotlin.Long | 
val stepKey : kotlin.String = stepKey_example // kotlin.String | The SDK's key for the step, as `stepKey` reports it in the step listing. Steps that share a sequence number are told apart by it. Omit it for a step the SDK recorded without one.
try {
    val result : GetFlowRunStepAttempt200Response = apiInstance.getFlowRunStepAttempt(flowRunId, stepSeq, attempt, stepKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowFlowsApi#getFlowRunStepAttempt")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowFlowsApi#getFlowRunStepAttempt")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **flowRunId** | **kotlin.String**| The ID of the flow run | |
| **stepSeq** | **kotlin.Int**| The sequence number of the step within its flow run | |
| **attempt** | **kotlin.Long**|  | |
| **stepKey** | **kotlin.String**| The SDK&#39;s key for the step, as &#x60;stepKey&#x60; reports it in the step listing. Steps that share a sequence number are told apart by it. Omit it for a step the SDK recorded without one. | [optional] |

### Return type

[**GetFlowRunStepAttempt200Response**](GetFlowRunStepAttempt200Response.md)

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

<a id="listFlowRunSteps"></a>
# **listFlowRunSteps**
> ListFlowRunSteps200Response listFlowRunSteps(flowRunId, cursor, limit)

List flow run steps

List the steps a flow run has recorded, in the order the flow started them. A page can hold fewer than &#x60;limit&#x60; steps and still have more after it, so page until &#x60;hasMore&#x60; is false.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowFlowsApi()
val flowRunId : kotlin.String = frn-d0hp8fs9c44c73a6f1qg // kotlin.String | The ID of the flow run
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : ListFlowRunSteps200Response = apiInstance.listFlowRunSteps(flowRunId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowFlowsApi#listFlowRunSteps")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowFlowsApi#listFlowRunSteps")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **flowRunId** | **kotlin.String**| The ID of the flow run | |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**ListFlowRunSteps200Response**](ListFlowRunSteps200Response.md)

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

<a id="listFlowRuns"></a>
# **listFlowRuns**
> kotlin.collections.List&lt;FlowRunWithCursor&gt; listFlowRuns(cursor, limit, flowSlug, flowId, status, ownerId, workflowVersionId, workflowId)

List flow runs

List flow runs that match the provided filters. If no filters are provided, all flow runs accessible by the authenticated user are returned.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowFlowsApi()
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val flowSlug : kotlin.collections.List<kotlin.String> = ["my-workflow-slug/my-flow","my-workflow-slug/my-flow:SHA123"] // kotlin.collections.List<kotlin.String> | An array of flow slugs in the format workflow-slug/flow-name. An optional version can be appended (workflow-slug/flow-name:version). If no version is provided, the latest version is used.
val flowId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of flow IDs
val status : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of flow run statuses to filter on
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val workflowVersionId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of workflow version IDs
val workflowId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of workflow IDs
try {
    val result : kotlin.collections.List<FlowRunWithCursor> = apiInstance.listFlowRuns(cursor, limit, flowSlug, flowId, status, ownerId, workflowVersionId, workflowId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowFlowsApi#listFlowRuns")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowFlowsApi#listFlowRuns")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **flowSlug** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of flow slugs in the format workflow-slug/flow-name. An optional version can be appended (workflow-slug/flow-name:version). If no version is provided, the latest version is used. | [optional] |
| **flowId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of flow IDs | [optional] |
| **status** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of flow run statuses to filter on | [optional] [enum: pending, running, succeeded, failed, canceled, paused, suspended, sleeping] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **workflowVersionId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of workflow version IDs | [optional] |
| **workflowId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of workflow IDs | [optional] |

### Return type

[**kotlin.collections.List&lt;FlowRunWithCursor&gt;**](FlowRunWithCursor.md)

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

<a id="listFlows"></a>
# **listFlows**
> kotlin.collections.List&lt;FlowWithCursor&gt; listFlows(ownerId, flowSlug, workflowVersionId, workflowId, cursor, limit)

List flows

List workflow flows that match the provided filters. If no filters are provided, all flow definitions accessible by the authenticated user are returned.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowFlowsApi()
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val flowSlug : kotlin.collections.List<kotlin.String> = ["my-workflow-slug/my-flow","my-workflow-slug/my-flow:SHA123"] // kotlin.collections.List<kotlin.String> | An array of flow slugs in the format workflow-slug/flow-name. An optional version can be appended (workflow-slug/flow-name:version). If no version is provided, the latest version is used.
val workflowVersionId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of workflow version IDs
val workflowId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | An array of workflow IDs
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<FlowWithCursor> = apiInstance.listFlows(ownerId, flowSlug, workflowVersionId, workflowId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowFlowsApi#listFlows")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowFlowsApi#listFlows")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **flowSlug** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of flow slugs in the format workflow-slug/flow-name. An optional version can be appended (workflow-slug/flow-name:version). If no version is provided, the latest version is used. | [optional] |
| **workflowVersionId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of workflow version IDs | [optional] |
| **workflowId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| An array of workflow IDs | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;FlowWithCursor&gt;**](FlowWithCursor.md)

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

<a id="startFlowRun"></a>
# **startFlowRun**
> StartFlowRun202Response startFlowRun(startFlowRunRequest)

Start flow run

Starts a run of the workflow flow with the provided slug, passing the provided input data.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkflowFlowsApi()
val startFlowRunRequest : StartFlowRunRequest =  // StartFlowRunRequest | 
try {
    val result : StartFlowRun202Response = apiInstance.startFlowRun(startFlowRunRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkflowFlowsApi#startFlowRun")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkflowFlowsApi#startFlowRun")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startFlowRunRequest** | [**StartFlowRunRequest**](StartFlowRunRequest.md)|  | |

### Return type

[**StartFlowRun202Response**](StartFlowRun202Response.md)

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

