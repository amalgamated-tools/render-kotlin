# DedicatedIPsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createDedicatedIp**](DedicatedIPsApi.md#createDedicatedIp) | **POST** /dedicated-ips | Create dedicated IP set |
| [**deleteDedicatedIp**](DedicatedIPsApi.md#deleteDedicatedIp) | **DELETE** /dedicated-ips/{dedicatedIpId} | Delete dedicated IP set |
| [**listDedicatedIps**](DedicatedIPsApi.md#listDedicatedIps) | **GET** /dedicated-ips | List dedicated IPs |
| [**retrieveDedicatedIp**](DedicatedIPsApi.md#retrieveDedicatedIp) | **GET** /dedicated-ips/{dedicatedIpId} | Retrieve dedicated IP set |
| [**updateDedicatedIp**](DedicatedIPsApi.md#updateDedicatedIp) | **PATCH** /dedicated-ips/{dedicatedIpId} | Update dedicated IP set |


<a id="createDedicatedIp"></a>
# **createDedicatedIp**
> DedicatedIP createDedicatedIp(dedicatedIPPOST)

Create dedicated IP set

Create a dedicated IP set. Provisioning an IP set is asynchronous. The response returns immediately with &#x60;status: CREATING&#x60; and &#x60;ips: []&#x60;. When provisioning completes, status changes to &#x60;RUNNING&#x60; and &#x60;ips&#x60; contains your assigned addresses.  If &#x60;environmentIds&#x60; is omitted or empty, this IP set applies to all services in the workspace in the selected region. Otherwise, it applies only to services in the listed environments in that region. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DedicatedIPsApi()
val dedicatedIPPOST : DedicatedIPPOST =  // DedicatedIPPOST | 
try {
    val result : DedicatedIP = apiInstance.createDedicatedIp(dedicatedIPPOST)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DedicatedIPsApi#createDedicatedIp")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DedicatedIPsApi#createDedicatedIp")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dedicatedIPPOST** | [**DedicatedIPPOST**](DedicatedIPPOST.md)|  | |

### Return type

[**DedicatedIP**](DedicatedIP.md)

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

<a id="deleteDedicatedIp"></a>
# **deleteDedicatedIp**
> deleteDedicatedIp(dedicatedIpId)

Delete dedicated IP set

Delete the dedicated IP set with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DedicatedIPsApi()
val dedicatedIpId : kotlin.String = dedicatedIpId_example // kotlin.String | The ID of the dedicated IP set
try {
    apiInstance.deleteDedicatedIp(dedicatedIpId)
} catch (e: ClientException) {
    println("4xx response calling DedicatedIPsApi#deleteDedicatedIp")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DedicatedIPsApi#deleteDedicatedIp")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dedicatedIpId** | **kotlin.String**| The ID of the dedicated IP set | |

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

<a id="listDedicatedIps"></a>
# **listDedicatedIps**
> kotlin.collections.List&lt;DedicatedIP&gt; listDedicatedIps(ownerId, environmentId)

List dedicated IPs

List dedicated IP sets for a workspace. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DedicatedIPsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to list dedicated IP sets for.
val environmentId : kotlin.String = environmentId_example // kotlin.String | Filter dedicated IP sets limited to this environment. Excludes workspace-scoped dedicated IP sets.  The environment must belong to the workspace named by `ownerId`. 
try {
    val result : kotlin.collections.List<DedicatedIP> = apiInstance.listDedicatedIps(ownerId, environmentId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DedicatedIPsApi#listDedicatedIps")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DedicatedIPsApi#listDedicatedIps")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to list dedicated IP sets for. | |
| **environmentId** | **kotlin.String**| Filter dedicated IP sets limited to this environment. Excludes workspace-scoped dedicated IP sets.  The environment must belong to the workspace named by &#x60;ownerId&#x60;.  | [optional] |

### Return type

[**kotlin.collections.List&lt;DedicatedIP&gt;**](DedicatedIP.md)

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

<a id="retrieveDedicatedIp"></a>
# **retrieveDedicatedIp**
> DedicatedIP retrieveDedicatedIp(dedicatedIpId)

Retrieve dedicated IP set

Retrieve the dedicated IP set with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DedicatedIPsApi()
val dedicatedIpId : kotlin.String = dedicatedIpId_example // kotlin.String | The ID of the dedicated IP set
try {
    val result : DedicatedIP = apiInstance.retrieveDedicatedIp(dedicatedIpId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DedicatedIPsApi#retrieveDedicatedIp")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DedicatedIPsApi#retrieveDedicatedIp")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dedicatedIpId** | **kotlin.String**| The ID of the dedicated IP set | |

### Return type

[**DedicatedIP**](DedicatedIP.md)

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

<a id="updateDedicatedIp"></a>
# **updateDedicatedIp**
> DedicatedIP updateDedicatedIp(dedicatedIpId, dedicatedIPPATCH)

Update dedicated IP set

Update the dedicated IP set with the provided ID. All fields are optional. Omitted fields are left unchanged. To switch from environment-scoped to workspace-scoped, provide &#x60;environmentIds: []&#x60;. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DedicatedIPsApi()
val dedicatedIpId : kotlin.String = dedicatedIpId_example // kotlin.String | The ID of the dedicated IP set
val dedicatedIPPATCH : DedicatedIPPATCH =  // DedicatedIPPATCH | 
try {
    val result : DedicatedIP = apiInstance.updateDedicatedIp(dedicatedIpId, dedicatedIPPATCH)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DedicatedIPsApi#updateDedicatedIp")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DedicatedIPsApi#updateDedicatedIp")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dedicatedIpId** | **kotlin.String**| The ID of the dedicated IP set | |
| **dedicatedIPPATCH** | [**DedicatedIPPATCH**](DedicatedIPPATCH.md)|  | |

### Return type

[**DedicatedIP**](DedicatedIP.md)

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

