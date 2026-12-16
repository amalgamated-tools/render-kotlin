# ServicesRoutesApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addRoute**](ServicesRoutesApi.md#addRoute) | **POST** /services/{serviceId}/routes | Add redirect/rewrite rules |
| [**deleteRoute**](ServicesRoutesApi.md#deleteRoute) | **DELETE** /services/{serviceId}/routes/{routeId} | Delete redirect/rewrite rule |
| [**listRoutes**](ServicesRoutesApi.md#listRoutes) | **GET** /services/{serviceId}/routes | List redirect/rewrite rules |
| [**patchRoute**](ServicesRoutesApi.md#patchRoute) | **PATCH** /services/{serviceId}/routes/{routeId} | Update redirect/rewrite rule priority |
| [**putRoutes**](ServicesRoutesApi.md#putRoutes) | **PUT** /services/{serviceId}/routes | Update redirect/rewrite rules |


<a id="addRoute"></a>
# **addRoute**
> Route addRoute(serviceId, routePost)

Add redirect/rewrite rules

Add redirect/rewrite rules to the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesRoutesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val routePost : RoutePost =  // RoutePost | 
try {
    val result : Route = apiInstance.addRoute(serviceId, routePost)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesRoutesApi#addRoute")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesRoutesApi#addRoute")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **routePost** | [**RoutePost**](RoutePost.md)|  | |

### Return type

[**Route**](Route.md)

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

<a id="deleteRoute"></a>
# **deleteRoute**
> deleteRoute(serviceId, routeId)

Delete redirect/rewrite rule

Delete a particular redirect/rewrite rule for a particular service. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesRoutesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val routeId : kotlin.String = routeId_example // kotlin.String | The id of the route
try {
    apiInstance.deleteRoute(serviceId, routeId)
} catch (e: ClientException) {
    println("4xx response calling ServicesRoutesApi#deleteRoute")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesRoutesApi#deleteRoute")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **routeId** | **kotlin.String**| The id of the route | |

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

<a id="listRoutes"></a>
# **listRoutes**
> kotlin.collections.List&lt;RouteWithCursor&gt; listRoutes(serviceId, type, source, destination, cursor, limit)

List redirect/rewrite rules

List a particular service&#39;s redirect/rewrite rules that match the provided filters. If no filters are provided, all rules for the service are returned. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesRoutesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val type : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for the type of route rule
val source : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for the source path of the route
val destination : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for the destination path of the route
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<RouteWithCursor> = apiInstance.listRoutes(serviceId, type, source, destination, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesRoutesApi#listRoutes")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesRoutesApi#listRoutes")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **type** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for the type of route rule | [optional] [enum: redirect, rewrite] |
| **source** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for the source path of the route | [optional] |
| **destination** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for the destination path of the route | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;RouteWithCursor&gt;**](RouteWithCursor.md)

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

<a id="patchRoute"></a>
# **patchRoute**
> Route patchRoute(serviceId, routeId, routePatch)

Update redirect/rewrite rule priority

Update the priority for a particular redirect/rewrite rule.  To apply redirect/rewrite rules to an incoming request, Render starts from the rule with priority &#x60;0&#x60; and applies the first encountered rule that matches the request&#39;s path (if any).  Render increments the priority of other rules by &#x60;1&#x60; as necessary to make space for the updated rule. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesRoutesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val routeId : kotlin.String = routeId_example // kotlin.String | The id of the route
val routePatch : RoutePatch =  // RoutePatch | 
try {
    val result : Route = apiInstance.patchRoute(serviceId, routeId, routePatch)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesRoutesApi#patchRoute")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesRoutesApi#patchRoute")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **routeId** | **kotlin.String**| The id of the route | |
| **routePatch** | [**RoutePatch**](RoutePatch.md)|  | |

### Return type

[**Route**](Route.md)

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

<a id="putRoutes"></a>
# **putRoutes**
> kotlin.collections.List&lt;Route&gt; putRoutes(serviceId, routePut)

Update redirect/rewrite rules

Replace all redirect/rewrite rules for a particular service with the provided list.  **This deletes all existing redirect/rewrite rules for the service that aren&#39;t included in the request.**  Rule priority is assigned according to list order (the first rule in the list has the highest priority). 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesRoutesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val routePut : kotlin.collections.List<RoutePut> =  // kotlin.collections.List<RoutePut> | 
try {
    val result : kotlin.collections.List<Route> = apiInstance.putRoutes(serviceId, routePut)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesRoutesApi#putRoutes")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesRoutesApi#putRoutes")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **routePut** | [**kotlin.collections.List&lt;RoutePut&gt;**](RoutePut.md)|  | |

### Return type

[**kotlin.collections.List&lt;Route&gt;**](Route.md)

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

