# LogsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**deleteOwnerLogStream**](LogsApi.md#deleteOwnerLogStream) | **DELETE** /logs/streams/owner/{ownerId} | Delete log stream |
| [**deleteResourceLogStream**](LogsApi.md#deleteResourceLogStream) | **DELETE** /logs/streams/resource/{resourceId} | Delete log stream override |
| [**getOwnerLogStream**](LogsApi.md#getOwnerLogStream) | **GET** /logs/streams/owner/{ownerId} | Retrieve log stream |
| [**getResourceLogStream**](LogsApi.md#getResourceLogStream) | **GET** /logs/streams/resource/{resourceId} | Retrieve log stream override |
| [**listLogs**](LogsApi.md#listLogs) | **GET** /logs | List logs |
| [**listLogsValues**](LogsApi.md#listLogsValues) | **GET** /logs/values | List log label values |
| [**listResourceLogStreams**](LogsApi.md#listResourceLogStreams) | **GET** /logs/streams/resource | List log stream overrides |
| [**subscribeLogs**](LogsApi.md#subscribeLogs) | **GET** /logs/subscribe | Subscribe to new logs |
| [**updateOwnerLogStream**](LogsApi.md#updateOwnerLogStream) | **PUT** /logs/streams/owner/{ownerId} | Update log stream |
| [**updateResourceLogStream**](LogsApi.md#updateResourceLogStream) | **PUT** /logs/streams/resource/{resourceId} | Update log stream override |


<a id="deleteOwnerLogStream"></a>
# **deleteOwnerLogStream**
> deleteOwnerLogStream(ownerId)

Delete log stream

Removes the log stream for the specified workspace.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = LogsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to delete the log stream for
try {
    apiInstance.deleteOwnerLogStream(ownerId)
} catch (e: ClientException) {
    println("4xx response calling LogsApi#deleteOwnerLogStream")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LogsApi#deleteOwnerLogStream")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to delete the log stream for | |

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

<a id="deleteResourceLogStream"></a>
# **deleteResourceLogStream**
> deleteResourceLogStream(resourceId)

Delete log stream override

Removes the log stream override for the specified resource. After deletion, the resource will use the workspace&#39;s default log stream setting.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = LogsApi()
val resourceId : kotlin.String = resourceId_example // kotlin.String | The ID of the resource (server, cron job, postgres, or redis) whose log streams should be returned
try {
    apiInstance.deleteResourceLogStream(resourceId)
} catch (e: ClientException) {
    println("4xx response calling LogsApi#deleteResourceLogStream")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LogsApi#deleteResourceLogStream")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **resourceId** | **kotlin.String**| The ID of the resource (server, cron job, postgres, or redis) whose log streams should be returned | |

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

<a id="getOwnerLogStream"></a>
# **getOwnerLogStream**
> GetOwnerLogStream200Response getOwnerLogStream(ownerId)

Retrieve log stream

Returns log stream information for the specified workspace.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = LogsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return log stream information for
try {
    val result : GetOwnerLogStream200Response = apiInstance.getOwnerLogStream(ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LogsApi#getOwnerLogStream")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LogsApi#getOwnerLogStream")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return log stream information for | |

### Return type

[**GetOwnerLogStream200Response**](GetOwnerLogStream200Response.md)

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

<a id="getResourceLogStream"></a>
# **getResourceLogStream**
> ListResourceLogStreams200ResponseInner getResourceLogStream(resourceId)

Retrieve log stream override

Returns log stream override information for the specified resource. A log stream override takes precedence over a workspace&#39;s default log stream.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = LogsApi()
val resourceId : kotlin.String = resourceId_example // kotlin.String | The ID of the resource (server, cron job, postgres, or redis) to return log stream override information for
try {
    val result : ListResourceLogStreams200ResponseInner = apiInstance.getResourceLogStream(resourceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LogsApi#getResourceLogStream")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LogsApi#getResourceLogStream")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **resourceId** | **kotlin.String**| The ID of the resource (server, cron job, postgres, or redis) to return log stream override information for | |

### Return type

[**ListResourceLogStreams200ResponseInner**](ListResourceLogStreams200ResponseInner.md)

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

<a id="listLogs"></a>
# **listLogs**
> ListLogs200Response listLogs(ownerId, startTime, endTime, direction, resource, project, environment, region, instance, host, statusCode, method, task, taskRun, sandbox, build, level, type, text, path, limit)

List logs

List logs matching the provided filters. Logs are paginated by start and end timestamps. There are more logs to fetch if &#x60;hasMore&#x60; is true in the response. Provide the &#x60;nextStartTime&#x60; and &#x60;nextEndTime&#x60; timestamps as the &#x60;startTime&#x60; and &#x60;endTime&#x60; query parameters to fetch the next page of logs.  You can query for logs across multiple resources, but all resources must be in the same region and belong to the same owner. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = LogsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return logs for
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val direction : kotlin.String = direction_example // kotlin.String | The direction to query logs for. Backward will return most recent logs first. Forward will start with the oldest logs in the time range. 
val resource : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their resource. A resource is the id of a server, cronjob, job, postgres, redis, workflow, or sandbox group. Required unless `project` is provided.
val project : kotlin.String = project_example // kotlin.String | The ID of a project to return logs for. The query covers the project's services, cron jobs, Postgres databases, and Key Value instances. Combine with `resource` to narrow the query to specific resources in the project.
val environment : kotlin.String = environment_example // kotlin.String | The ID of an environment in the project to return logs for. Requires `project`.
val region : kotlin.String = region_example // kotlin.String | The region to return logs for, such as `oregon`. Requires `project`. Required when the project's or environment's resources are in more than one region.
val instance : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by the instance they were emitted from. An instance is the id of a specific running server.
val host : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their host. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val statusCode : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their status code. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val method : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their requests method. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val task : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their task(s)
val taskRun : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their task run id(s)
val sandbox : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by sandbox ID.
val build : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by build ID, such as a service build or a sandbox image build.
val level : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their severity level. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val type : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their type. Types include `app` for application logs, `request` for request logs, and `build` for build logs. You can find the full set of types available for a query by using the `GET /logs/values` endpoint.
val text : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by the text of the logs. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val path : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their path. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : ListLogs200Response = apiInstance.listLogs(ownerId, startTime, endTime, direction, resource, project, environment, region, instance, host, statusCode, method, task, taskRun, sandbox, build, level, type, text, path, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LogsApi#listLogs")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LogsApi#listLogs")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return logs for | |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **direction** | **kotlin.String**| The direction to query logs for. Backward will return most recent logs first. Forward will start with the oldest logs in the time range.  | [optional] [enum: forward, backward] |
| **resource** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their resource. A resource is the id of a server, cronjob, job, postgres, redis, workflow, or sandbox group. Required unless &#x60;project&#x60; is provided. | [optional] |
| **project** | **kotlin.String**| The ID of a project to return logs for. The query covers the project&#39;s services, cron jobs, Postgres databases, and Key Value instances. Combine with &#x60;resource&#x60; to narrow the query to specific resources in the project. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment in the project to return logs for. Requires &#x60;project&#x60;. | [optional] |
| **region** | **kotlin.String**| The region to return logs for, such as &#x60;oregon&#x60;. Requires &#x60;project&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region. | [optional] |
| **instance** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by the instance they were emitted from. An instance is the id of a specific running server. | [optional] |
| **host** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their host. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **statusCode** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their status code. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **method** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their requests method. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **task** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their task(s) | [optional] |
| **taskRun** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their task run id(s) | [optional] |
| **sandbox** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by sandbox ID. | [optional] |
| **build** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by build ID, such as a service build or a sandbox image build. | [optional] |
| **level** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their severity level. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **type** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their type. Types include &#x60;app&#x60; for application logs, &#x60;request&#x60; for request logs, and &#x60;build&#x60; for build logs. You can find the full set of types available for a query by using the &#x60;GET /logs/values&#x60; endpoint. | [optional] |
| **text** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by the text of the logs. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **path** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their path. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**ListLogs200Response**](ListLogs200Response.md)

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

<a id="listLogsValues"></a>
# **listLogsValues**
> kotlin.collections.List&lt;kotlin.String&gt; listLogsValues(ownerId, label, startTime, endTime, direction, resource, project, environment, region, instance, host, statusCode, method, task, taskRun, sandbox, build, level, type, text, path, limit)

List log label values

List all values for a given log label in the logs matching the provided filters.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = LogsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return log label values for
val label : kotlin.String = label_example // kotlin.String | The label to query logs for
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val direction : kotlin.String = direction_example // kotlin.String | The direction to query logs for. Backward will return most recent logs first. Forward will start with the oldest logs in the time range. 
val resource : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their resource. A resource is the id of a server, cronjob, job, postgres, redis, workflow, or sandbox group. Required unless `project` is provided.
val project : kotlin.String = project_example // kotlin.String | The ID of a project to return logs for. The query covers the project's services, cron jobs, Postgres databases, and Key Value instances. Combine with `resource` to narrow the query to specific resources in the project.
val environment : kotlin.String = environment_example // kotlin.String | The ID of an environment in the project to return logs for. Requires `project`.
val region : kotlin.String = region_example // kotlin.String | The region to return logs for, such as `oregon`. Requires `project`. Required when the project's or environment's resources are in more than one region.
val instance : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by the instance they were emitted from. An instance is the id of a specific running server.
val host : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their host. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val statusCode : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their status code. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val method : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their requests method. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val task : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their task(s)
val taskRun : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their task run id(s)
val sandbox : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by sandbox ID.
val build : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by build ID, such as a service build or a sandbox image build.
val level : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their severity level. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val type : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their type. Types include `app` for application logs, `request` for request logs, and `build` for build logs. You can find the full set of types available for a query by using the `GET /logs/values` endpoint.
val text : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by the text of the logs. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val path : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their path. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<kotlin.String> = apiInstance.listLogsValues(ownerId, label, startTime, endTime, direction, resource, project, environment, region, instance, host, statusCode, method, task, taskRun, sandbox, build, level, type, text, path, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LogsApi#listLogsValues")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LogsApi#listLogsValues")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return log label values for | |
| **label** | **kotlin.String**| The label to query logs for | [enum: instance, host, statusCode, method, level, type] |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **direction** | **kotlin.String**| The direction to query logs for. Backward will return most recent logs first. Forward will start with the oldest logs in the time range.  | [optional] [enum: forward, backward] |
| **resource** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their resource. A resource is the id of a server, cronjob, job, postgres, redis, workflow, or sandbox group. Required unless &#x60;project&#x60; is provided. | [optional] |
| **project** | **kotlin.String**| The ID of a project to return logs for. The query covers the project&#39;s services, cron jobs, Postgres databases, and Key Value instances. Combine with &#x60;resource&#x60; to narrow the query to specific resources in the project. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment in the project to return logs for. Requires &#x60;project&#x60;. | [optional] |
| **region** | **kotlin.String**| The region to return logs for, such as &#x60;oregon&#x60;. Requires &#x60;project&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region. | [optional] |
| **instance** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by the instance they were emitted from. An instance is the id of a specific running server. | [optional] |
| **host** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their host. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **statusCode** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their status code. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **method** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their requests method. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **task** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their task(s) | [optional] |
| **taskRun** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their task run id(s) | [optional] |
| **sandbox** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by sandbox ID. | [optional] |
| **build** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by build ID, such as a service build or a sandbox image build. | [optional] |
| **level** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their severity level. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **type** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their type. Types include &#x60;app&#x60; for application logs, &#x60;request&#x60; for request logs, and &#x60;build&#x60; for build logs. You can find the full set of types available for a query by using the &#x60;GET /logs/values&#x60; endpoint. | [optional] |
| **text** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by the text of the logs. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **path** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their path. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

**kotlin.collections.List&lt;kotlin.String&gt;**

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

<a id="listResourceLogStreams"></a>
# **listResourceLogStreams**
> kotlin.collections.List&lt;ListResourceLogStreams200ResponseInner&gt; listResourceLogStreams(ownerId, logStreamId, resourceId, setting, cursor, limit)

List log stream overrides

Lists log stream overrides for the provided workspace that match the provided filters. These overrides take precedence over the workspace&#39;s default log stream.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = LogsApi()
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val logStreamId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter log streams by their id.
val resourceId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | IDs of resources (server, cron job, postgres, or redis) to filter by
val setting : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter log streams by their setting.
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<ListResourceLogStreams200ResponseInner> = apiInstance.listResourceLogStreams(ownerId, logStreamId, resourceId, setting, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LogsApi#listResourceLogStreams")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LogsApi#listResourceLogStreams")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **logStreamId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter log streams by their id. | [optional] |
| **resourceId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| IDs of resources (server, cron job, postgres, or redis) to filter by | [optional] |
| **setting** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter log streams by their setting. | [optional] [enum: send, drop] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;ListResourceLogStreams200ResponseInner&gt;**](ListResourceLogStreams200ResponseInner.md)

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

<a id="subscribeLogs"></a>
# **subscribeLogs**
> subscribeLogs(ownerId, startTime, endTime, direction, resource, project, environment, region, instance, host, statusCode, method, task, taskRun, sandbox, build, level, type, text, path, limit)

Subscribe to new logs

Open a websocket connection to subscribe to logs matching the provided filters. Logs are streamed in real-time as they are generated.  You can query for logs across multiple resources, but all resources must be in the same region and belong to the same owner. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = LogsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return logs for
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val direction : kotlin.String = direction_example // kotlin.String | The direction to query logs for. Backward will return most recent logs first. Forward will start with the oldest logs in the time range. 
val resource : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their resource. A resource is the id of a server, cronjob, job, postgres, redis, workflow, or sandbox group. Required unless `project` is provided.
val project : kotlin.String = project_example // kotlin.String | The ID of a project to return logs for. The query covers the project's services, cron jobs, Postgres databases, and Key Value instances. Combine with `resource` to narrow the query to specific resources in the project.
val environment : kotlin.String = environment_example // kotlin.String | The ID of an environment in the project to return logs for. Requires `project`.
val region : kotlin.String = region_example // kotlin.String | The region to return logs for, such as `oregon`. Requires `project`. Required when the project's or environment's resources are in more than one region.
val instance : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by the instance they were emitted from. An instance is the id of a specific running server.
val host : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their host. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val statusCode : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their status code. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val method : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their requests method. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val task : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their task(s)
val taskRun : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their task run id(s)
val sandbox : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by sandbox ID.
val build : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by build ID, such as a service build or a sandbox image build.
val level : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their severity level. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val type : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter logs by their type. Types include `app` for application logs, `request` for request logs, and `build` for build logs. You can find the full set of types available for a query by using the `GET /logs/values` endpoint.
val text : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by the text of the logs. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val path : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter request logs by their path. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported.
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    apiInstance.subscribeLogs(ownerId, startTime, endTime, direction, resource, project, environment, region, instance, host, statusCode, method, task, taskRun, sandbox, build, level, type, text, path, limit)
} catch (e: ClientException) {
    println("4xx response calling LogsApi#subscribeLogs")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LogsApi#subscribeLogs")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return logs for | |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **direction** | **kotlin.String**| The direction to query logs for. Backward will return most recent logs first. Forward will start with the oldest logs in the time range.  | [optional] [enum: forward, backward] |
| **resource** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their resource. A resource is the id of a server, cronjob, job, postgres, redis, workflow, or sandbox group. Required unless &#x60;project&#x60; is provided. | [optional] |
| **project** | **kotlin.String**| The ID of a project to return logs for. The query covers the project&#39;s services, cron jobs, Postgres databases, and Key Value instances. Combine with &#x60;resource&#x60; to narrow the query to specific resources in the project. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment in the project to return logs for. Requires &#x60;project&#x60;. | [optional] |
| **region** | **kotlin.String**| The region to return logs for, such as &#x60;oregon&#x60;. Requires &#x60;project&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region. | [optional] |
| **instance** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by the instance they were emitted from. An instance is the id of a specific running server. | [optional] |
| **host** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their host. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **statusCode** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their status code. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **method** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their requests method. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **task** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their task(s) | [optional] |
| **taskRun** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their task run id(s) | [optional] |
| **sandbox** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by sandbox ID. | [optional] |
| **build** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by build ID, such as a service build or a sandbox image build. | [optional] |
| **level** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their severity level. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **type** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter logs by their type. Types include &#x60;app&#x60; for application logs, &#x60;request&#x60; for request logs, and &#x60;build&#x60; for build logs. You can find the full set of types available for a query by using the &#x60;GET /logs/values&#x60; endpoint. | [optional] |
| **text** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by the text of the logs. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **path** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter request logs by their path. [Wildcards and regex](https://render.com/docs/logging#wildcards-and-regular-expressions) are supported. | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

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

<a id="updateOwnerLogStream"></a>
# **updateOwnerLogStream**
> GetOwnerLogStream200Response updateOwnerLogStream(ownerId, updateOwnerLogStreamRequest)

Update log stream

Updates log stream information for the specified workspace. All logs for resources owned by this workspace will be sent to this log stream unless overridden by individual resources.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = LogsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to update log stream information for
val updateOwnerLogStreamRequest : UpdateOwnerLogStreamRequest =  // UpdateOwnerLogStreamRequest | 
try {
    val result : GetOwnerLogStream200Response = apiInstance.updateOwnerLogStream(ownerId, updateOwnerLogStreamRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LogsApi#updateOwnerLogStream")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LogsApi#updateOwnerLogStream")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to update log stream information for | |
| **updateOwnerLogStreamRequest** | [**UpdateOwnerLogStreamRequest**](UpdateOwnerLogStreamRequest.md)|  | |

### Return type

[**GetOwnerLogStream200Response**](GetOwnerLogStream200Response.md)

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

<a id="updateResourceLogStream"></a>
# **updateResourceLogStream**
> ListResourceLogStreams200ResponseInner updateResourceLogStream(resourceId, updateResourceLogStreamRequest)

Update log stream override

Updates log stream override information for the specified resource. A log stream override takes precedence over a workspace&#39;s default log stream.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = LogsApi()
val resourceId : kotlin.String = resourceId_example // kotlin.String | The ID of the resource (server, cron job, postgres, or redis) to update log stream override information for
val updateResourceLogStreamRequest : UpdateResourceLogStreamRequest =  // UpdateResourceLogStreamRequest | 
try {
    val result : ListResourceLogStreams200ResponseInner = apiInstance.updateResourceLogStream(resourceId, updateResourceLogStreamRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LogsApi#updateResourceLogStream")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LogsApi#updateResourceLogStream")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **resourceId** | **kotlin.String**| The ID of the resource (server, cron job, postgres, or redis) to update log stream override information for | |
| **updateResourceLogStreamRequest** | [**UpdateResourceLogStreamRequest**](UpdateResourceLogStreamRequest.md)|  | |

### Return type

[**ListResourceLogStreams200ResponseInner**](ListResourceLogStreams200ResponseInner.md)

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

