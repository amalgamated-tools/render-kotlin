# KeyValueApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createKeyValue**](KeyValueApi.md#createKeyValue) | **POST** /key-value | Create Key Value instance |
| [**deleteKeyValue**](KeyValueApi.md#deleteKeyValue) | **DELETE** /key-value/{redisId} | Delete Key Value instance |
| [**listKeyValue**](KeyValueApi.md#listKeyValue) | **GET** /key-value | List Key Value instances |
| [**resumeKeyValue**](KeyValueApi.md#resumeKeyValue) | **POST** /key-value/{redisId}/resume | Resume Key Value instance |
| [**retrieveKeyValue**](KeyValueApi.md#retrieveKeyValue) | **GET** /key-value/{redisId} | Retrieve Key Value instance |
| [**retrieveKeyValueConnectionInfo**](KeyValueApi.md#retrieveKeyValueConnectionInfo) | **GET** /key-value/{redisId}/connection-info | Retrieve Key Value connection info |
| [**suspendKeyValue**](KeyValueApi.md#suspendKeyValue) | **POST** /key-value/{redisId}/suspend | Suspend Key Value instance |
| [**updateKeyValue**](KeyValueApi.md#updateKeyValue) | **PATCH** /key-value/{redisId} | Update Key Value instance |


<a id="createKeyValue"></a>
# **createKeyValue**
> KeyValueDetail createKeyValue(keyValuePOSTInput)

Create Key Value instance

Create a new Key Value instance. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = KeyValueApi()
val keyValuePOSTInput : KeyValuePOSTInput =  // KeyValuePOSTInput | 
try {
    val result : KeyValueDetail = apiInstance.createKeyValue(keyValuePOSTInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling KeyValueApi#createKeyValue")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling KeyValueApi#createKeyValue")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **keyValuePOSTInput** | [**KeyValuePOSTInput**](KeyValuePOSTInput.md)|  | |

### Return type

[**KeyValueDetail**](KeyValueDetail.md)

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

<a id="deleteKeyValue"></a>
# **deleteKeyValue**
> deleteKeyValue(redisId)

Delete Key Value instance

Delete a Key Value instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = KeyValueApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
try {
    apiInstance.deleteKeyValue(redisId)
} catch (e: ClientException) {
    println("4xx response calling KeyValueApi#deleteKeyValue")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling KeyValueApi#deleteKeyValue")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **redisId** | **kotlin.String**|  | |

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

<a id="listKeyValue"></a>
# **listKeyValue**
> kotlin.collections.List&lt;KeyValueWithCursor&gt; listKeyValue(name, region, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, environmentId, cursor, limit)

List Key Value instances

List Key Value instances matching the provided filters. If no filters are provided, all Key Value instances are returned. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = KeyValueApi()
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by name
val region : kotlin.collections.List<Region> =  // kotlin.collections.List<Region> | Filter by resource region
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created after a certain time (specified as an ISO 8601 timestamp)
val updatedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated before a certain time (specified as an ISO 8601 timestamp)
val updatedAfter : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated after a certain time (specified as an ISO 8601 timestamp)
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val environmentId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for resources that belong to an environment
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<KeyValueWithCursor> = apiInstance.listKeyValue(name, region, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, environmentId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling KeyValueApi#listKeyValue")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling KeyValueApi#listKeyValue")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by name | [optional] |
| **region** | [**kotlin.collections.List&lt;Region&gt;**](Region.md)| Filter by resource region | [optional] |
| **createdBefore** | **java.time.OffsetDateTime**| Filter for resources created before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **createdAfter** | **java.time.OffsetDateTime**| Filter for resources created after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedBefore** | **java.time.OffsetDateTime**| Filter for resources updated before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedAfter** | **java.time.OffsetDateTime**| Filter for resources updated after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **environmentId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for resources that belong to an environment | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;KeyValueWithCursor&gt;**](KeyValueWithCursor.md)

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

<a id="resumeKeyValue"></a>
# **resumeKeyValue**
> resumeKeyValue(redisId)

Resume Key Value instance

Resume a Key Value instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = KeyValueApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
try {
    apiInstance.resumeKeyValue(redisId)
} catch (e: ClientException) {
    println("4xx response calling KeyValueApi#resumeKeyValue")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling KeyValueApi#resumeKeyValue")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **redisId** | **kotlin.String**|  | |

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

<a id="retrieveKeyValue"></a>
# **retrieveKeyValue**
> KeyValueDetail retrieveKeyValue(redisId)

Retrieve Key Value instance

Retrieve a Key Value instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = KeyValueApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
try {
    val result : KeyValueDetail = apiInstance.retrieveKeyValue(redisId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling KeyValueApi#retrieveKeyValue")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling KeyValueApi#retrieveKeyValue")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **redisId** | **kotlin.String**|  | |

### Return type

[**KeyValueDetail**](KeyValueDetail.md)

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

<a id="retrieveKeyValueConnectionInfo"></a>
# **retrieveKeyValueConnectionInfo**
> KeyValueConnectionInfo retrieveKeyValueConnectionInfo(redisId)

Retrieve Key Value connection info

Retrieve connection info for a Key Value instance by ID. Connection info includes sensitive information. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = KeyValueApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
try {
    val result : KeyValueConnectionInfo = apiInstance.retrieveKeyValueConnectionInfo(redisId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling KeyValueApi#retrieveKeyValueConnectionInfo")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling KeyValueApi#retrieveKeyValueConnectionInfo")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **redisId** | **kotlin.String**|  | |

### Return type

[**KeyValueConnectionInfo**](KeyValueConnectionInfo.md)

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

<a id="suspendKeyValue"></a>
# **suspendKeyValue**
> suspendKeyValue(redisId)

Suspend Key Value instance

Suspend a Key Value instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = KeyValueApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
try {
    apiInstance.suspendKeyValue(redisId)
} catch (e: ClientException) {
    println("4xx response calling KeyValueApi#suspendKeyValue")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling KeyValueApi#suspendKeyValue")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **redisId** | **kotlin.String**|  | |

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

<a id="updateKeyValue"></a>
# **updateKeyValue**
> KeyValueDetail updateKeyValue(redisId, keyValuePATCHInput)

Update Key Value instance

Update a Key Value instance by ID. Note that changing your plan, max memory policy, or persistence mode will restart your Key Value instance. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = KeyValueApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
val keyValuePATCHInput : KeyValuePATCHInput =  // KeyValuePATCHInput | 
try {
    val result : KeyValueDetail = apiInstance.updateKeyValue(redisId, keyValuePATCHInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling KeyValueApi#updateKeyValue")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling KeyValueApi#updateKeyValue")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **redisId** | **kotlin.String**|  | |
| **keyValuePATCHInput** | [**KeyValuePATCHInput**](KeyValuePATCHInput.md)|  | |

### Return type

[**KeyValueDetail**](KeyValueDetail.md)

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

