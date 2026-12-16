# ProjectsEnvironmentsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addResourcesToEnvironment**](ProjectsEnvironmentsApi.md#addResourcesToEnvironment) | **POST** /environments/{environmentId}/resources | Add resources to environment |
| [**createEnvironment**](ProjectsEnvironmentsApi.md#createEnvironment) | **POST** /environments | Create environment |
| [**createProject**](ProjectsEnvironmentsApi.md#createProject) | **POST** /projects | Create project |
| [**deleteEnvironment**](ProjectsEnvironmentsApi.md#deleteEnvironment) | **DELETE** /environments/{environmentId} | Delete environment |
| [**deleteProject**](ProjectsEnvironmentsApi.md#deleteProject) | **DELETE** /projects/{projectId} | Delete project |
| [**listEnvironments**](ProjectsEnvironmentsApi.md#listEnvironments) | **GET** /environments | List environments |
| [**listProjects**](ProjectsEnvironmentsApi.md#listProjects) | **GET** /projects | List projects |
| [**removeResourcesFromEnvironment**](ProjectsEnvironmentsApi.md#removeResourcesFromEnvironment) | **DELETE** /environments/{environmentId}/resources | Remove resources from environment |
| [**retrieveEnvironment**](ProjectsEnvironmentsApi.md#retrieveEnvironment) | **GET** /environments/{environmentId} | Retrieve environment |
| [**retrieveProject**](ProjectsEnvironmentsApi.md#retrieveProject) | **GET** /projects/{projectId} | Retrieve Project |
| [**updateEnvironment**](ProjectsEnvironmentsApi.md#updateEnvironment) | **PATCH** /environments/{environmentId} | Update environment |
| [**updateProject**](ProjectsEnvironmentsApi.md#updateProject) | **PATCH** /projects/{projectId} | Update project |


<a id="addResourcesToEnvironment"></a>
# **addResourcesToEnvironment**
> Environment addResourcesToEnvironment(environmentId, environmentResourcesPOSTInput)

Add resources to environment

Add resources to the environment with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val environmentId : kotlin.String = environmentId_example // kotlin.String | 
val environmentResourcesPOSTInput : EnvironmentResourcesPOSTInput =  // EnvironmentResourcesPOSTInput | 
try {
    val result : Environment = apiInstance.addResourcesToEnvironment(environmentId, environmentResourcesPOSTInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#addResourcesToEnvironment")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#addResourcesToEnvironment")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **environmentId** | **kotlin.String**|  | |
| **environmentResourcesPOSTInput** | [**EnvironmentResourcesPOSTInput**](EnvironmentResourcesPOSTInput.md)|  | |

### Return type

[**Environment**](Environment.md)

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

<a id="createEnvironment"></a>
# **createEnvironment**
> Environment createEnvironment(environmentPOSTInput)

Create environment

Create a new environment belonging to the project with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val environmentPOSTInput : EnvironmentPOSTInput =  // EnvironmentPOSTInput | 
try {
    val result : Environment = apiInstance.createEnvironment(environmentPOSTInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#createEnvironment")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#createEnvironment")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **environmentPOSTInput** | [**EnvironmentPOSTInput**](EnvironmentPOSTInput.md)|  | |

### Return type

[**Environment**](Environment.md)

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

<a id="createProject"></a>
# **createProject**
> Project createProject(projectPOSTInput)

Create project

Create a new project. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val projectPOSTInput : ProjectPOSTInput =  // ProjectPOSTInput | 
try {
    val result : Project = apiInstance.createProject(projectPOSTInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#createProject")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#createProject")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **projectPOSTInput** | [**ProjectPOSTInput**](ProjectPOSTInput.md)|  | |

### Return type

[**Project**](Project.md)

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

<a id="deleteEnvironment"></a>
# **deleteEnvironment**
> deleteEnvironment(environmentId)

Delete environment

Delete the environment with the provided ID.  Requires the environment to be empty (i.e., it must contain no services or other resources). Otherwise, deletion fails with a &#x60;409&#x60; response.  A project&#39;s last environment can&#39;t be deleted: deletion fails with a &#x60;409&#x60; response. Delete the project instead.  To delete a non-empty environment, do one of the following: - First move or delete all contained services and other resources. - Delete the environment in the [Render Dashboard](https://dashboard.render.com). 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val environmentId : kotlin.String = environmentId_example // kotlin.String | 
try {
    apiInstance.deleteEnvironment(environmentId)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#deleteEnvironment")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#deleteEnvironment")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **environmentId** | **kotlin.String**|  | |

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

<a id="deleteProject"></a>
# **deleteProject**
> deleteProject(projectId)

Delete project

Delete the project with the provided ID.  Requires _all_ of the project&#39;s environments to be empty (i.e., they must contain no services or other resources). Otherwise, deletion fails with a &#x60;409&#x60; response.  To delete a non-empty project, do one of the following: - First move or delete all contained services and other resources. - Delete the project in the [Render Dashboard](https://dashboard.render.com). 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val projectId : kotlin.String = projectId_example // kotlin.String | 
try {
    apiInstance.deleteProject(projectId)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#deleteProject")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#deleteProject")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **projectId** | **kotlin.String**|  | |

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

<a id="listEnvironments"></a>
# **listEnvironments**
> kotlin.collections.List&lt;EnvironmentWithCursor&gt; listEnvironments(projectId, name, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, environmentId, cursor, limit)

List environments

List a particular project&#39;s environments matching the provided filters. If no filters are provided, all environments are returned. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val projectId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for resources that belong to a project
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
    val result : kotlin.collections.List<EnvironmentWithCursor> = apiInstance.listEnvironments(projectId, name, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, environmentId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#listEnvironments")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#listEnvironments")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **projectId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for resources that belong to a project | |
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

[**kotlin.collections.List&lt;EnvironmentWithCursor&gt;**](EnvironmentWithCursor.md)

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

<a id="listProjects"></a>
# **listProjects**
> kotlin.collections.List&lt;ProjectWithCursor&gt; listProjects(name, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, cursor, limit)

List projects

List projects matching the provided filters. If no filters are provided, all projects are returned. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by name
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created after a certain time (specified as an ISO 8601 timestamp)
val updatedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated before a certain time (specified as an ISO 8601 timestamp)
val updatedAfter : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated after a certain time (specified as an ISO 8601 timestamp)
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<ProjectWithCursor> = apiInstance.listProjects(name, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#listProjects")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#listProjects")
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
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;ProjectWithCursor&gt;**](ProjectWithCursor.md)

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

<a id="removeResourcesFromEnvironment"></a>
# **removeResourcesFromEnvironment**
> removeResourcesFromEnvironment(environmentId, resourceIds)

Remove resources from environment

Remove resources from the environment with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val environmentId : kotlin.String = environmentId_example // kotlin.String | 
val resourceIds : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | 
try {
    apiInstance.removeResourcesFromEnvironment(environmentId, resourceIds)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#removeResourcesFromEnvironment")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#removeResourcesFromEnvironment")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **environmentId** | **kotlin.String**|  | |
| **resourceIds** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)|  | |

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

<a id="retrieveEnvironment"></a>
# **retrieveEnvironment**
> Environment retrieveEnvironment(environmentId)

Retrieve environment

Retrieve the environment with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val environmentId : kotlin.String = environmentId_example // kotlin.String | 
try {
    val result : Environment = apiInstance.retrieveEnvironment(environmentId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#retrieveEnvironment")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#retrieveEnvironment")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **environmentId** | **kotlin.String**|  | |

### Return type

[**Environment**](Environment.md)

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

<a id="retrieveProject"></a>
# **retrieveProject**
> Project retrieveProject(projectId)

Retrieve Project

Retrieve the project with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val projectId : kotlin.String = projectId_example // kotlin.String | 
try {
    val result : Project = apiInstance.retrieveProject(projectId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#retrieveProject")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#retrieveProject")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **projectId** | **kotlin.String**|  | |

### Return type

[**Project**](Project.md)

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

<a id="updateEnvironment"></a>
# **updateEnvironment**
> Environment updateEnvironment(environmentId, environmentPATCHInput)

Update environment

Update the details of the environment with the provided ID.  Enabling environment protection or network isolation requires Pro or higher (Professional or higher on legacy pricing). Requests that fail this plan check return &#x60;403&#x60;. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val environmentId : kotlin.String = environmentId_example // kotlin.String | 
val environmentPATCHInput : EnvironmentPATCHInput =  // EnvironmentPATCHInput | 
try {
    val result : Environment = apiInstance.updateEnvironment(environmentId, environmentPATCHInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#updateEnvironment")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#updateEnvironment")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **environmentId** | **kotlin.String**|  | |
| **environmentPATCHInput** | [**EnvironmentPATCHInput**](EnvironmentPATCHInput.md)|  | |

### Return type

[**Environment**](Environment.md)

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

<a id="updateProject"></a>
# **updateProject**
> Project updateProject(projectId, projectPATCHInput)

Update project

Update the details of a project.  To update the details of a particular _environment_ in the project, instead use the [Update environment](https://api-docs.render.com/reference/update-environment) endpoint. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ProjectsEnvironmentsApi()
val projectId : kotlin.String = projectId_example // kotlin.String | 
val projectPATCHInput : ProjectPATCHInput =  // ProjectPATCHInput | 
try {
    val result : Project = apiInstance.updateProject(projectId, projectPATCHInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProjectsEnvironmentsApi#updateProject")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProjectsEnvironmentsApi#updateProject")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **projectId** | **kotlin.String**|  | |
| **projectPATCHInput** | [**ProjectPATCHInput**](ProjectPATCHInput.md)|  | |

### Return type

[**Project**](Project.md)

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

