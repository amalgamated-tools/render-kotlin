# NotificationSettingsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**listNotificationOverrides**](NotificationSettingsApi.md#listNotificationOverrides) | **GET** /notification-settings/overrides | List notification overrides |
| [**patchOwnerNotificationSettings**](NotificationSettingsApi.md#patchOwnerNotificationSettings) | **PATCH** /notification-settings/owners/{ownerId} | Update notification settings |
| [**patchServiceNotificationOverrides**](NotificationSettingsApi.md#patchServiceNotificationOverrides) | **PATCH** /notification-settings/overrides/services/{serviceId} | Update notification override |
| [**retrieveOwnerNotificationSettings**](NotificationSettingsApi.md#retrieveOwnerNotificationSettings) | **GET** /notification-settings/owners/{ownerId} | Retrieve notification settings |
| [**retrieveServiceNotificationOverrides**](NotificationSettingsApi.md#retrieveServiceNotificationOverrides) | **GET** /notification-settings/overrides/services/{serviceId} | Retrieve notification override |


<a id="listNotificationOverrides"></a>
# **listNotificationOverrides**
> kotlin.collections.List&lt;NotificationOverrideWithCursor&gt; listNotificationOverrides(ownerId, serviceId, cursor, limit)

List notification overrides

List notification overrides matching the provided filters. If no filters are provided, returns all notification overrides for all workspaces the user belongs to. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = NotificationSettingsApi()
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val serviceId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for resources by service ID
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<NotificationOverrideWithCursor> = apiInstance.listNotificationOverrides(ownerId, serviceId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationSettingsApi#listNotificationOverrides")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationSettingsApi#listNotificationOverrides")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **serviceId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for resources by service ID | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;NotificationOverrideWithCursor&gt;**](NotificationOverrideWithCursor.md)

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

<a id="patchOwnerNotificationSettings"></a>
# **patchOwnerNotificationSettings**
> RetrieveOwnerNotificationSettings200Response patchOwnerNotificationSettings(ownerId, patchOwnerNotificationSettingsRequest)

Update notification settings

Update notification settings for the owner with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = NotificationSettingsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return resources for
val patchOwnerNotificationSettingsRequest : PatchOwnerNotificationSettingsRequest =  // PatchOwnerNotificationSettingsRequest | 
try {
    val result : RetrieveOwnerNotificationSettings200Response = apiInstance.patchOwnerNotificationSettings(ownerId, patchOwnerNotificationSettingsRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationSettingsApi#patchOwnerNotificationSettings")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationSettingsApi#patchOwnerNotificationSettings")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return resources for | |
| **patchOwnerNotificationSettingsRequest** | [**PatchOwnerNotificationSettingsRequest**](PatchOwnerNotificationSettingsRequest.md)|  | |

### Return type

[**RetrieveOwnerNotificationSettings200Response**](RetrieveOwnerNotificationSettings200Response.md)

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

<a id="patchServiceNotificationOverrides"></a>
# **patchServiceNotificationOverrides**
> RetrieveServiceNotificationOverrides200Response patchServiceNotificationOverrides(serviceId, patchServiceNotificationOverridesRequest)

Update notification override

Update the notification override for the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = NotificationSettingsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val patchServiceNotificationOverridesRequest : PatchServiceNotificationOverridesRequest =  // PatchServiceNotificationOverridesRequest | 
try {
    val result : RetrieveServiceNotificationOverrides200Response = apiInstance.patchServiceNotificationOverrides(serviceId, patchServiceNotificationOverridesRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationSettingsApi#patchServiceNotificationOverrides")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationSettingsApi#patchServiceNotificationOverrides")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **patchServiceNotificationOverridesRequest** | [**PatchServiceNotificationOverridesRequest**](PatchServiceNotificationOverridesRequest.md)|  | |

### Return type

[**RetrieveServiceNotificationOverrides200Response**](RetrieveServiceNotificationOverrides200Response.md)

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

<a id="retrieveOwnerNotificationSettings"></a>
# **retrieveOwnerNotificationSettings**
> RetrieveOwnerNotificationSettings200Response retrieveOwnerNotificationSettings(ownerId)

Retrieve notification settings

Retrieve notification settings for the owner with the provided ID.  Note that you provide an owner ID to this endpoint, not the ID for a particular resource. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = NotificationSettingsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return resources for
try {
    val result : RetrieveOwnerNotificationSettings200Response = apiInstance.retrieveOwnerNotificationSettings(ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationSettingsApi#retrieveOwnerNotificationSettings")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationSettingsApi#retrieveOwnerNotificationSettings")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return resources for | |

### Return type

[**RetrieveOwnerNotificationSettings200Response**](RetrieveOwnerNotificationSettings200Response.md)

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

<a id="retrieveServiceNotificationOverrides"></a>
# **retrieveServiceNotificationOverrides**
> RetrieveServiceNotificationOverrides200Response retrieveServiceNotificationOverrides(serviceId)

Retrieve notification override

Retrieve the notification override for the service with the provided ID.  Note that you provide a service ID to this endpoint, not the ID for a particular override. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = NotificationSettingsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    val result : RetrieveServiceNotificationOverrides200Response = apiInstance.retrieveServiceNotificationOverrides(serviceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling NotificationSettingsApi#retrieveServiceNotificationOverrides")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling NotificationSettingsApi#retrieveServiceNotificationOverrides")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |

### Return type

[**RetrieveServiceNotificationOverrides200Response**](RetrieveServiceNotificationOverrides200Response.md)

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

