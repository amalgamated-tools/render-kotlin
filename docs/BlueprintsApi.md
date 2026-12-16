# BlueprintsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**disconnectBlueprint**](BlueprintsApi.md#disconnectBlueprint) | **DELETE** /blueprints/{blueprintId} | Disconnect Blueprint |
| [**listBlueprintSyncs**](BlueprintsApi.md#listBlueprintSyncs) | **GET** /blueprints/{blueprintId}/syncs | List Blueprint syncs |
| [**listBlueprints**](BlueprintsApi.md#listBlueprints) | **GET** /blueprints | List Blueprints |
| [**retrieveBlueprint**](BlueprintsApi.md#retrieveBlueprint) | **GET** /blueprints/{blueprintId} | Retrieve Blueprint |
| [**updateBlueprint**](BlueprintsApi.md#updateBlueprint) | **PATCH** /blueprints/{blueprintId} | Update Blueprint |
| [**validateBlueprint**](BlueprintsApi.md#validateBlueprint) | **POST** /blueprints/validate | Validate Blueprint |


<a id="disconnectBlueprint"></a>
# **disconnectBlueprint**
> disconnectBlueprint(blueprintId)

Disconnect Blueprint

Disconnect the Blueprint with the provided ID.  Disconnecting a Blueprint stops automatic resource syncing via the associated &#x60;render.yaml&#x60; file. It does not _delete_ any services or other resources that were managed by the blueprint. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BlueprintsApi()
val blueprintId : kotlin.String = exs-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the Blueprint
try {
    apiInstance.disconnectBlueprint(blueprintId)
} catch (e: ClientException) {
    println("4xx response calling BlueprintsApi#disconnectBlueprint")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlueprintsApi#disconnectBlueprint")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **blueprintId** | **kotlin.String**| The ID of the Blueprint | |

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

<a id="listBlueprintSyncs"></a>
# **listBlueprintSyncs**
> kotlin.collections.List&lt;SyncWithCursor&gt; listBlueprintSyncs(blueprintId, cursor, limit)

List Blueprint syncs

List syncs for the Blueprint with the provided ID. Syncs that are planned but not yet approved (in the &#x60;created&#x60; state) are not included. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BlueprintsApi()
val blueprintId : kotlin.String = exs-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the Blueprint
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<SyncWithCursor> = apiInstance.listBlueprintSyncs(blueprintId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlueprintsApi#listBlueprintSyncs")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlueprintsApi#listBlueprintSyncs")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **blueprintId** | **kotlin.String**| The ID of the Blueprint | |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;SyncWithCursor&gt;**](SyncWithCursor.md)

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

<a id="listBlueprints"></a>
# **listBlueprints**
> kotlin.collections.List&lt;BlueprintWithCursor&gt; listBlueprints(ownerId, cursor, limit)

List Blueprints

List Blueprints for the specified workspaces. If no workspaces are provided, returns all Blueprints the API key has access to. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BlueprintsApi()
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<BlueprintWithCursor> = apiInstance.listBlueprints(ownerId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlueprintsApi#listBlueprints")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlueprintsApi#listBlueprints")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;BlueprintWithCursor&gt;**](BlueprintWithCursor.md)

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

<a id="retrieveBlueprint"></a>
# **retrieveBlueprint**
> RetrieveBlueprint200Response retrieveBlueprint(blueprintId)

Retrieve Blueprint

Retrieve the Blueprint with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BlueprintsApi()
val blueprintId : kotlin.String = exs-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the Blueprint
try {
    val result : RetrieveBlueprint200Response = apiInstance.retrieveBlueprint(blueprintId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlueprintsApi#retrieveBlueprint")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlueprintsApi#retrieveBlueprint")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **blueprintId** | **kotlin.String**| The ID of the Blueprint | |

### Return type

[**RetrieveBlueprint200Response**](RetrieveBlueprint200Response.md)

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

<a id="updateBlueprint"></a>
# **updateBlueprint**
> UpdateBlueprint200Response updateBlueprint(blueprintId, updateBlueprintRequest)

Update Blueprint

Update the Blueprint with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BlueprintsApi()
val blueprintId : kotlin.String = exs-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the Blueprint
val updateBlueprintRequest : UpdateBlueprintRequest =  // UpdateBlueprintRequest | 
try {
    val result : UpdateBlueprint200Response = apiInstance.updateBlueprint(blueprintId, updateBlueprintRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlueprintsApi#updateBlueprint")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlueprintsApi#updateBlueprint")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **blueprintId** | **kotlin.String**| The ID of the Blueprint | |
| **updateBlueprintRequest** | [**UpdateBlueprintRequest**](UpdateBlueprintRequest.md)|  | |

### Return type

[**UpdateBlueprint200Response**](UpdateBlueprint200Response.md)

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

<a id="validateBlueprint"></a>
# **validateBlueprint**
> ValidateBlueprint200Response validateBlueprint(ownerId, file)

Validate Blueprint

Validate a &#x60;render.yaml&#x60; Blueprint file without creating or modifying any resources. This endpoint checks the syntax and structure of the Blueprint, validates that all required fields are present, and returns a plan indicating the resources that would be created.  Requests to this endpoint use &#x60;Content-Type: multipart/form-data&#x60;. The request body (including the Blueprint file) cannot exceed 10MB in size. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = BlueprintsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to validate against. Obtain your workspace ID from its Settings page in the Render Dashboard.
val file : java.io.File = BINARY_DATA_HERE // java.io.File | The render.yaml file to validate, as a binary file.
try {
    val result : ValidateBlueprint200Response = apiInstance.validateBlueprint(ownerId, file)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlueprintsApi#validateBlueprint")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlueprintsApi#validateBlueprint")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to validate against. Obtain your workspace ID from its Settings page in the Render Dashboard. | |
| **file** | **java.io.File**| The render.yaml file to validate, as a binary file. | |

### Return type

[**ValidateBlueprint200Response**](ValidateBlueprint200Response.md)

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

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

