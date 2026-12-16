# RedisDeprecatedApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createRedis**](RedisDeprecatedApi.md#createRedis) | **POST** /redis | Create Redis instance |
| [**deleteRedis**](RedisDeprecatedApi.md#deleteRedis) | **DELETE** /redis/{redisId} | Delete Redis instance |
| [**listRedis**](RedisDeprecatedApi.md#listRedis) | **GET** /redis | List Redis instances |
| [**resumeRedis**](RedisDeprecatedApi.md#resumeRedis) | **POST** /redis/{redisId}/resume | Resume Redis instance |
| [**retrieveRedis**](RedisDeprecatedApi.md#retrieveRedis) | **GET** /redis/{redisId} | Retrieve Redis instance |
| [**retrieveRedisConnectionInfo**](RedisDeprecatedApi.md#retrieveRedisConnectionInfo) | **GET** /redis/{redisId}/connection-info | Retrieve Redis connection info |
| [**suspendRedis**](RedisDeprecatedApi.md#suspendRedis) | **POST** /redis/{redisId}/suspend | Suspend Redis instance |
| [**updateRedis**](RedisDeprecatedApi.md#updateRedis) | **PATCH** /redis/{redisId} | Update Redis instance |


<a id="createRedis"></a>
# **createRedis**
> RedisDetail createRedis(redisPOSTInput)

Create Redis instance

Create a new Redis instance. This API is deprecated in favor of the Key Value API. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RedisDeprecatedApi()
val redisPOSTInput : RedisPOSTInput =  // RedisPOSTInput | 
try {
    val result : RedisDetail = apiInstance.createRedis(redisPOSTInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RedisDeprecatedApi#createRedis")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RedisDeprecatedApi#createRedis")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **redisPOSTInput** | [**RedisPOSTInput**](RedisPOSTInput.md)|  | |

### Return type

[**RedisDetail**](RedisDetail.md)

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

<a id="deleteRedis"></a>
# **deleteRedis**
> deleteRedis(redisId)

Delete Redis instance

Delete a Redis instance by ID. This API is deprecated in favor of the Key Value API. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RedisDeprecatedApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
try {
    apiInstance.deleteRedis(redisId)
} catch (e: ClientException) {
    println("4xx response calling RedisDeprecatedApi#deleteRedis")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RedisDeprecatedApi#deleteRedis")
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

<a id="listRedis"></a>
# **listRedis**
> kotlin.collections.List&lt;RedisWithCursor&gt; listRedis(name, region, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, environmentId, cursor, limit)

List Redis instances

List Redis instances matching the provided filters. If no filters are provided, all Redis instances are returned. This API is deprecated in favor of the Key Value API. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RedisDeprecatedApi()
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
    val result : kotlin.collections.List<RedisWithCursor> = apiInstance.listRedis(name, region, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, environmentId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RedisDeprecatedApi#listRedis")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RedisDeprecatedApi#listRedis")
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

[**kotlin.collections.List&lt;RedisWithCursor&gt;**](RedisWithCursor.md)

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

<a id="resumeRedis"></a>
# **resumeRedis**
> resumeRedis(redisId)

Resume Redis instance

Resume a Redis instance by ID. This API is deprecated in favor of the Key Value API. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RedisDeprecatedApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
try {
    apiInstance.resumeRedis(redisId)
} catch (e: ClientException) {
    println("4xx response calling RedisDeprecatedApi#resumeRedis")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RedisDeprecatedApi#resumeRedis")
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

<a id="retrieveRedis"></a>
# **retrieveRedis**
> RedisDetail retrieveRedis(redisId)

Retrieve Redis instance

Retrieve a Redis instance by ID. This API is deprecated in favor of the Key Value API. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RedisDeprecatedApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
try {
    val result : RedisDetail = apiInstance.retrieveRedis(redisId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RedisDeprecatedApi#retrieveRedis")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RedisDeprecatedApi#retrieveRedis")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **redisId** | **kotlin.String**|  | |

### Return type

[**RedisDetail**](RedisDetail.md)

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

<a id="retrieveRedisConnectionInfo"></a>
# **retrieveRedisConnectionInfo**
> RedisConnectionInfo retrieveRedisConnectionInfo(redisId)

Retrieve Redis connection info

Retrieve connection info for a Redis instance by ID. Connection info includes sensitive information. This API is deprecated in favor of the Key Value API. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RedisDeprecatedApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
try {
    val result : RedisConnectionInfo = apiInstance.retrieveRedisConnectionInfo(redisId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RedisDeprecatedApi#retrieveRedisConnectionInfo")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RedisDeprecatedApi#retrieveRedisConnectionInfo")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **redisId** | **kotlin.String**|  | |

### Return type

[**RedisConnectionInfo**](RedisConnectionInfo.md)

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

<a id="suspendRedis"></a>
# **suspendRedis**
> suspendRedis(redisId)

Suspend Redis instance

Suspend a Redis instance by ID. This API is deprecated in favor of the Key Value API. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RedisDeprecatedApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
try {
    apiInstance.suspendRedis(redisId)
} catch (e: ClientException) {
    println("4xx response calling RedisDeprecatedApi#suspendRedis")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RedisDeprecatedApi#suspendRedis")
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

<a id="updateRedis"></a>
# **updateRedis**
> RedisDetail updateRedis(redisId, redisPATCHInput)

Update Redis instance

Update a Redis instance by ID. This API is deprecated in favor of the Key Value API. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RedisDeprecatedApi()
val redisId : kotlin.String = redisId_example // kotlin.String | 
val redisPATCHInput : RedisPATCHInput =  // RedisPATCHInput | 
try {
    val result : RedisDetail = apiInstance.updateRedis(redisId, redisPATCHInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RedisDeprecatedApi#updateRedis")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RedisDeprecatedApi#updateRedis")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **redisId** | **kotlin.String**|  | |
| **redisPATCHInput** | [**RedisPATCHInput**](RedisPATCHInput.md)|  | |

### Return type

[**RedisDetail**](RedisDetail.md)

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

