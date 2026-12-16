# AuditLogsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**listOrganizationAuditLogs**](AuditLogsApi.md#listOrganizationAuditLogs) | **GET** /organizations/{orgId}/audit-logs | List organization audit logs |
| [**listOwnerAuditLogs**](AuditLogsApi.md#listOwnerAuditLogs) | **GET** /owners/{ownerId}/audit-logs | List workspace audit logs |


<a id="listOrganizationAuditLogs"></a>
# **listOrganizationAuditLogs**
> kotlin.collections.List&lt;AuditLogWithCursor&gt; listOrganizationAuditLogs(orgId, startTime, endTime, direction, cursor, limit)

List organization audit logs

Retrieve audit logs for a specific organization with optional filtering and pagination. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = AuditLogsApi()
val orgId : kotlin.String = orgId_example // kotlin.String | The unique identifier of the organization
val startTime : java.time.OffsetDateTime = 2023-01-01T00:00Z // java.time.OffsetDateTime | Start time for filtering audit logs (ISO 8601 format)
val endTime : java.time.OffsetDateTime = 2023-12-31T23:59:59Z // java.time.OffsetDateTime | End time for filtering audit logs (ISO 8601 format)
val direction : kotlin.String = direction_example // kotlin.String | The direction to query logs for. Backward will return most recent logs first. Forward will start with the oldest logs in the time range. 
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of audit log items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<AuditLogWithCursor> = apiInstance.listOrganizationAuditLogs(orgId, startTime, endTime, direction, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AuditLogsApi#listOrganizationAuditLogs")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AuditLogsApi#listOrganizationAuditLogs")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **orgId** | **kotlin.String**| The unique identifier of the organization | |
| **startTime** | **java.time.OffsetDateTime**| Start time for filtering audit logs (ISO 8601 format) | [optional] |
| **endTime** | **java.time.OffsetDateTime**| End time for filtering audit logs (ISO 8601 format) | [optional] |
| **direction** | **kotlin.String**| The direction to query logs for. Backward will return most recent logs first. Forward will start with the oldest logs in the time range.  | [optional] [enum: forward, backward] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of audit log items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;AuditLogWithCursor&gt;**](AuditLogWithCursor.md)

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

<a id="listOwnerAuditLogs"></a>
# **listOwnerAuditLogs**
> kotlin.collections.List&lt;AuditLogWithCursor&gt; listOwnerAuditLogs(ownerId, startTime, endTime, direction, cursor, limit)

List workspace audit logs

Retrieve audit logs for a specific workspace with optional filtering and pagination. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = AuditLogsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return resources for
val startTime : java.time.OffsetDateTime = 2023-01-01T00:00Z // java.time.OffsetDateTime | Start time for filtering audit logs (ISO 8601 format)
val endTime : java.time.OffsetDateTime = 2023-12-31T23:59:59Z // java.time.OffsetDateTime | End time for filtering audit logs (ISO 8601 format)
val direction : kotlin.String = direction_example // kotlin.String | The direction to query logs for. Backward will return most recent logs first. Forward will start with the oldest logs in the time range. 
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of audit log items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<AuditLogWithCursor> = apiInstance.listOwnerAuditLogs(ownerId, startTime, endTime, direction, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AuditLogsApi#listOwnerAuditLogs")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AuditLogsApi#listOwnerAuditLogs")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return resources for | |
| **startTime** | **java.time.OffsetDateTime**| Start time for filtering audit logs (ISO 8601 format) | [optional] |
| **endTime** | **java.time.OffsetDateTime**| End time for filtering audit logs (ISO 8601 format) | [optional] |
| **direction** | **kotlin.String**| The direction to query logs for. Backward will return most recent logs first. Forward will start with the oldest logs in the time range.  | [optional] [enum: forward, backward] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of audit log items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;AuditLogWithCursor&gt;**](AuditLogWithCursor.md)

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

