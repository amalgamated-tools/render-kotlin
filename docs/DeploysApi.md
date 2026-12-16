# DeploysApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**cancelDeploy**](DeploysApi.md#cancelDeploy) | **POST** /services/{serviceId}/deploys/{deployId}/cancel | Cancel deploy |
| [**createDeploy**](DeploysApi.md#createDeploy) | **POST** /services/{serviceId}/deploys | Trigger deploy |
| [**listDeploys**](DeploysApi.md#listDeploys) | **GET** /services/{serviceId}/deploys | List deploys |
| [**retrieveDeploy**](DeploysApi.md#retrieveDeploy) | **GET** /services/{serviceId}/deploys/{deployId} | Retrieve deploy |
| [**rollbackDeploy**](DeploysApi.md#rollbackDeploy) | **POST** /services/{serviceId}/rollback | Roll back deploy |


<a id="cancelDeploy"></a>
# **cancelDeploy**
> Deploy cancelDeploy(serviceId, deployId)

Cancel deploy

Cancel an in-progress deploy for a service.  Not supported for cron jobs. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DeploysApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val deployId : kotlin.String = deployId_example // kotlin.String | The ID of the deploy
try {
    val result : Deploy = apiInstance.cancelDeploy(serviceId, deployId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DeploysApi#cancelDeploy")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DeploysApi#cancelDeploy")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **deployId** | **kotlin.String**| The ID of the deploy | |

### Return type

[**Deploy**](Deploy.md)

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

<a id="createDeploy"></a>
# **createDeploy**
> Deploy createDeploy(serviceId, createDeployRequest)

Trigger deploy

Trigger a deploy for the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DeploysApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val createDeployRequest : CreateDeployRequest =  // CreateDeployRequest | 
try {
    val result : Deploy = apiInstance.createDeploy(serviceId, createDeployRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DeploysApi#createDeploy")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DeploysApi#createDeploy")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **createDeployRequest** | [**CreateDeployRequest**](CreateDeployRequest.md)|  | |

### Return type

[**Deploy**](Deploy.md)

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

<a id="listDeploys"></a>
# **listDeploys**
> kotlin.collections.List&lt;DeployWithCursor&gt; listDeploys(serviceId, status, createdBefore, createdAfter, updatedBefore, updatedAfter, finishedBefore, finishedAfter, cursor, limit)

List deploys

List deploys matching the provided filters. If no filters are provided, all deploys for the service are returned. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DeploysApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val status : kotlin.collections.List<DeployStatus> =  // kotlin.collections.List<DeployStatus> | Filter for deploys with the specified statuses
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for deploys created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for deploys created after a certain time (specified as an ISO 8601 timestamp)
val updatedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for deploys updated before a certain time (specified as an ISO 8601 timestamp)
val updatedAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for deploys updated after a certain time (specified as an ISO 8601 timestamp)
val finishedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for deploys finished before a certain time (specified as an ISO 8601 timestamp)
val finishedAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for deploys finished after a certain time (specified as an ISO 8601 timestamp)
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<DeployWithCursor> = apiInstance.listDeploys(serviceId, status, createdBefore, createdAfter, updatedBefore, updatedAfter, finishedBefore, finishedAfter, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DeploysApi#listDeploys")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DeploysApi#listDeploys")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **status** | [**kotlin.collections.List&lt;DeployStatus&gt;**](DeployStatus.md)| Filter for deploys with the specified statuses | [optional] |
| **createdBefore** | **java.time.OffsetDateTime**| Filter for deploys created before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **createdAfter** | **java.time.OffsetDateTime**| Filter for deploys created after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedBefore** | **java.time.OffsetDateTime**| Filter for deploys updated before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedAfter** | **java.time.OffsetDateTime**| Filter for deploys updated after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **finishedBefore** | **java.time.OffsetDateTime**| Filter for deploys finished before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **finishedAfter** | **java.time.OffsetDateTime**| Filter for deploys finished after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;DeployWithCursor&gt;**](DeployWithCursor.md)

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

<a id="retrieveDeploy"></a>
# **retrieveDeploy**
> Deploy retrieveDeploy(serviceId, deployId)

Retrieve deploy

Retrieve the details of a particular deploy for a particular service. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DeploysApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val deployId : kotlin.String = deployId_example // kotlin.String | The ID of the deploy
try {
    val result : Deploy = apiInstance.retrieveDeploy(serviceId, deployId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DeploysApi#retrieveDeploy")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DeploysApi#retrieveDeploy")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **deployId** | **kotlin.String**| The ID of the deploy | |

### Return type

[**Deploy**](Deploy.md)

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

<a id="rollbackDeploy"></a>
# **rollbackDeploy**
> Deploy rollbackDeploy(serviceId, rollbackDeployRequest)

Roll back deploy

Trigger a rollback to a previous deploy of the specified service.  Triggering a rollback with this endpoint does not disable autodeploys for the service. This means an autodeploy might restore changes you had intentionally rolled back.  You can toggle autodeploys for your service with the [Update service](https://api-docs.render.com/reference/update-service) endpoint or in the Render Dashboard. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DeploysApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val rollbackDeployRequest : RollbackDeployRequest =  // RollbackDeployRequest | 
try {
    val result : Deploy = apiInstance.rollbackDeploy(serviceId, rollbackDeployRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DeploysApi#rollbackDeploy")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DeploysApi#rollbackDeploy")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **rollbackDeployRequest** | [**RollbackDeployRequest**](RollbackDeployRequest.md)|  | |

### Return type

[**Deploy**](Deploy.md)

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

