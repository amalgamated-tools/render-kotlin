# EventsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**retrieveEvent**](EventsApi.md#retrieveEvent) | **GET** /events/{eventId} | Retrieve event |


<a id="retrieveEvent"></a>
# **retrieveEvent**
> RetrieveEvent200Response retrieveEvent(eventId)

Retrieve event

Retrieve the details of a particular event 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EventsApi()
val eventId : kotlin.String = evt-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the event
try {
    val result : RetrieveEvent200Response = apiInstance.retrieveEvent(eventId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#retrieveEvent")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#retrieveEvent")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **eventId** | **kotlin.String**| The ID of the event | |

### Return type

[**RetrieveEvent200Response**](RetrieveEvent200Response.md)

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

