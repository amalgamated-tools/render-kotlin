# ServicesHeadersApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addHeaders**](ServicesHeadersApi.md#addHeaders) | **POST** /services/{serviceId}/headers | Add header rule |
| [**deleteHeader**](ServicesHeadersApi.md#deleteHeader) | **DELETE** /services/{serviceId}/headers/{headerId} | Delete header rule |
| [**listHeaders**](ServicesHeadersApi.md#listHeaders) | **GET** /services/{serviceId}/headers | List header rules |
| [**updateHeaders**](ServicesHeadersApi.md#updateHeaders) | **PUT** /services/{serviceId}/headers | Replace header rules |


<a id="addHeaders"></a>
# **addHeaders**
> Header addHeaders(serviceId, headerInput)

Add header rule

Add a response header rule to the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesHeadersApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val headerInput : HeaderInput =  // HeaderInput | 
try {
    val result : Header = apiInstance.addHeaders(serviceId, headerInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesHeadersApi#addHeaders")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesHeadersApi#addHeaders")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **headerInput** | [**HeaderInput**](HeaderInput.md)|  | |

### Return type

[**Header**](Header.md)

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

<a id="deleteHeader"></a>
# **deleteHeader**
> deleteHeader(serviceId, headerId)

Delete header rule

Delete a particular response header rule for a particular service. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesHeadersApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val headerId : kotlin.String = headerId_example // kotlin.String | The id of the header
try {
    apiInstance.deleteHeader(serviceId, headerId)
} catch (e: ClientException) {
    println("4xx response calling ServicesHeadersApi#deleteHeader")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesHeadersApi#deleteHeader")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **headerId** | **kotlin.String**| The id of the header | |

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

<a id="listHeaders"></a>
# **listHeaders**
> kotlin.collections.List&lt;HeaderWithCursor&gt; listHeaders(serviceId, path, name, `value`, cursor, limit)

List header rules

List a particular service&#39;s response header rules that match the provided filters. If no filters are provided, all rules for the service are returned. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesHeadersApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val path : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for specific paths that headers apply to
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for header names
val `value` : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for header values
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<HeaderWithCursor> = apiInstance.listHeaders(serviceId, path, name, `value`, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesHeadersApi#listHeaders")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesHeadersApi#listHeaders")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **path** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for specific paths that headers apply to | [optional] |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for header names | [optional] |
| **&#x60;value&#x60;** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for header values | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;HeaderWithCursor&gt;**](HeaderWithCursor.md)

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

<a id="updateHeaders"></a>
# **updateHeaders**
> kotlin.collections.List&lt;Header&gt; updateHeaders(serviceId, headerInput)

Replace header rules

Replace all header rules for a particular service with the provided list.  **This deletes all existing header rules for the service that aren&#39;t included in the request.** 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesHeadersApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val headerInput : kotlin.collections.List<HeaderInput> =  // kotlin.collections.List<HeaderInput> | 
try {
    val result : kotlin.collections.List<Header> = apiInstance.updateHeaders(serviceId, headerInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesHeadersApi#updateHeaders")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesHeadersApi#updateHeaders")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **headerInput** | [**kotlin.collections.List&lt;HeaderInput&gt;**](HeaderInput.md)|  | |

### Return type

[**kotlin.collections.List&lt;Header&gt;**](Header.md)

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

