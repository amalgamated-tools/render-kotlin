# MaintenanceApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**listMaintenance**](MaintenanceApi.md#listMaintenance) | **GET** /maintenance | List maintenance runs |
| [**retrieveMaintenance**](MaintenanceApi.md#retrieveMaintenance) | **GET** /maintenance/{maintenanceRunID} | Retrieve maintenance run |
| [**triggerMaintenance**](MaintenanceApi.md#triggerMaintenance) | **POST** /maintenance/{maintenanceRunID}/trigger | Trigger maintenance run |
| [**updateMaintenance**](MaintenanceApi.md#updateMaintenance) | **PATCH** /maintenance/{maintenanceRunID} | Update maintenance run |


<a id="listMaintenance"></a>
# **listMaintenance**
> kotlin.collections.List&lt;ListMaintenance200ResponseInner&gt; listMaintenance(resourceId, ownerId, state)

List maintenance runs

List scheduled and/or recent maintenance runs for specified resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MaintenanceApi()
val resourceId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | 
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val state : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | 
try {
    val result : kotlin.collections.List<ListMaintenance200ResponseInner> = apiInstance.listMaintenance(resourceId, ownerId, state)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MaintenanceApi#listMaintenance")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MaintenanceApi#listMaintenance")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **resourceId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)|  | [optional] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **state** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)|  | [optional] [enum: scheduled, in_progress, user_fix_required, cancelled, succeeded, failed] |

### Return type

[**kotlin.collections.List&lt;ListMaintenance200ResponseInner&gt;**](ListMaintenance200ResponseInner.md)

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

<a id="retrieveMaintenance"></a>
# **retrieveMaintenance**
> ListMaintenance200ResponseInner retrieveMaintenance(maintenanceRunID)

Retrieve maintenance run

Retrieve the maintenance run with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MaintenanceApi()
val maintenanceRunID : kotlin.String = mrn-cph1rs3idesc73a2b2mg // kotlin.String | 
try {
    val result : ListMaintenance200ResponseInner = apiInstance.retrieveMaintenance(maintenanceRunID)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MaintenanceApi#retrieveMaintenance")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MaintenanceApi#retrieveMaintenance")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **maintenanceRunID** | **kotlin.String**|  | |

### Return type

[**ListMaintenance200ResponseInner**](ListMaintenance200ResponseInner.md)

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

<a id="triggerMaintenance"></a>
# **triggerMaintenance**
> triggerMaintenance(maintenanceRunID)

Trigger maintenance run

Trigger the scheduled maintenance run with the provided ID.  Triggering maintenance is asynchronous. To check whether maintenance has started, use the [Retrieve maintenance run](https://api-docs.render.com/reference/retrieve-maintenance) endpoint.  As maintenance progresses, the run&#39;s &#x60;state&#x60; will change from &#x60;scheduled&#x60; to other values, such as &#x60;in_progress&#x60; and &#x60;succeeded&#x60;. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MaintenanceApi()
val maintenanceRunID : kotlin.String = mrn-cph1rs3idesc73a2b2mg // kotlin.String | 
try {
    apiInstance.triggerMaintenance(maintenanceRunID)
} catch (e: ClientException) {
    println("4xx response calling MaintenanceApi#triggerMaintenance")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MaintenanceApi#triggerMaintenance")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **maintenanceRunID** | **kotlin.String**|  | |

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

<a id="updateMaintenance"></a>
# **updateMaintenance**
> updateMaintenance(maintenanceRunID, updateMaintenanceRequest)

Update maintenance run

Update the maintenance run with the provided ID.  Updates from this endpoint are asynchronous. To check your update&#39;s status, use the [Retrieve maintenance run](https://api-docs.render.com/reference/retrieve-maintenance) endpoint. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MaintenanceApi()
val maintenanceRunID : kotlin.String = mrn-cph1rs3idesc73a2b2mg // kotlin.String | 
val updateMaintenanceRequest : UpdateMaintenanceRequest =  // UpdateMaintenanceRequest | 
try {
    apiInstance.updateMaintenance(maintenanceRunID, updateMaintenanceRequest)
} catch (e: ClientException) {
    println("4xx response calling MaintenanceApi#updateMaintenance")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MaintenanceApi#updateMaintenance")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **maintenanceRunID** | **kotlin.String**|  | |
| **updateMaintenanceRequest** | [**UpdateMaintenanceRequest**](UpdateMaintenanceRequest.md)|  | |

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

 - **Content-Type**: application/json
 - **Accept**: application/json

