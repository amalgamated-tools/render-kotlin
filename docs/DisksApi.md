# DisksApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addDisk**](DisksApi.md#addDisk) | **POST** /disks | Add disk |
| [**deleteDisk**](DisksApi.md#deleteDisk) | **DELETE** /disks/{diskId} | Delete disk |
| [**listDisks**](DisksApi.md#listDisks) | **GET** /disks | List disks |
| [**listSnapshots**](DisksApi.md#listSnapshots) | **GET** /disks/{diskId}/snapshots | List snapshots |
| [**restoreSnapshot**](DisksApi.md#restoreSnapshot) | **POST** /disks/{diskId}/snapshots/restore | Restore snapshot |
| [**retrieveDisk**](DisksApi.md#retrieveDisk) | **GET** /disks/{diskId} | Retrieve disk |
| [**updateDisk**](DisksApi.md#updateDisk) | **PATCH** /disks/{diskId} | Update disk |


<a id="addDisk"></a>
# **addDisk**
> AddDisk201Response addDisk(addDiskRequest)

Add disk

Attach a persistent disk to a web service, private service, or background worker.  The service must be redeployed for the disk to be attached. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DisksApi()
val addDiskRequest : AddDiskRequest =  // AddDiskRequest | 
try {
    val result : AddDisk201Response = apiInstance.addDisk(addDiskRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DisksApi#addDisk")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DisksApi#addDisk")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **addDiskRequest** | [**AddDiskRequest**](AddDiskRequest.md)|  | |

### Return type

[**AddDisk201Response**](AddDisk201Response.md)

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

<a id="deleteDisk"></a>
# **deleteDisk**
> deleteDisk(diskId)

Delete disk

Delete a persistent disk attached to a service.  **All data on the disk will be lost.** The disk&#39;s associated service will immediately lose access to it. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DisksApi()
val diskId : kotlin.String = dsk-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the disk
try {
    apiInstance.deleteDisk(diskId)
} catch (e: ClientException) {
    println("4xx response calling DisksApi#deleteDisk")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DisksApi#deleteDisk")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **diskId** | **kotlin.String**| The ID of the disk | |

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

<a id="listDisks"></a>
# **listDisks**
> kotlin.collections.List&lt;DiskWithCursor&gt; listDisks(ownerId, diskId, name, createdBefore, createdAfter, updatedBefore, updatedAfter, serviceId, cursor, limit)

List disks

List persistent disks matching the provided filters. If no filters are provided, returns all disks you have permissions to view. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DisksApi()
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val diskId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by disk IDs
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by name
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created after a certain time (specified as an ISO 8601 timestamp)
val updatedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated before a certain time (specified as an ISO 8601 timestamp)
val updatedAfter : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated after a certain time (specified as an ISO 8601 timestamp)
val serviceId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for resources by service ID
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<DiskWithCursor> = apiInstance.listDisks(ownerId, diskId, name, createdBefore, createdAfter, updatedBefore, updatedAfter, serviceId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DisksApi#listDisks")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DisksApi#listDisks")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **diskId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by disk IDs | [optional] |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by name | [optional] |
| **createdBefore** | **java.time.OffsetDateTime**| Filter for resources created before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **createdAfter** | **java.time.OffsetDateTime**| Filter for resources created after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedBefore** | **java.time.OffsetDateTime**| Filter for resources updated before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedAfter** | **java.time.OffsetDateTime**| Filter for resources updated after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **serviceId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for resources by service ID | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;DiskWithCursor&gt;**](DiskWithCursor.md)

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

<a id="listSnapshots"></a>
# **listSnapshots**
> kotlin.collections.List&lt;DiskSnapshot&gt; listSnapshots(diskId)

List snapshots

List snapshots for the persistent disk with the provided ID. Each snapshot is a point-in-time copy of the disk&#39;s data. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DisksApi()
val diskId : kotlin.String = diskId_example // kotlin.String | The ID of the disk
try {
    val result : kotlin.collections.List<DiskSnapshot> = apiInstance.listSnapshots(diskId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DisksApi#listSnapshots")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DisksApi#listSnapshots")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **diskId** | **kotlin.String**| The ID of the disk | |

### Return type

[**kotlin.collections.List&lt;DiskSnapshot&gt;**](DiskSnapshot.md)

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

<a id="restoreSnapshot"></a>
# **restoreSnapshot**
> AddDisk201Response restoreSnapshot(diskId, snapshotRestorePOST)

Restore snapshot

Restore a persistent disk to an available snapshot.  **This operation is irreversible.** It will overwrite the current disk data. It might also trigger a service deploy.  Snapshot keys returned from the [List snapshots](https://api-docs.render.com/reference/list-snapshots) endpoint expire after 24 hours. If a snapshot key has expired, query the endpoint again for a new key. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DisksApi()
val diskId : kotlin.String = diskId_example // kotlin.String | The ID of the disk
val snapshotRestorePOST : SnapshotRestorePOST =  // SnapshotRestorePOST | 
try {
    val result : AddDisk201Response = apiInstance.restoreSnapshot(diskId, snapshotRestorePOST)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DisksApi#restoreSnapshot")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DisksApi#restoreSnapshot")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **diskId** | **kotlin.String**| The ID of the disk | |
| **snapshotRestorePOST** | [**SnapshotRestorePOST**](SnapshotRestorePOST.md)|  | |

### Return type

[**AddDisk201Response**](AddDisk201Response.md)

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

<a id="retrieveDisk"></a>
# **retrieveDisk**
> AddDisk201Response retrieveDisk(diskId)

Retrieve disk

Retrieve the persistent disk with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DisksApi()
val diskId : kotlin.String = dsk-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the disk
try {
    val result : AddDisk201Response = apiInstance.retrieveDisk(diskId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DisksApi#retrieveDisk")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DisksApi#retrieveDisk")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **diskId** | **kotlin.String**| The ID of the disk | |

### Return type

[**AddDisk201Response**](AddDisk201Response.md)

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

<a id="updateDisk"></a>
# **updateDisk**
> AddDisk201Response updateDisk(diskId, updateDiskRequest)

Update disk

Update the persistent disk with the provided ID.  The disk&#39;s associated service must be deployed and active for updates to take effect.  When resizing a disk, the new size must be greater than the current size. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = DisksApi()
val diskId : kotlin.String = dsk-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the disk
val updateDiskRequest : UpdateDiskRequest =  // UpdateDiskRequest | 
try {
    val result : AddDisk201Response = apiInstance.updateDisk(diskId, updateDiskRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DisksApi#updateDisk")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DisksApi#updateDisk")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **diskId** | **kotlin.String**| The ID of the disk | |
| **updateDiskRequest** | [**UpdateDiskRequest**](UpdateDiskRequest.md)|  | |

### Return type

[**AddDisk201Response**](AddDisk201Response.md)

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

