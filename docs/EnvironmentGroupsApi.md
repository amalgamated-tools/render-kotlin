# EnvironmentGroupsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createEnvGroup**](EnvironmentGroupsApi.md#createEnvGroup) | **POST** /env-groups | Create environment group |
| [**deleteEnvGroup**](EnvironmentGroupsApi.md#deleteEnvGroup) | **DELETE** /env-groups/{envGroupId} | Delete environment group |
| [**deleteEnvGroupEnvVar**](EnvironmentGroupsApi.md#deleteEnvGroupEnvVar) | **DELETE** /env-groups/{envGroupId}/env-vars/{envVarKey} | Remove environment variable |
| [**deleteEnvGroupSecretFile**](EnvironmentGroupsApi.md#deleteEnvGroupSecretFile) | **DELETE** /env-groups/{envGroupId}/secret-files/{envVarKey} | Remove secret file |
| [**linkServiceToEnvGroup**](EnvironmentGroupsApi.md#linkServiceToEnvGroup) | **POST** /env-groups/{envGroupId}/services/{serviceId} | Link service |
| [**listEnvGroups**](EnvironmentGroupsApi.md#listEnvGroups) | **GET** /env-groups | List environment groups |
| [**retrieveEnvGroup**](EnvironmentGroupsApi.md#retrieveEnvGroup) | **GET** /env-groups/{envGroupId} | Retrieve environment group |
| [**retrieveEnvGroupEnvVar**](EnvironmentGroupsApi.md#retrieveEnvGroupEnvVar) | **GET** /env-groups/{envGroupId}/env-vars/{envVarKey} | Retrieve environment variable |
| [**retrieveEnvGroupSecretFile**](EnvironmentGroupsApi.md#retrieveEnvGroupSecretFile) | **GET** /env-groups/{envGroupId}/secret-files/{envVarKey} | Retrieve secret file |
| [**unlinkServiceFromEnvGroup**](EnvironmentGroupsApi.md#unlinkServiceFromEnvGroup) | **DELETE** /env-groups/{envGroupId}/services/{serviceId} | Unlink service |
| [**updateEnvGroup**](EnvironmentGroupsApi.md#updateEnvGroup) | **PATCH** /env-groups/{envGroupId} | Update environment group |
| [**updateEnvGroupEnvVar**](EnvironmentGroupsApi.md#updateEnvGroupEnvVar) | **PUT** /env-groups/{envGroupId}/env-vars/{envVarKey} | Add or update environment variable |
| [**updateEnvGroupSecretFile**](EnvironmentGroupsApi.md#updateEnvGroupSecretFile) | **PUT** /env-groups/{envGroupId}/secret-files/{envVarKey} | Add or update secret file |


<a id="createEnvGroup"></a>
# **createEnvGroup**
> EnvGroup createEnvGroup(envGroupPOSTInput)

Create environment group

Create a new environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupPOSTInput : EnvGroupPOSTInput =  // EnvGroupPOSTInput | 
try {
    val result : EnvGroup = apiInstance.createEnvGroup(envGroupPOSTInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#createEnvGroup")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#createEnvGroup")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupPOSTInput** | [**EnvGroupPOSTInput**](EnvGroupPOSTInput.md)|  | |

### Return type

[**EnvGroup**](EnvGroup.md)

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

<a id="deleteEnvGroup"></a>
# **deleteEnvGroup**
> deleteEnvGroup(envGroupId)

Delete environment group

Delete the environment group with the provided ID, including all environment variables and secret files it contains.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | 
try {
    apiInstance.deleteEnvGroup(envGroupId)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#deleteEnvGroup")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#deleteEnvGroup")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**|  | |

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

<a id="deleteEnvGroupEnvVar"></a>
# **deleteEnvGroupEnvVar**
> deleteEnvGroupEnvVar(envGroupId, envVarKey)

Remove environment variable

Remove a particular environment variable from a particular environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | 
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the environment variable
try {
    apiInstance.deleteEnvGroupEnvVar(envGroupId, envVarKey)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#deleteEnvGroupEnvVar")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#deleteEnvGroupEnvVar")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**|  | |
| **envVarKey** | **kotlin.String**| The name of the environment variable | |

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

<a id="deleteEnvGroupSecretFile"></a>
# **deleteEnvGroupSecretFile**
> deleteEnvGroupSecretFile(envGroupId, envVarKey)

Remove secret file

Remove a particular secret file from a particular environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | Filter for resources that belong to an environment group
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the secret file
try {
    apiInstance.deleteEnvGroupSecretFile(envGroupId, envVarKey)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#deleteEnvGroupSecretFile")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#deleteEnvGroupSecretFile")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**| Filter for resources that belong to an environment group | |
| **envVarKey** | **kotlin.String**| The name of the secret file | |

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

<a id="linkServiceToEnvGroup"></a>
# **linkServiceToEnvGroup**
> EnvGroup linkServiceToEnvGroup(envGroupId, serviceId)

Link service

Link a particular service to a particular environment group.  The linked service will have access to the environment variables and secret files in the group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | Filter for resources that belong to an environment group
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    val result : EnvGroup = apiInstance.linkServiceToEnvGroup(envGroupId, serviceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#linkServiceToEnvGroup")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#linkServiceToEnvGroup")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**| Filter for resources that belong to an environment group | |
| **serviceId** | **kotlin.String**| The ID of the service | |

### Return type

[**EnvGroup**](EnvGroup.md)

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

<a id="listEnvGroups"></a>
# **listEnvGroups**
> kotlin.collections.List&lt;EnvGroupWithCursor&gt; listEnvGroups(name, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, environmentId, cursor, limit)

List environment groups

List environment groups matching the provided filters. If no filters are provided, all environment groups are returned. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by name
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created after a certain time (specified as an ISO 8601 timestamp)
val updatedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated before a certain time (specified as an ISO 8601 timestamp)
val updatedAfter : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated after a certain time (specified as an ISO 8601 timestamp)
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val environmentId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for resources that belong to an environment
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<EnvGroupWithCursor> = apiInstance.listEnvGroups(name, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, environmentId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#listEnvGroups")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#listEnvGroups")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by name | [optional] |
| **createdBefore** | **java.time.OffsetDateTime**| Filter for resources created before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **createdAfter** | **java.time.OffsetDateTime**| Filter for resources created after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedBefore** | **java.time.OffsetDateTime**| Filter for resources updated before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedAfter** | **java.time.OffsetDateTime**| Filter for resources updated after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **environmentId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for resources that belong to an environment | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;EnvGroupWithCursor&gt;**](EnvGroupWithCursor.md)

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

<a id="retrieveEnvGroup"></a>
# **retrieveEnvGroup**
> EnvGroup retrieveEnvGroup(envGroupId)

Retrieve environment group

Retrieve an environment group by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | Filter for resources that belong to an environment group
try {
    val result : EnvGroup = apiInstance.retrieveEnvGroup(envGroupId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#retrieveEnvGroup")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#retrieveEnvGroup")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**| Filter for resources that belong to an environment group | |

### Return type

[**EnvGroup**](EnvGroup.md)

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

<a id="retrieveEnvGroupEnvVar"></a>
# **retrieveEnvGroupEnvVar**
> EnvVar retrieveEnvGroupEnvVar(envGroupId, envVarKey)

Retrieve environment variable

Retrieve a particular environment variable in a particular environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | Filter for resources that belong to an environment group
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the environment variable
try {
    val result : EnvVar = apiInstance.retrieveEnvGroupEnvVar(envGroupId, envVarKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#retrieveEnvGroupEnvVar")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#retrieveEnvGroupEnvVar")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**| Filter for resources that belong to an environment group | |
| **envVarKey** | **kotlin.String**| The name of the environment variable | |

### Return type

[**EnvVar**](EnvVar.md)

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

<a id="retrieveEnvGroupSecretFile"></a>
# **retrieveEnvGroupSecretFile**
> SecretFile retrieveEnvGroupSecretFile(envGroupId, envVarKey)

Retrieve secret file

Retrieve a particular secret file in a particular environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | Filter for resources that belong to an environment group
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the secret file
try {
    val result : SecretFile = apiInstance.retrieveEnvGroupSecretFile(envGroupId, envVarKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#retrieveEnvGroupSecretFile")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#retrieveEnvGroupSecretFile")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**| Filter for resources that belong to an environment group | |
| **envVarKey** | **kotlin.String**| The name of the secret file | |

### Return type

[**SecretFile**](SecretFile.md)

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

<a id="unlinkServiceFromEnvGroup"></a>
# **unlinkServiceFromEnvGroup**
> EnvGroup unlinkServiceFromEnvGroup(envGroupId, serviceId)

Unlink service

Unlink a particular service from a particular environment group.  The service will lose access to the environment variables and secret files in the group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | 
val serviceId : kotlin.String = serviceId_example // kotlin.String | 
try {
    val result : EnvGroup = apiInstance.unlinkServiceFromEnvGroup(envGroupId, serviceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#unlinkServiceFromEnvGroup")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#unlinkServiceFromEnvGroup")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**|  | |
| **serviceId** | **kotlin.String**|  | |

### Return type

[**EnvGroup**](EnvGroup.md)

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

<a id="updateEnvGroup"></a>
# **updateEnvGroup**
> EnvGroup updateEnvGroup(envGroupId, envGroupPATCHInput)

Update environment group

Update the attributes of an environment group.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | 
val envGroupPATCHInput : EnvGroupPATCHInput =  // EnvGroupPATCHInput | 
try {
    val result : EnvGroup = apiInstance.updateEnvGroup(envGroupId, envGroupPATCHInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#updateEnvGroup")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#updateEnvGroup")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**|  | |
| **envGroupPATCHInput** | [**EnvGroupPATCHInput**](EnvGroupPATCHInput.md)|  | |

### Return type

[**EnvGroup**](EnvGroup.md)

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

<a id="updateEnvGroupEnvVar"></a>
# **updateEnvGroupEnvVar**
> EnvGroup updateEnvGroupEnvVar(envGroupId, envVarKey, addUpdateEnvVarInput)

Add or update environment variable

Add or update a particular environment variable in a particular environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | Filter for resources that belong to an environment group
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the environment variable
val addUpdateEnvVarInput : AddUpdateEnvVarInput =  // AddUpdateEnvVarInput | 
try {
    val result : EnvGroup = apiInstance.updateEnvGroupEnvVar(envGroupId, envVarKey, addUpdateEnvVarInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#updateEnvGroupEnvVar")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#updateEnvGroupEnvVar")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**| Filter for resources that belong to an environment group | |
| **envVarKey** | **kotlin.String**| The name of the environment variable | |
| **addUpdateEnvVarInput** | [**AddUpdateEnvVarInput**](AddUpdateEnvVarInput.md)|  | |

### Return type

[**EnvGroup**](EnvGroup.md)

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

<a id="updateEnvGroupSecretFile"></a>
# **updateEnvGroupSecretFile**
> EnvGroup updateEnvGroupSecretFile(envGroupId, envVarKey, updateEnvGroupSecretFileRequest)

Add or update secret file

Add or update a particular secret file in an particular environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = EnvironmentGroupsApi()
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | 
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | 
val updateEnvGroupSecretFileRequest : UpdateEnvGroupSecretFileRequest =  // UpdateEnvGroupSecretFileRequest | 
try {
    val result : EnvGroup = apiInstance.updateEnvGroupSecretFile(envGroupId, envVarKey, updateEnvGroupSecretFileRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EnvironmentGroupsApi#updateEnvGroupSecretFile")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EnvironmentGroupsApi#updateEnvGroupSecretFile")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **envGroupId** | **kotlin.String**|  | |
| **envVarKey** | **kotlin.String**|  | |
| **updateEnvGroupSecretFileRequest** | [**UpdateEnvGroupSecretFileRequest**](UpdateEnvGroupSecretFileRequest.md)|  | |

### Return type

[**EnvGroup**](EnvGroup.md)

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

