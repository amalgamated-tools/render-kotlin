# BuildSourcesApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addOrUpdateBuildSourceSecretFile**](BuildSourcesApi.md#addOrUpdateBuildSourceSecretFile) | **PUT** /build-sources/{buildSourceId}/secret-files/{envVarKey} | Add or update secret file |
| [**createBuildSource**](BuildSourcesApi.md#createBuildSource) | **POST** /build-sources | Create a build source |
| [**deleteBuildSource**](BuildSourcesApi.md#deleteBuildSource) | **DELETE** /build-sources/{buildSourceId} | Delete a build source |
| [**deleteBuildSourceEnvVar**](BuildSourcesApi.md#deleteBuildSourceEnvVar) | **DELETE** /build-sources/{buildSourceId}/env-vars/{envVarKey} | Delete environment variable |
| [**deleteBuildSourceSecretFile**](BuildSourcesApi.md#deleteBuildSourceSecretFile) | **DELETE** /build-sources/{buildSourceId}/secret-files/{envVarKey} | Delete secret file |
| [**getBuildSource**](BuildSourcesApi.md#getBuildSource) | **GET** /build-sources/{buildSourceId} | Retrieve a build source |
| [**getEnvVarsForBuildSource**](BuildSourcesApi.md#getEnvVarsForBuildSource) | **GET** /build-sources/{buildSourceId}/env-vars | List environment variables |
| [**linkEnvGroupToBuildSource**](BuildSourcesApi.md#linkEnvGroupToBuildSource) | **POST** /build-sources/{buildSourceId}/env-groups/{envGroupId} | Link environment group |
| [**linkServicesToBuildSource**](BuildSourcesApi.md#linkServicesToBuildSource) | **POST** /build-sources/{buildSourceId}/services | Link services |
| [**listBuildSources**](BuildSourcesApi.md#listBuildSources) | **GET** /build-sources | List build sources |
| [**listBuildsInBuildSource**](BuildSourcesApi.md#listBuildsInBuildSource) | **GET** /build-sources/{buildSourceId}/builds | List builds in a build source |
| [**listSecretFilesForBuildSource**](BuildSourcesApi.md#listSecretFilesForBuildSource) | **GET** /build-sources/{buildSourceId}/secret-files | List secret files |
| [**retrieveBuildSourceBuild**](BuildSourcesApi.md#retrieveBuildSourceBuild) | **GET** /build-sources/{buildSourceId}/builds/{buildId} | Retrieve a build |
| [**retrieveBuildSourceEnvVar**](BuildSourcesApi.md#retrieveBuildSourceEnvVar) | **GET** /build-sources/{buildSourceId}/env-vars/{envVarKey} | Retrieve environment variable |
| [**retrieveBuildSourceSecretFile**](BuildSourcesApi.md#retrieveBuildSourceSecretFile) | **GET** /build-sources/{buildSourceId}/secret-files/{envVarKey} | Retrieve secret file |
| [**triggerBuildSourceBuild**](BuildSourcesApi.md#triggerBuildSourceBuild) | **POST** /build-sources/{buildSourceId}/builds | Trigger a build |
| [**unlinkEnvGroupFromBuildSource**](BuildSourcesApi.md#unlinkEnvGroupFromBuildSource) | **DELETE** /build-sources/{buildSourceId}/env-groups/{envGroupId} | Unlink environment group |
| [**updateBuildSource**](BuildSourcesApi.md#updateBuildSource) | **PATCH** /build-sources/{buildSourceId} | Update a build source |
| [**updateBuildSourceEnvVar**](BuildSourcesApi.md#updateBuildSourceEnvVar) | **PUT** /build-sources/{buildSourceId}/env-vars/{envVarKey} | Add or update environment variable |
| [**updateEnvVarsForBuildSource**](BuildSourcesApi.md#updateEnvVarsForBuildSource) | **PUT** /build-sources/{buildSourceId}/env-vars | Update environment variables |
| [**updateSecretFilesForBuildSource**](BuildSourcesApi.md#updateSecretFilesForBuildSource) | **PUT** /build-sources/{buildSourceId}/secret-files | Update secret files |


<a id="addOrUpdateBuildSourceSecretFile"></a>
# **addOrUpdateBuildSourceSecretFile**
> SecretFile addOrUpdateBuildSourceSecretFile(buildSourceId, envVarKey, addOrUpdateSecretFileRequest)

Add or update secret file

Add or update a particular secret file for a particular build source.  This only applies to secret files set directly on the build source, not to secret files in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The file name of the secret file
val addOrUpdateSecretFileRequest : AddOrUpdateSecretFileRequest =  // AddOrUpdateSecretFileRequest | 
try {
    val result : SecretFile = apiInstance.addOrUpdateBuildSourceSecretFile(buildSourceId, envVarKey, addOrUpdateSecretFileRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#addOrUpdateBuildSourceSecretFile")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#addOrUpdateBuildSourceSecretFile")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **envVarKey** | **kotlin.String**| The file name of the secret file | |
| **addOrUpdateSecretFileRequest** | [**AddOrUpdateSecretFileRequest**](AddOrUpdateSecretFileRequest.md)|  | |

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

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="createBuildSource"></a>
# **createBuildSource**
> ListBuildSources200ResponseInnerBuildSource createBuildSource(createBuildSourceRequest)

Create a build source

Create a build source that can be linked to one or more services in the same workspace.  Exactly one of &#x60;git&#x60; or &#x60;image&#x60; must be set: - &#x60;git&#x60;: the build source is git-backed. The code is built in    the requested &#x60;region&#x60; (defaults to &#x60;oregon&#x60;). - &#x60;image&#x60;: the build source is image-backed. It points at an   existing image in an external registry; no build is performed.  &#x60;envVars&#x60;, &#x60;secretFiles&#x60;, and &#x60;envGroupIds&#x60; set the build-time environment and are only valid for &#x60;git&#x60; sources; the request fails if any are provided with &#x60;image&#x60;. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val createBuildSourceRequest : CreateBuildSourceRequest =  // CreateBuildSourceRequest | 
try {
    val result : ListBuildSources200ResponseInnerBuildSource = apiInstance.createBuildSource(createBuildSourceRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#createBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#createBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createBuildSourceRequest** | [**CreateBuildSourceRequest**](CreateBuildSourceRequest.md)|  | |

### Return type

[**ListBuildSources200ResponseInnerBuildSource**](ListBuildSources200ResponseInnerBuildSource.md)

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

<a id="deleteBuildSource"></a>
# **deleteBuildSource**
> deleteBuildSource(buildSourceId)

Delete a build source

Delete the build source with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
try {
    apiInstance.deleteBuildSource(buildSourceId)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#deleteBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#deleteBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |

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

<a id="deleteBuildSourceEnvVar"></a>
# **deleteBuildSourceEnvVar**
> deleteBuildSourceEnvVar(buildSourceId, envVarKey)

Delete environment variable

Delete a particular environment variable from a particular build source.  This only applies to environment variables set directly on the build source, not to environment variables in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the environment variable
try {
    apiInstance.deleteBuildSourceEnvVar(buildSourceId, envVarKey)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#deleteBuildSourceEnvVar")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#deleteBuildSourceEnvVar")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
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

<a id="deleteBuildSourceSecretFile"></a>
# **deleteBuildSourceSecretFile**
> deleteBuildSourceSecretFile(buildSourceId, envVarKey)

Delete secret file

Delete a particular secret file from a particular build source.  This only applies to secret files set directly on the build source, not to secret files in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The file name of the secret file
try {
    apiInstance.deleteBuildSourceSecretFile(buildSourceId, envVarKey)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#deleteBuildSourceSecretFile")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#deleteBuildSourceSecretFile")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **envVarKey** | **kotlin.String**| The file name of the secret file | |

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

<a id="getBuildSource"></a>
# **getBuildSource**
> ListBuildSources200ResponseInnerBuildSource getBuildSource(buildSourceId)

Retrieve a build source

Retrieve a shared build source by ID 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
try {
    val result : ListBuildSources200ResponseInnerBuildSource = apiInstance.getBuildSource(buildSourceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#getBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#getBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |

### Return type

[**ListBuildSources200ResponseInnerBuildSource**](ListBuildSources200ResponseInnerBuildSource.md)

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

<a id="getEnvVarsForBuildSource"></a>
# **getEnvVarsForBuildSource**
> kotlin.collections.List&lt;EnvVarWithCursor&gt; getEnvVarsForBuildSource(buildSourceId, cursor, limit)

List environment variables

List all environment variables for the build source with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<EnvVarWithCursor> = apiInstance.getEnvVarsForBuildSource(buildSourceId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#getEnvVarsForBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#getEnvVarsForBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;EnvVarWithCursor&gt;**](EnvVarWithCursor.md)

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

<a id="linkEnvGroupToBuildSource"></a>
# **linkEnvGroupToBuildSource**
> EnvGroup linkEnvGroupToBuildSource(buildSourceId, envGroupId)

Link environment group

Link a particular environment group to a particular build source.  The build source will have access to the environment variables and secret files in the group at build time. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | Filter for resources that belong to an environment group
try {
    val result : EnvGroup = apiInstance.linkEnvGroupToBuildSource(buildSourceId, envGroupId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#linkEnvGroupToBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#linkEnvGroupToBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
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

<a id="linkServicesToBuildSource"></a>
# **linkServicesToBuildSource**
> LinkServicesToBuildSource200Response linkServicesToBuildSource(buildSourceId, linkServicesToBuildSourceRequest)

Link services

Link services to a build source. Each service links on its own: a service that fails to link doesn&#39;t stop the others, and its entry in &#x60;services&#x60; says why. Nothing links when the build source would pass 150 linked services, or when &#x60;deploy&#x60; is invalid.  By default, each newly linked service with autodeploy enabled deploys. Use &#x60;deploy.serviceScope&#x60; to deploy none of them (&#x60;none&#x60;), or to choose which of them deploy (&#x60;custom&#x60;), regardless of their autodeploy setting. With &#x60;custom&#x60;, &#x60;deploy.serviceIds&#x60; must also be in &#x60;serviceIds&#x60;.  The services that deploy share one build. If the build source has an up-to-date build, they deploy it instead of starting a new one. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val linkServicesToBuildSourceRequest : LinkServicesToBuildSourceRequest =  // LinkServicesToBuildSourceRequest | 
try {
    val result : LinkServicesToBuildSource200Response = apiInstance.linkServicesToBuildSource(buildSourceId, linkServicesToBuildSourceRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#linkServicesToBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#linkServicesToBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **linkServicesToBuildSourceRequest** | [**LinkServicesToBuildSourceRequest**](LinkServicesToBuildSourceRequest.md)|  | |

### Return type

[**LinkServicesToBuildSource200Response**](LinkServicesToBuildSource200Response.md)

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

<a id="listBuildSources"></a>
# **listBuildSources**
> kotlin.collections.List&lt;ListBuildSources200ResponseInner&gt; listBuildSources(name, ownerId, projectId, includePreviews, createdBefore, createdAfter, updatedBefore, updatedAfter, cursor, limit)

List build sources

List build sources matching the provided filters. If &#x60;ownerId&#x60; is omitted, returns build sources across every workspace you can view. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by name
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val projectId : kotlin.String = projectId_example // kotlin.String | 
val includePreviews : kotlin.Boolean = true // kotlin.Boolean | Include previews in the response
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created after a certain time (specified as an ISO 8601 timestamp)
val updatedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated before a certain time (specified as an ISO 8601 timestamp)
val updatedAfter : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated after a certain time (specified as an ISO 8601 timestamp)
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<ListBuildSources200ResponseInner> = apiInstance.listBuildSources(name, ownerId, projectId, includePreviews, createdBefore, createdAfter, updatedBefore, updatedAfter, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#listBuildSources")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#listBuildSources")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by name | [optional] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **projectId** | **kotlin.String**|  | [optional] |
| **includePreviews** | **kotlin.Boolean**| Include previews in the response | [optional] |
| **createdBefore** | **java.time.OffsetDateTime**| Filter for resources created before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **createdAfter** | **java.time.OffsetDateTime**| Filter for resources created after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedBefore** | **java.time.OffsetDateTime**| Filter for resources updated before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedAfter** | **java.time.OffsetDateTime**| Filter for resources updated after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;ListBuildSources200ResponseInner&gt;**](ListBuildSources200ResponseInner.md)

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

<a id="listBuildsInBuildSource"></a>
# **listBuildsInBuildSource**
> kotlin.collections.List&lt;ListBuildsInBuildSource200ResponseInner&gt; listBuildsInBuildSource(buildSourceId, cursor, limit)

List builds in a build source

List builds in a build source, newest first. Pass the last item&#39;s &#x60;cursor&#x60; as the &#x60;cursor&#x60; parameter to fetch the next page. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<ListBuildsInBuildSource200ResponseInner> = apiInstance.listBuildsInBuildSource(buildSourceId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#listBuildsInBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#listBuildsInBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;ListBuildsInBuildSource200ResponseInner&gt;**](ListBuildsInBuildSource200ResponseInner.md)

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

<a id="listSecretFilesForBuildSource"></a>
# **listSecretFilesForBuildSource**
> kotlin.collections.List&lt;SecretFileWithCursor&gt; listSecretFilesForBuildSource(buildSourceId, cursor, limit)

List secret files

List all secret files for the build source with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<SecretFileWithCursor> = apiInstance.listSecretFilesForBuildSource(buildSourceId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#listSecretFilesForBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#listSecretFilesForBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;SecretFileWithCursor&gt;**](SecretFileWithCursor.md)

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

<a id="retrieveBuildSourceBuild"></a>
# **retrieveBuildSourceBuild**
> ListBuildsInBuildSource200ResponseInnerBuild retrieveBuildSourceBuild(buildSourceId, buildId)

Retrieve a build

Retrieve a build of a build source, including its status. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val buildId : kotlin.String = buildId_example // kotlin.String | 
try {
    val result : ListBuildsInBuildSource200ResponseInnerBuild = apiInstance.retrieveBuildSourceBuild(buildSourceId, buildId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#retrieveBuildSourceBuild")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#retrieveBuildSourceBuild")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **buildId** | **kotlin.String**|  | |

### Return type

[**ListBuildsInBuildSource200ResponseInnerBuild**](ListBuildsInBuildSource200ResponseInnerBuild.md)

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

<a id="retrieveBuildSourceEnvVar"></a>
# **retrieveBuildSourceEnvVar**
> EnvVar retrieveBuildSourceEnvVar(buildSourceId, envVarKey)

Retrieve environment variable

Retrieve a particular environment variable for a particular build source.  This only applies to environment variables set directly on the build source, not to environment variables in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the environment variable
try {
    val result : EnvVar = apiInstance.retrieveBuildSourceEnvVar(buildSourceId, envVarKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#retrieveBuildSourceEnvVar")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#retrieveBuildSourceEnvVar")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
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

<a id="retrieveBuildSourceSecretFile"></a>
# **retrieveBuildSourceSecretFile**
> SecretFile retrieveBuildSourceSecretFile(buildSourceId, envVarKey)

Retrieve secret file

Retrieve a particular secret file for a particular build source.  This only applies to secret files set directly on the build source, not to secret files in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The file name of the secret file
try {
    val result : SecretFile = apiInstance.retrieveBuildSourceSecretFile(buildSourceId, envVarKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#retrieveBuildSourceSecretFile")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#retrieveBuildSourceSecretFile")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **envVarKey** | **kotlin.String**| The file name of the secret file | |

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

<a id="triggerBuildSourceBuild"></a>
# **triggerBuildSourceBuild**
> TriggerBuildSourceBuild201Response triggerBuildSourceBuild(buildSourceId, triggerBuildSourceBuildRequest)

Trigger a build

Start a new build of the build source, even if an up-to-date build already exists. Builds at the current HEAD of the build source&#39;s branch unless &#x60;commitId&#x60; is specified.  By default, all services linked to the build source with autodeploy enabled will be deployed. Use &#x60;deploy.serviceScope&#x60; to override this and choose specific linked services.  Updating a build source or its build-time environment (env vars, secret files, env groups) with the REST API does not build it. Call this endpoint after those changes to build them.  Only &#x60;git&#x60; build sources can be built. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val triggerBuildSourceBuildRequest : TriggerBuildSourceBuildRequest =  // TriggerBuildSourceBuildRequest | 
try {
    val result : TriggerBuildSourceBuild201Response = apiInstance.triggerBuildSourceBuild(buildSourceId, triggerBuildSourceBuildRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#triggerBuildSourceBuild")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#triggerBuildSourceBuild")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **triggerBuildSourceBuildRequest** | [**TriggerBuildSourceBuildRequest**](TriggerBuildSourceBuildRequest.md)|  | [optional] |

### Return type

[**TriggerBuildSourceBuild201Response**](TriggerBuildSourceBuild201Response.md)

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

<a id="unlinkEnvGroupFromBuildSource"></a>
# **unlinkEnvGroupFromBuildSource**
> unlinkEnvGroupFromBuildSource(buildSourceId, envGroupId)

Unlink environment group

Unlink a particular environment group from a particular build source.  The build source will lose access to the environment variables and secret files in the group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val envGroupId : kotlin.String = envGroupId_example // kotlin.String | Filter for resources that belong to an environment group
try {
    apiInstance.unlinkEnvGroupFromBuildSource(buildSourceId, envGroupId)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#unlinkEnvGroupFromBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#unlinkEnvGroupFromBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **envGroupId** | **kotlin.String**| Filter for resources that belong to an environment group | |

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

<a id="updateBuildSource"></a>
# **updateBuildSource**
> ListBuildSources200ResponseInnerBuildSource updateBuildSource(buildSourceId, updateBuildSourceRequest)

Update a build source

Update a shared build source. Each top-level field is a true patch, unset fields are left unchanged.  Supplying &#x60;git&#x60; or &#x60;image&#x60; can change the build source&#39;s underlying identity: - &#x60;image&#x60; on a git-backed build source switches it to image-backed - &#x60;git&#x60; on an image-backed build source switches it to git-backed - &#x60;git&#x60; on a build source that&#39;s already git-backed is a pure   patch onto the existing config 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val updateBuildSourceRequest : UpdateBuildSourceRequest =  // UpdateBuildSourceRequest | 
try {
    val result : ListBuildSources200ResponseInnerBuildSource = apiInstance.updateBuildSource(buildSourceId, updateBuildSourceRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#updateBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#updateBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **updateBuildSourceRequest** | [**UpdateBuildSourceRequest**](UpdateBuildSourceRequest.md)|  | |

### Return type

[**ListBuildSources200ResponseInnerBuildSource**](ListBuildSources200ResponseInnerBuildSource.md)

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

<a id="updateBuildSourceEnvVar"></a>
# **updateBuildSourceEnvVar**
> EnvVar updateBuildSourceEnvVar(buildSourceId, envVarKey, addUpdateEnvVarInput)

Add or update environment variable

Add or update a particular environment variable for a particular build source.  This only applies to environment variables set directly on the build source, not to environment variables in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the environment variable
val addUpdateEnvVarInput : AddUpdateEnvVarInput =  // AddUpdateEnvVarInput | 
try {
    val result : EnvVar = apiInstance.updateBuildSourceEnvVar(buildSourceId, envVarKey, addUpdateEnvVarInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#updateBuildSourceEnvVar")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#updateBuildSourceEnvVar")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **envVarKey** | **kotlin.String**| The name of the environment variable | |
| **addUpdateEnvVarInput** | [**AddUpdateEnvVarInput**](AddUpdateEnvVarInput.md)|  | |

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

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="updateEnvVarsForBuildSource"></a>
# **updateEnvVarsForBuildSource**
> kotlin.collections.List&lt;EnvVarWithCursor&gt; updateEnvVarsForBuildSource(buildSourceId, updateEnvVarsForServiceRequestInner)

Update environment variables

Replace all environment variables for a build source with the provided list of environment variables.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val updateEnvVarsForServiceRequestInner : kotlin.collections.List<UpdateEnvVarsForServiceRequestInner> =  // kotlin.collections.List<UpdateEnvVarsForServiceRequestInner> | 
try {
    val result : kotlin.collections.List<EnvVarWithCursor> = apiInstance.updateEnvVarsForBuildSource(buildSourceId, updateEnvVarsForServiceRequestInner)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#updateEnvVarsForBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#updateEnvVarsForBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **updateEnvVarsForServiceRequestInner** | [**kotlin.collections.List&lt;UpdateEnvVarsForServiceRequestInner&gt;**](UpdateEnvVarsForServiceRequestInner.md)|  | |

### Return type

[**kotlin.collections.List&lt;EnvVarWithCursor&gt;**](EnvVarWithCursor.md)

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

<a id="updateSecretFilesForBuildSource"></a>
# **updateSecretFilesForBuildSource**
> kotlin.collections.List&lt;SecretFileWithCursor&gt; updateSecretFilesForBuildSource(buildSourceId, updateSecretFilesForServiceRequestInner)

Update secret files

Replace all secret files for a build source with the provided list of secret files.  **Any of the build source&#39;s existing secret files not included in this request will be deleted.**  This only applies to secret files set directly on the build source, not to secret files in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BuildSourcesApi()
val buildSourceId : kotlin.String = buildSourceId_example // kotlin.String | 
val updateSecretFilesForServiceRequestInner : kotlin.collections.List<UpdateSecretFilesForServiceRequestInner> =  // kotlin.collections.List<UpdateSecretFilesForServiceRequestInner> | 
try {
    val result : kotlin.collections.List<SecretFileWithCursor> = apiInstance.updateSecretFilesForBuildSource(buildSourceId, updateSecretFilesForServiceRequestInner)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BuildSourcesApi#updateSecretFilesForBuildSource")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BuildSourcesApi#updateSecretFilesForBuildSource")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **buildSourceId** | **kotlin.String**|  | |
| **updateSecretFilesForServiceRequestInner** | [**kotlin.collections.List&lt;UpdateSecretFilesForServiceRequestInner&gt;**](UpdateSecretFilesForServiceRequestInner.md)|  | |

### Return type

[**kotlin.collections.List&lt;SecretFileWithCursor&gt;**](SecretFileWithCursor.md)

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

