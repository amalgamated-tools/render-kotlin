# OneOffJobsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**cancelJob**](OneOffJobsApi.md#cancelJob) | **POST** /services/{serviceId}/jobs/{jobId}/cancel | Cancel running job |
| [**listJob**](OneOffJobsApi.md#listJob) | **GET** /services/{serviceId}/jobs | List jobs |
| [**postJob**](OneOffJobsApi.md#postJob) | **POST** /services/{serviceId}/jobs | Create job |
| [**retrieveJob**](OneOffJobsApi.md#retrieveJob) | **GET** /services/{serviceId}/jobs/{jobId} | Retrieve job |


<a id="cancelJob"></a>
# **cancelJob**
> PostJob201Response cancelJob(serviceId, jobId)

Cancel running job

Cancel a particular one-off job for a particular service. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = OneOffJobsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val jobId : kotlin.String = job-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the job
try {
    val result : PostJob201Response = apiInstance.cancelJob(serviceId, jobId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OneOffJobsApi#cancelJob")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OneOffJobsApi#cancelJob")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **jobId** | **kotlin.String**| The ID of the job | |

### Return type

[**PostJob201Response**](PostJob201Response.md)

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

<a id="listJob"></a>
# **listJob**
> kotlin.collections.List&lt;JobWithCursor&gt; listJob(serviceId, cursor, limit, status, createdBefore, createdAfter, startedBefore, startedAfter, finishedBefore, finishedAfter)

List jobs

List jobs for the provided service that match the provided filters. If no filters are provided, all jobs for the service are returned. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = OneOffJobsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val status : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for the status of the job (`pending`, `running`, `succeeded`, `failed`, or `canceled`)
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for jobs created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for jobs created after a certain time (specified as an ISO 8601 timestamp)
val startedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for jobs started before a certain time (specified as an ISO 8601 timestamp)
val startedAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for jobs started after a certain time (specified as an ISO 8601 timestamp)
val finishedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for jobs finished before a certain time (specified as an ISO 8601 timestamp)
val finishedAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for jobs finished after a certain time (specified as an ISO 8601 timestamp)
try {
    val result : kotlin.collections.List<JobWithCursor> = apiInstance.listJob(serviceId, cursor, limit, status, createdBefore, createdAfter, startedBefore, startedAfter, finishedBefore, finishedAfter)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OneOffJobsApi#listJob")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OneOffJobsApi#listJob")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **status** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for the status of the job (&#x60;pending&#x60;, &#x60;running&#x60;, &#x60;succeeded&#x60;, &#x60;failed&#x60;, or &#x60;canceled&#x60;) | [optional] [enum: pending, running, succeeded, failed, canceled] |
| **createdBefore** | **java.time.OffsetDateTime**| Filter for jobs created before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **createdAfter** | **java.time.OffsetDateTime**| Filter for jobs created after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **startedBefore** | **java.time.OffsetDateTime**| Filter for jobs started before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **startedAfter** | **java.time.OffsetDateTime**| Filter for jobs started after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **finishedBefore** | **java.time.OffsetDateTime**| Filter for jobs finished before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **finishedAfter** | **java.time.OffsetDateTime**| Filter for jobs finished after a certain time (specified as an ISO 8601 timestamp) | [optional] |

### Return type

[**kotlin.collections.List&lt;JobWithCursor&gt;**](JobWithCursor.md)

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

<a id="postJob"></a>
# **postJob**
> PostJob201Response postJob(serviceId, postJobRequest)

Create job

Create a one-off job using the provided service. For details, see [One-Off Jobs](https://render.com/docs/one-off-jobs). 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = OneOffJobsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val postJobRequest : PostJobRequest =  // PostJobRequest | 
try {
    val result : PostJob201Response = apiInstance.postJob(serviceId, postJobRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OneOffJobsApi#postJob")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OneOffJobsApi#postJob")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **postJobRequest** | [**PostJobRequest**](PostJobRequest.md)|  | |

### Return type

[**PostJob201Response**](PostJob201Response.md)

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

<a id="retrieveJob"></a>
# **retrieveJob**
> PostJob201Response retrieveJob(serviceId, jobId)

Retrieve job

Retrieve the details of a particular one-off job for a particular service. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = OneOffJobsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val jobId : kotlin.String = job-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the job
try {
    val result : PostJob201Response = apiInstance.retrieveJob(serviceId, jobId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OneOffJobsApi#retrieveJob")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OneOffJobsApi#retrieveJob")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **jobId** | **kotlin.String**| The ID of the job | |

### Return type

[**PostJob201Response**](PostJob201Response.md)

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

