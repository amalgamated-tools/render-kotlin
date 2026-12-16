# WorkspacesApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**listOwners**](WorkspacesApi.md#listOwners) | **GET** /owners | List workspaces |
| [**removeWorkspaceMember**](WorkspacesApi.md#removeWorkspaceMember) | **DELETE** /owners/{ownerId}/members/{userId} | Remove workspace member |
| [**retrieveOwner**](WorkspacesApi.md#retrieveOwner) | **GET** /owners/{ownerId} | Retrieve workspace |
| [**retrieveOwnerMembers**](WorkspacesApi.md#retrieveOwnerMembers) | **GET** /owners/{ownerId}/members | List workspace members |
| [**updateWorkspaceMember**](WorkspacesApi.md#updateWorkspaceMember) | **PATCH** /owners/{ownerId}/members/{userId} | Update workspace member role |


<a id="listOwners"></a>
# **listOwners**
> kotlin.collections.List&lt;OwnerWithCursor&gt; listOwners(name, email, cursor, limit)

List workspaces

List the workspaces that your API key has access to, optionally filtered by name or owner email address. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkspacesApi()
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Only return workspaces with one of the provided names. Only exact matches are returned.
val email : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Only return workspaces owned by one of the provided email addresses.
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<OwnerWithCursor> = apiInstance.listOwners(name, email, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkspacesApi#listOwners")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkspacesApi#listOwners")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Only return workspaces with one of the provided names. Only exact matches are returned. | [optional] |
| **email** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Only return workspaces owned by one of the provided email addresses. | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;OwnerWithCursor&gt;**](OwnerWithCursor.md)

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

<a id="removeWorkspaceMember"></a>
# **removeWorkspaceMember**
> removeWorkspaceMember(ownerId, userId)

Remove workspace member

Remove a user from the specified workspace. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkspacesApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return resources for
val userId : kotlin.String = usr-5k6m7n8p9q0r1s2t3u4v // kotlin.String | The ID of the user (Render object ID with a `usr-` prefix).
try {
    apiInstance.removeWorkspaceMember(ownerId, userId)
} catch (e: ClientException) {
    println("4xx response calling WorkspacesApi#removeWorkspaceMember")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkspacesApi#removeWorkspaceMember")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return resources for | |
| **userId** | **kotlin.String**| The ID of the user (Render object ID with a &#x60;usr-&#x60; prefix). | |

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

<a id="retrieveOwner"></a>
# **retrieveOwner**
> Owner retrieveOwner(ownerId)

Retrieve workspace

Retrieve the workspace with the provided ID.  Workspace IDs start with &#x60;tea-&#x60;. If you provide a user ID (starts with &#x60;own-&#x60;), this endpoint returns the user&#39;s default workspace. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkspacesApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the user or team
try {
    val result : Owner = apiInstance.retrieveOwner(ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkspacesApi#retrieveOwner")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkspacesApi#retrieveOwner")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the user or team | |

### Return type

[**Owner**](Owner.md)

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

<a id="retrieveOwnerMembers"></a>
# **retrieveOwnerMembers**
> kotlin.collections.List&lt;TeamMember&gt; retrieveOwnerMembers(ownerId)

List workspace members

Retrieves the list of users belonging to the workspace with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkspacesApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the team
try {
    val result : kotlin.collections.List<TeamMember> = apiInstance.retrieveOwnerMembers(ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkspacesApi#retrieveOwnerMembers")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkspacesApi#retrieveOwnerMembers")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the team | |

### Return type

[**kotlin.collections.List&lt;TeamMember&gt;**](TeamMember.md)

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

<a id="updateWorkspaceMember"></a>
# **updateWorkspaceMember**
> TeamMember updateWorkspaceMember(ownerId, userId, updateWorkspaceMemberRequest)

Update workspace member role

Update the role of an existing workspace member. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WorkspacesApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return resources for
val userId : kotlin.String = usr-5k6m7n8p9q0r1s2t3u4v // kotlin.String | The ID of the user (Render object ID with a `usr-` prefix).
val updateWorkspaceMemberRequest : UpdateWorkspaceMemberRequest = {"role":"ADMIN"} // UpdateWorkspaceMemberRequest | 
try {
    val result : TeamMember = apiInstance.updateWorkspaceMember(ownerId, userId, updateWorkspaceMemberRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WorkspacesApi#updateWorkspaceMember")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WorkspacesApi#updateWorkspaceMember")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return resources for | |
| **userId** | **kotlin.String**| The ID of the user (Render object ID with a &#x60;usr-&#x60; prefix). | |
| **updateWorkspaceMemberRequest** | [**UpdateWorkspaceMemberRequest**](UpdateWorkspaceMemberRequest.md)|  | |

### Return type

[**TeamMember**](TeamMember.md)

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

