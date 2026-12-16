# RegistryCredentialsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createRegistryCredential**](RegistryCredentialsApi.md#createRegistryCredential) | **POST** /registrycredentials | Create registry credential |
| [**deleteRegistryCredential**](RegistryCredentialsApi.md#deleteRegistryCredential) | **DELETE** /registrycredentials/{registryCredentialId} | Delete registry credential |
| [**listRegistryCredentials**](RegistryCredentialsApi.md#listRegistryCredentials) | **GET** /registrycredentials | List registry credentials |
| [**retrieveRegistryCredential**](RegistryCredentialsApi.md#retrieveRegistryCredential) | **GET** /registrycredentials/{registryCredentialId} | Retrieve registry credential |
| [**updateRegistryCredential**](RegistryCredentialsApi.md#updateRegistryCredential) | **PATCH** /registrycredentials/{registryCredentialId} | Update registry credential |


<a id="createRegistryCredential"></a>
# **createRegistryCredential**
> RegistryCredential createRegistryCredential(createRegistryCredentialRequest)

Create registry credential

Create a new registry credential.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RegistryCredentialsApi()
val createRegistryCredentialRequest : CreateRegistryCredentialRequest =  // CreateRegistryCredentialRequest | 
try {
    val result : RegistryCredential = apiInstance.createRegistryCredential(createRegistryCredentialRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RegistryCredentialsApi#createRegistryCredential")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RegistryCredentialsApi#createRegistryCredential")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createRegistryCredentialRequest** | [**CreateRegistryCredentialRequest**](CreateRegistryCredentialRequest.md)|  | |

### Return type

[**RegistryCredential**](RegistryCredential.md)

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

<a id="deleteRegistryCredential"></a>
# **deleteRegistryCredential**
> deleteRegistryCredential(registryCredentialId)

Delete registry credential

Delete the registry credential with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RegistryCredentialsApi()
val registryCredentialId : kotlin.String = registryCredentialId_example // kotlin.String | The ID of the registry credential
try {
    apiInstance.deleteRegistryCredential(registryCredentialId)
} catch (e: ClientException) {
    println("4xx response calling RegistryCredentialsApi#deleteRegistryCredential")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RegistryCredentialsApi#deleteRegistryCredential")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **registryCredentialId** | **kotlin.String**| The ID of the registry credential | |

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

<a id="listRegistryCredentials"></a>
# **listRegistryCredentials**
> kotlin.collections.List&lt;RegistryCredential&gt; listRegistryCredentials(name, username, type, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, cursor, limit)

List registry credentials

List registry credentials matching the provided filters. If no filters are provided, returns all registry credentials you have permissions to view. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RegistryCredentialsApi()
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for the name of a credential
val username : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for the username of a credential
val type : kotlin.collections.List<RegistryCredentialRegistry> =  // kotlin.collections.List<RegistryCredentialRegistry> | Filter for the registry type for the credential
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for services created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for services created after a certain time (specified as an ISO 8601 timestamp)
val updatedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for services updated before a certain time (specified as an ISO 8601 timestamp)
val updatedAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for services updated after a certain time (specified as an ISO 8601 timestamp)
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<RegistryCredential> = apiInstance.listRegistryCredentials(name, username, type, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RegistryCredentialsApi#listRegistryCredentials")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RegistryCredentialsApi#listRegistryCredentials")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for the name of a credential | [optional] |
| **username** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for the username of a credential | [optional] |
| **type** | [**kotlin.collections.List&lt;RegistryCredentialRegistry&gt;**](RegistryCredentialRegistry.md)| Filter for the registry type for the credential | [optional] |
| **createdBefore** | **java.time.OffsetDateTime**| Filter for services created before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **createdAfter** | **java.time.OffsetDateTime**| Filter for services created after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedBefore** | **java.time.OffsetDateTime**| Filter for services updated before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedAfter** | **java.time.OffsetDateTime**| Filter for services updated after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;RegistryCredential&gt;**](RegistryCredential.md)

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

<a id="retrieveRegistryCredential"></a>
# **retrieveRegistryCredential**
> RegistryCredential retrieveRegistryCredential(registryCredentialId)

Retrieve registry credential

Retrieve the registry credential with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RegistryCredentialsApi()
val registryCredentialId : kotlin.String = registryCredentialId_example // kotlin.String | The ID of the registry credential
try {
    val result : RegistryCredential = apiInstance.retrieveRegistryCredential(registryCredentialId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RegistryCredentialsApi#retrieveRegistryCredential")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RegistryCredentialsApi#retrieveRegistryCredential")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **registryCredentialId** | **kotlin.String**| The ID of the registry credential | |

### Return type

[**RegistryCredential**](RegistryCredential.md)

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

<a id="updateRegistryCredential"></a>
# **updateRegistryCredential**
> RegistryCredential updateRegistryCredential(registryCredentialId, updateRegistryCredentialRequest)

Update registry credential

Update the registry credential with the provided ID. Services that use this credential must be redeployed to use updated values.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = RegistryCredentialsApi()
val registryCredentialId : kotlin.String = registryCredentialId_example // kotlin.String | The ID of the registry credential
val updateRegistryCredentialRequest : UpdateRegistryCredentialRequest =  // UpdateRegistryCredentialRequest | 
try {
    val result : RegistryCredential = apiInstance.updateRegistryCredential(registryCredentialId, updateRegistryCredentialRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RegistryCredentialsApi#updateRegistryCredential")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RegistryCredentialsApi#updateRegistryCredential")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **registryCredentialId** | **kotlin.String**| The ID of the registry credential | |
| **updateRegistryCredentialRequest** | [**UpdateRegistryCredentialRequest**](UpdateRegistryCredentialRequest.md)|  | |

### Return type

[**RegistryCredential**](RegistryCredential.md)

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

