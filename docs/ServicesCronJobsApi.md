# ServicesCronJobsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**cancelCronJobRun**](ServicesCronJobsApi.md#cancelCronJobRun) | **DELETE** /cron-jobs/{cronJobId}/runs | Cancel running cron job |
| [**runCronJob**](ServicesCronJobsApi.md#runCronJob) | **POST** /cron-jobs/{cronJobId}/runs | Trigger cron job run |


<a id="cancelCronJobRun"></a>
# **cancelCronJobRun**
> cancelCronJobRun(cronJobId)

Cancel running cron job

Cancel a currently running cron job.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesCronJobsApi()
val cronJobId : kotlin.String = cronJobId_example // kotlin.String | The ID of the cron job
try {
    apiInstance.cancelCronJobRun(cronJobId)
} catch (e: ClientException) {
    println("4xx response calling ServicesCronJobsApi#cancelCronJobRun")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesCronJobsApi#cancelCronJobRun")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **cronJobId** | **kotlin.String**| The ID of the cron job | |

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

<a id="runCronJob"></a>
# **runCronJob**
> CronJobRun runCronJob(cronJobId)

Trigger cron job run

Trigger a run for a cron job and cancel any active runs.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesCronJobsApi()
val cronJobId : kotlin.String = cronJobId_example // kotlin.String | The ID of the cron job
try {
    val result : CronJobRun = apiInstance.runCronJob(cronJobId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesCronJobsApi#runCronJob")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesCronJobsApi#runCronJob")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **cronJobId** | **kotlin.String**| The ID of the cron job | |

### Return type

[**CronJobRun**](CronJobRun.md)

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

