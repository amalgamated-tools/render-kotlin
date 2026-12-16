# MetricsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**deleteOwnerMetricsStream**](MetricsApi.md#deleteOwnerMetricsStream) | **DELETE** /metrics-stream/{ownerId} | Delete metrics stream |
| [**getActiveConnections**](MetricsApi.md#getActiveConnections) | **GET** /metrics/active-connections | Get active connection count |
| [**getBandwidth**](MetricsApi.md#getBandwidth) | **GET** /metrics/bandwidth | Get bandwidth usage |
| [**getBandwidthSources**](MetricsApi.md#getBandwidthSources) | **GET** /metrics/bandwidth-sources | Get bandwidth usage breakdown by traffic source |
| [**getCpu**](MetricsApi.md#getCpu) | **GET** /metrics/cpu | Get CPU usage |
| [**getCpuLimit**](MetricsApi.md#getCpuLimit) | **GET** /metrics/cpu-limit | Get CPU limit |
| [**getCpuTarget**](MetricsApi.md#getCpuTarget) | **GET** /metrics/cpu-target | Get CPU target |
| [**getDiskCapacity**](MetricsApi.md#getDiskCapacity) | **GET** /metrics/disk-capacity | Get disk capacity |
| [**getDiskUsage**](MetricsApi.md#getDiskUsage) | **GET** /metrics/disk-usage | Get disk usage |
| [**getHttpLatency**](MetricsApi.md#getHttpLatency) | **GET** /metrics/http-latency | Get HTTP latency |
| [**getHttpRequests**](MetricsApi.md#getHttpRequests) | **GET** /metrics/http-requests | Get HTTP request count |
| [**getInstanceCount**](MetricsApi.md#getInstanceCount) | **GET** /metrics/instance-count | Get instance count |
| [**getMemory**](MetricsApi.md#getMemory) | **GET** /metrics/memory | Get memory usage |
| [**getMemoryLimit**](MetricsApi.md#getMemoryLimit) | **GET** /metrics/memory-limit | Get memory limit |
| [**getMemoryTarget**](MetricsApi.md#getMemoryTarget) | **GET** /metrics/memory-target | Get memory target |
| [**getOwnerMetricsStream**](MetricsApi.md#getOwnerMetricsStream) | **GET** /metrics-stream/{ownerId} | Retrieve metrics stream |
| [**getPostgresDatabaseSize**](MetricsApi.md#getPostgresDatabaseSize) | **GET** /metrics/postgres-database-size | Get database size |
| [**getPostgresLoad**](MetricsApi.md#getPostgresLoad) | **GET** /metrics/postgres-load | Get Postgres load |
| [**getPostgresReplicationSlotActive**](MetricsApi.md#getPostgresReplicationSlotActive) | **GET** /metrics/postgres-replication-slot-active | Get logical replication slot activity |
| [**getPostgresReplicationSlotLag**](MetricsApi.md#getPostgresReplicationSlotLag) | **GET** /metrics/postgres-replication-slot-lag | Get logical replication slot lag |
| [**getPostgresReplicationSlotRetainedWal**](MetricsApi.md#getPostgresReplicationSlotRetainedWal) | **GET** /metrics/postgres-replication-slot-retained-wal | Get logical replication slot retained WAL |
| [**getPostgresTransactionIdExhaustion**](MetricsApi.md#getPostgresTransactionIdExhaustion) | **GET** /metrics/postgres-transaction-id-exhaustion | Get transaction ID exhaustion |
| [**getPostgresTransactionIdExhaustionLimit**](MetricsApi.md#getPostgresTransactionIdExhaustionLimit) | **GET** /metrics/postgres-transaction-id-exhaustion-limit | Get transaction ID exhaustion limit |
| [**getReplicationLag**](MetricsApi.md#getReplicationLag) | **GET** /metrics/replication-lag | Get replica lag |
| [**getTaskRunsCompleted**](MetricsApi.md#getTaskRunsCompleted) | **GET** /metrics/task-runs-completed | Get task runs completed count |
| [**getTaskRunsQueued**](MetricsApi.md#getTaskRunsQueued) | **GET** /metrics/task-runs-queued | Get task runs queued count |
| [**listApplicationFilterValues**](MetricsApi.md#listApplicationFilterValues) | **GET** /metrics/filters/application | List queryable instance values |
| [**listHttpFilterValues**](MetricsApi.md#listHttpFilterValues) | **GET** /metrics/filters/http | List queryable status codes and host values |
| [**listPathFilterValues**](MetricsApi.md#listPathFilterValues) | **GET** /metrics/filters/path | List queryable paths |
| [**upsertOwnerMetricsStream**](MetricsApi.md#upsertOwnerMetricsStream) | **PUT** /metrics-stream/{ownerId} | Create or update metrics stream |


<a id="deleteOwnerMetricsStream"></a>
# **deleteOwnerMetricsStream**
> deleteOwnerMetricsStream(ownerId)

Delete metrics stream

Deletes the metrics stream for the specified workspace.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return metrics stream information for
try {
    apiInstance.deleteOwnerMetricsStream(ownerId)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#deleteOwnerMetricsStream")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#deleteOwnerMetricsStream")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return metrics stream information for | |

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

<a id="getActiveConnections"></a>
# **getActiveConnections**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getActiveConnections(startTime, endTime, resolutionSeconds, resource, project, environment, region)

Get active connection count

Get the number of active connections for one or more Postgres databases or Redis instances. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = dpg-xxxxx,red-xxxxx // kotlin.String | Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources Postgres ids or Redis ids
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getActiveConnections(startTime, endTime, resolutionSeconds, resource, project, environment, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getActiveConnections")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getActiveConnections")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources Postgres ids or Redis ids | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getBandwidth"></a>
# **getBandwidth**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getBandwidth(startTime, endTime, resource, service, project, environment, region)

Get bandwidth usage

Get bandwidth usage for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resource : kotlin.String = srv-xxxxx // kotlin.String | Service ID to query. When multiple service ids are provided, they are ORed together
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getBandwidth(startTime, endTime, resource, service, project, environment, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getBandwidth")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getBandwidth")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resource** | **kotlin.String**| Service ID to query. When multiple service ids are provided, they are ORed together | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getBandwidthSources"></a>
# **getBandwidthSources**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getBandwidthSources(startTime, endTime, resource, service, project, environment, region)

Get bandwidth usage breakdown by traffic source

Get bandwidth usage for one or more resources broken down by traffic source (HTTP, WebSocket, NAT, PrivateLink).  Returns hourly data points with traffic source breakdown. Traffic source data is available from March 9, 2025 onwards. Queries for earlier dates will return a 400 Bad Request error. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resource : kotlin.String = srv-xxxxx // kotlin.String | Service ID to query. When multiple service ids are provided, they are ORed together
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getBandwidthSources(startTime, endTime, resource, service, project, environment, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getBandwidthSources")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getBandwidthSources")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resource** | **kotlin.String**| Service ID to query. When multiple service ids are provided, they are ORed together | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getCpu"></a>
# **getCpu**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getCpu(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, aggregationMethod, region)

Get CPU usage

Get CPU usage for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx,dpg-xxxxx,red-xxxxx // kotlin.String | Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val instance : kotlin.String = srv-xxxxx-yyyy // kotlin.String | Instance ID to query. When multiple instance ID query params are provided, they are ORed together
val aggregationMethod : kotlin.String = aggregationMethod_example // kotlin.String | The aggregation method to apply to multiple time series
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getCpu(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, aggregationMethod, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getCpu")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getCpu")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **instance** | **kotlin.String**| Instance ID to query. When multiple instance ID query params are provided, they are ORed together | [optional] |
| **aggregationMethod** | **kotlin.String**| The aggregation method to apply to multiple time series | [optional] [enum: AVG, MAX, MIN] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getCpuLimit"></a>
# **getCpuLimit**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getCpuLimit(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, region)

Get CPU limit

Get the CPU limit for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx,dpg-xxxxx,red-xxxxx // kotlin.String | Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val instance : kotlin.String = srv-xxxxx-yyyy // kotlin.String | Instance ID to query. When multiple instance ID query params are provided, they are ORed together
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getCpuLimit(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getCpuLimit")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getCpuLimit")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **instance** | **kotlin.String**| Instance ID to query. When multiple instance ID query params are provided, they are ORed together | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getCpuTarget"></a>
# **getCpuTarget**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getCpuTarget(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, region)

Get CPU target

Get CPU target for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx,dpg-xxxxx,red-xxxxx // kotlin.String | Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val instance : kotlin.String = srv-xxxxx-yyyy // kotlin.String | Instance ID to query. When multiple instance ID query params are provided, they are ORed together
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getCpuTarget(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getCpuTarget")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getCpuTarget")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **instance** | **kotlin.String**| Instance ID to query. When multiple instance ID query params are provided, they are ORed together | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getDiskCapacity"></a>
# **getDiskCapacity**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getDiskCapacity(startTime, endTime, resolutionSeconds, resource, service, project, environment, region)

Get disk capacity

Get persistent disk capacity for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx,dpg-xxxxx,red-xxxxx // kotlin.String | Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getDiskCapacity(startTime, endTime, resolutionSeconds, resource, service, project, environment, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getDiskCapacity")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getDiskCapacity")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getDiskUsage"></a>
# **getDiskUsage**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getDiskUsage(startTime, endTime, resolutionSeconds, resource, service, project, environment, region)

Get disk usage

Get persistent disk usage for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx,dpg-xxxxx,red-xxxxx // kotlin.String | Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getDiskUsage(startTime, endTime, resolutionSeconds, resource, service, project, environment, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getDiskUsage")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getDiskUsage")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getHttpLatency"></a>
# **getHttpLatency**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getHttpLatency(startTime, endTime, resolutionSeconds, resource, service, project, environment, host, path, quantile, region)

Get HTTP latency

Get HTTP latency metrics for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx // kotlin.String | Service ID to query. When multiple service ids are provided, they are ORed together
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val host : kotlin.String = example.com // kotlin.String | The hosts of HTTP requests to filter to. When multiple host query params are provided, they are ORed together
val path : kotlin.String = /graphql // kotlin.String | The paths of HTTP requests to filter to. When multiple path query params are provided, they are ORed together
val quantile : java.math.BigDecimal = 0.99 // java.math.BigDecimal | The quantile of latencies to fetch. When multiple quantile query params are provided, they are ORed together
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getHttpLatency(startTime, endTime, resolutionSeconds, resource, service, project, environment, host, path, quantile, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getHttpLatency")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getHttpLatency")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Service ID to query. When multiple service ids are provided, they are ORed together | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **host** | **kotlin.String**| The hosts of HTTP requests to filter to. When multiple host query params are provided, they are ORed together | [optional] |
| **path** | **kotlin.String**| The paths of HTTP requests to filter to. When multiple path query params are provided, they are ORed together | [optional] |
| **quantile** | **java.math.BigDecimal**| The quantile of latencies to fetch. When multiple quantile query params are provided, they are ORed together | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getHttpRequests"></a>
# **getHttpRequests**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getHttpRequests(startTime, endTime, resolutionSeconds, resource, service, project, environment, host, path, aggregateBy, region)

Get HTTP request count

Get the HTTP request count for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx // kotlin.String | Service ID to query. When multiple service ids are provided, they are ORed together
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val host : kotlin.String = example.com // kotlin.String | The hosts of HTTP requests to filter to. When multiple host query params are provided, they are ORed together
val path : kotlin.String = /graphql // kotlin.String | The paths of HTTP requests to filter to. When multiple path query params are provided, they are ORed together
val aggregateBy : kotlin.String = aggregateBy_example // kotlin.String | The field to aggregate by
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getHttpRequests(startTime, endTime, resolutionSeconds, resource, service, project, environment, host, path, aggregateBy, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getHttpRequests")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getHttpRequests")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Service ID to query. When multiple service ids are provided, they are ORed together | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **host** | **kotlin.String**| The hosts of HTTP requests to filter to. When multiple host query params are provided, they are ORed together | [optional] |
| **path** | **kotlin.String**| The paths of HTTP requests to filter to. When multiple path query params are provided, they are ORed together | [optional] |
| **aggregateBy** | **kotlin.String**| The field to aggregate by | [optional] [enum: statusCode, host] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getInstanceCount"></a>
# **getInstanceCount**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getInstanceCount(startTime, endTime, resolutionSeconds, resource, service, project, environment, region)

Get instance count

Get the instance count for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx,dpg-xxxxx,red-xxxxx // kotlin.String | Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getInstanceCount(startTime, endTime, resolutionSeconds, resource, service, project, environment, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getInstanceCount")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getInstanceCount")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getMemory"></a>
# **getMemory**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getMemory(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, region)

Get memory usage

Get memory usage for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx,dpg-xxxxx,red-xxxxx // kotlin.String | Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val instance : kotlin.String = srv-xxxxx-yyyy // kotlin.String | Instance ID to query. When multiple instance ID query params are provided, they are ORed together
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getMemory(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getMemory")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getMemory")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **instance** | **kotlin.String**| Instance ID to query. When multiple instance ID query params are provided, they are ORed together | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getMemoryLimit"></a>
# **getMemoryLimit**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getMemoryLimit(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, region)

Get memory limit

Get the memory limit for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx,dpg-xxxxx,red-xxxxx // kotlin.String | Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val instance : kotlin.String = srv-xxxxx-yyyy // kotlin.String | Instance ID to query. When multiple instance ID query params are provided, they are ORed together
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getMemoryLimit(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getMemoryLimit")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getMemoryLimit")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **instance** | **kotlin.String**| Instance ID to query. When multiple instance ID query params are provided, they are ORed together | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getMemoryTarget"></a>
# **getMemoryTarget**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getMemoryTarget(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, region)

Get memory target

Get memory target for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx,dpg-xxxxx,red-xxxxx // kotlin.String | Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val instance : kotlin.String = srv-xxxxx-yyyy // kotlin.String | Instance ID to query. When multiple instance ID query params are provided, they are ORed together
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getMemoryTarget(startTime, endTime, resolutionSeconds, resource, service, project, environment, instance, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getMemoryTarget")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getMemoryTarget")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Resource ID to query. When multiple resource query params are provided, they are ORed together. Resources can be service ids, Postgres ids, or Redis ids | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **instance** | **kotlin.String**| Instance ID to query. When multiple instance ID query params are provided, they are ORed together | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getOwnerMetricsStream"></a>
# **getOwnerMetricsStream**
> GetOwnerMetricsStream200Response getOwnerMetricsStream(ownerId)

Retrieve metrics stream

Returns metrics stream information for the specified workspace.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return metrics stream information for
try {
    val result : GetOwnerMetricsStream200Response = apiInstance.getOwnerMetricsStream(ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getOwnerMetricsStream")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getOwnerMetricsStream")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return metrics stream information for | |

### Return type

[**GetOwnerMetricsStream200Response**](GetOwnerMetricsStream200Response.md)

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

<a id="getPostgresDatabaseSize"></a>
# **getPostgresDatabaseSize**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getPostgresDatabaseSize(startTime, endTime, resolutionSeconds, resource)

Get database size

Get the on-disk size of each database in a Postgres instance, in &#x60;bytes&#x60;. Returns one time series per database, labeled &#x60;resource&#x60; (the Postgres ID) and &#x60;databaseName&#x60;. The &#x60;postgres&#x60;, &#x60;template0&#x60; and &#x60;template1&#x60; databases are not included.  Compare the total with disk usage (&#x60;/metrics/disk-usage&#x60;) to see how much of the disk holds table and index data, as opposed to write-ahead log and other files. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = dpg-xxxxx // kotlin.String | Postgres ID to query. When multiple resource query params are provided, they are ORed together
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getPostgresDatabaseSize(startTime, endTime, resolutionSeconds, resource)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getPostgresDatabaseSize")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getPostgresDatabaseSize")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Postgres ID to query. When multiple resource query params are provided, they are ORed together | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getPostgresLoad"></a>
# **getPostgresLoad**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getPostgresLoad(startTime, endTime, resolutionSeconds, resource)

Get Postgres load

Get the average number of active sessions on a Postgres database over each step, by what each session was waiting on. A session that is running and not waiting counts as &#x60;CPU&#x60;. Load well above the database&#39;s CPU count means sessions are queuing, and load concentrated in one wait event, such as &#x60;Lock&#x60; or &#x60;IO&#x60;, shows where they wait.  Returns one time series per wait event, labeled &#x60;waitEventType&#x60; and &#x60;waitEvent&#x60; with Postgres&#39;s wait event names (for example &#x60;Lock&#x60; and &#x60;relation&#x60;, or &#x60;IO&#x60; and &#x60;DataFileRead&#x60;), in &#x60;unitless&#x60;. Sessions in all of the instance&#39;s databases are added together. An idle database returns no series. For a high availability database, only the primary is counted; pass a read replica&#39;s ID to get that replica&#39;s load. Query one Postgres ID at a time. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = dpg-xxxxx // kotlin.String | Postgres ID to query. When multiple resource query params are provided, they are ORed together
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getPostgresLoad(startTime, endTime, resolutionSeconds, resource)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getPostgresLoad")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getPostgresLoad")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Postgres ID to query. When multiple resource query params are provided, they are ORed together | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getPostgresReplicationSlotActive"></a>
# **getPostgresReplicationSlotActive**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getPostgresReplicationSlotActive(startTime, endTime, resolutionSeconds, resource)

Get logical replication slot activity

Get whether a client is connected to each logical replication slot of one Postgres database: &#x60;1&#x60; while connected, &#x60;0&#x60; otherwise. A slot that stays at &#x60;0&#x60; still keeps write-ahead log on disk; compare it with &#x60;/metrics/postgres-replication-slot-retained-wal&#x60;, which has no values for a slot Postgres has invalidated.  Returns one time series per slot, labeled &#x60;slotName&#x60;, in &#x60;unitless&#x60;. Temporary slots that Postgres creates to copy tables for a new subscription are not included. Query one Postgres ID at a time. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = dpg-xxxxx // kotlin.String | Postgres ID to query. When multiple resource query params are provided, they are ORed together
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getPostgresReplicationSlotActive(startTime, endTime, resolutionSeconds, resource)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getPostgresReplicationSlotActive")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getPostgresReplicationSlotActive")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Postgres ID to query. When multiple resource query params are provided, they are ORed together | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getPostgresReplicationSlotLag"></a>
# **getPostgresReplicationSlotLag**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getPostgresReplicationSlotLag(startTime, endTime, resolutionSeconds, resource)

Get logical replication slot lag

Get the bytes of write-ahead log (WAL) that each logical replication slot&#39;s client has not yet confirmed, for one Postgres database. A growing value means the client (for example, a change data capture tool) is falling behind or disconnected. Postgres keeps the WAL a slot still needs on disk, so a lagging slot grows disk usage.  A slot that Postgres has invalidated, for example after it kept more WAL than Postgres allows, keeps reporting lag but holds no disk, and its client cannot resume from it. Such a slot has no values in &#x60;/metrics/postgres-replication-slot-retained-wal&#x60;.  Returns one time series per slot, labeled &#x60;slotName&#x60;, in &#x60;bytes&#x60;. Temporary slots that Postgres creates to copy tables for a new subscription are not included. Query one Postgres ID at a time. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = dpg-xxxxx // kotlin.String | Postgres ID to query. When multiple resource query params are provided, they are ORed together
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getPostgresReplicationSlotLag(startTime, endTime, resolutionSeconds, resource)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getPostgresReplicationSlotLag")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getPostgresReplicationSlotLag")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Postgres ID to query. When multiple resource query params are provided, they are ORed together | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getPostgresReplicationSlotRetainedWal"></a>
# **getPostgresReplicationSlotRetainedWal**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getPostgresReplicationSlotRetainedWal(startTime, endTime, resolutionSeconds, resource)

Get logical replication slot retained WAL

Get the bytes of write-ahead log (WAL) each logical replication slot keeps on disk, for one Postgres database. Postgres cannot remove WAL that a slot still needs, so a slot whose client is disconnected or falling behind grows this value and the database&#39;s disk usage with it.  A slot that Postgres has invalidated, for example after it kept more WAL than Postgres allows, has no values here: it holds no disk, and its client cannot resume from it.  Returns one time series per slot, labeled &#x60;slotName&#x60;, in &#x60;bytes&#x60;. Temporary slots that Postgres creates to copy tables for a new subscription are not included. Query one Postgres ID at a time. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = dpg-xxxxx // kotlin.String | Postgres ID to query. When multiple resource query params are provided, they are ORed together
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getPostgresReplicationSlotRetainedWal(startTime, endTime, resolutionSeconds, resource)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getPostgresReplicationSlotRetainedWal")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getPostgresReplicationSlotRetainedWal")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Postgres ID to query. When multiple resource query params are provided, they are ORed together | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getPostgresTransactionIdExhaustion"></a>
# **getPostgresTransactionIdExhaustion**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getPostgresTransactionIdExhaustion(startTime, endTime, resolutionSeconds, resource)

Get transaction ID exhaustion

Get the age of the oldest unfrozen transaction ID in a Postgres instance, as a whole-number percentage of 2 billion transaction IDs. Postgres stops accepting writes at about 107, shortly before transaction ID wraparound. Vacuum freezes old rows to bring the value back down.  Returns one time series with no labels, in &#x60;unitless&#x60; percent, for the database with the oldest unfrozen transaction ID. Query one Postgres ID at a time. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = dpg-xxxxx // kotlin.String | Postgres ID to query. When multiple resource query params are provided, they are ORed together
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getPostgresTransactionIdExhaustion(startTime, endTime, resolutionSeconds, resource)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getPostgresTransactionIdExhaustion")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getPostgresTransactionIdExhaustion")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Postgres ID to query. When multiple resource query params are provided, they are ORed together | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getPostgresTransactionIdExhaustionLimit"></a>
# **getPostgresTransactionIdExhaustionLimit**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getPostgresTransactionIdExhaustionLimit(startTime, endTime, resolutionSeconds, resource)

Get transaction ID exhaustion limit

Get the transaction ID exhaustion percentage at which Postgres forces an autovacuum to prevent wraparound (&#x60;autovacuum_freeze_max_age&#x60;), on the same scale as &#x60;/metrics/postgres-transaction-id-exhaustion&#x60;. Exhaustion that stays above this limit means vacuum is not keeping up.  Returns one time series with no labels, in &#x60;unitless&#x60; percent. Query one Postgres ID at a time. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = dpg-xxxxx // kotlin.String | Postgres ID to query. When multiple resource query params are provided, they are ORed together
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getPostgresTransactionIdExhaustionLimit(startTime, endTime, resolutionSeconds, resource)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getPostgresTransactionIdExhaustionLimit")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getPostgresTransactionIdExhaustionLimit")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Postgres ID to query. When multiple resource query params are provided, they are ORed together | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getReplicationLag"></a>
# **getReplicationLag**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getReplicationLag(startTime, endTime, resolutionSeconds, resource, project, environment, region)

Get replica lag

Get the seconds each read replica of a Postgres database is behind its primary. Pass the primary&#39;s ID. Returns one time series per read replica, labeled &#x60;host&#x60; with the replica&#39;s ID. High availability standbys are not included. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = dpg-xxxxx // kotlin.String | Postgres ID to query. When multiple resource query params are provided, they are ORed together
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getReplicationLag(startTime, endTime, resolutionSeconds, resource, project, environment, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getReplicationLag")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getReplicationLag")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Postgres ID to query. When multiple resource query params are provided, they are ORed together | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getTaskRunsCompleted"></a>
# **getTaskRunsCompleted**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getTaskRunsCompleted(aggregationMethod, startTime, endTime, resolutionSeconds, resource, state, aggregateBy)

Get task runs completed count

Get the total number of task runs completed for one or more tasks. Optionally filter by state (succeeded/failed) or aggregate by state. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val aggregationMethod : kotlin.String = aggregationMethod_example // kotlin.String | How to combine the matching series. Render rejects requests without it. See Scripts/metrics-quirks.py.
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = wfl-xxxxx // kotlin.String | Workflow ID to query. A task ID returns zeros; counts for a workflow include its flow runs. See Scripts/metrics-quirks.py.
val state : kotlin.String = state_example // kotlin.String | The state of task runs to filter to. When multiple state query params are provided, they are ORed together
val aggregateBy : kotlin.String = aggregateBy_example // kotlin.String | The field to aggregate by
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getTaskRunsCompleted(aggregationMethod, startTime, endTime, resolutionSeconds, resource, state, aggregateBy)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getTaskRunsCompleted")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getTaskRunsCompleted")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aggregationMethod** | **kotlin.String**| How to combine the matching series. Render rejects requests without it. See Scripts/metrics-quirks.py. | [enum: SUM] |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Workflow ID to query. A task ID returns zeros; counts for a workflow include its flow runs. See Scripts/metrics-quirks.py. | [optional] |
| **state** | **kotlin.String**| The state of task runs to filter to. When multiple state query params are provided, they are ORed together | [optional] [enum: succeeded, failed] |
| **aggregateBy** | **kotlin.String**| The field to aggregate by | [optional] [enum: state] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="getTaskRunsQueued"></a>
# **getTaskRunsQueued**
> kotlin.collections.List&lt;GetCpu200ResponseInner&gt; getTaskRunsQueued(aggregationMethod, startTime, endTime, resolutionSeconds, resource)

Get task runs queued count

Get the total number of task runs queued for one or more tasks. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val aggregationMethod : kotlin.String = aggregationMethod_example // kotlin.String | How to combine the matching series. Render rejects requests without it. See Scripts/metrics-quirks.py.
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = wfl-xxxxx // kotlin.String | Workflow ID to query. A task ID returns zeros; counts for a workflow include its flow runs. See Scripts/metrics-quirks.py.
try {
    val result : kotlin.collections.List<GetCpu200ResponseInner> = apiInstance.getTaskRunsQueued(aggregationMethod, startTime, endTime, resolutionSeconds, resource)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#getTaskRunsQueued")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#getTaskRunsQueued")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aggregationMethod** | **kotlin.String**| How to combine the matching series. Render rejects requests without it. See Scripts/metrics-quirks.py. | [enum: SUM] |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Workflow ID to query. A task ID returns zeros; counts for a workflow include its flow runs. See Scripts/metrics-quirks.py. | [optional] |

### Return type

[**kotlin.collections.List&lt;GetCpu200ResponseInner&gt;**](GetCpu200ResponseInner.md)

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

<a id="listApplicationFilterValues"></a>
# **listApplicationFilterValues**
> kotlin.collections.List&lt;ListApplicationFilterValues200ResponseInner&gt; listApplicationFilterValues(startTime, endTime, resolutionSeconds, resource, service, project, environment, region)

List queryable instance values

List instance values to filter by for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val resource : kotlin.String = srv-xxxxx // kotlin.String | Service ID to query. When multiple service ids are provided, they are ORed together
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<ListApplicationFilterValues200ResponseInner> = apiInstance.listApplicationFilterValues(startTime, endTime, resolutionSeconds, resource, service, project, environment, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#listApplicationFilterValues")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#listApplicationFilterValues")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **resource** | **kotlin.String**| Service ID to query. When multiple service ids are provided, they are ORed together | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;ListApplicationFilterValues200ResponseInner&gt;**](ListApplicationFilterValues200ResponseInner.md)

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

<a id="listHttpFilterValues"></a>
# **listHttpFilterValues**
> kotlin.collections.List&lt;ListHttpFilterValues200ResponseInner&gt; listHttpFilterValues(startTime, endTime, resolutionSeconds, service, project, environment, host, statusCode, region)

List queryable status codes and host values

List status codes and host values to filter by for one or more resources. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val resolutionSeconds : kotlin.Int = 60 // kotlin.Int | The resolution of the returned data
val service : kotlin.String = srv-xxxxx // kotlin.String | Service ID to query. The only resource parameter this endpoint accepts — it rejects `resource`. See Scripts/metrics-quirks.py.
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val host : kotlin.String = example.com // kotlin.String | The hosts of HTTP requests to filter to. When multiple host query params are provided, they are ORed together
val statusCode : kotlin.String = 200 // kotlin.String | The status codes of HTTP requests to filter to. When multiple status code query params are provided, they are ORed together
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<ListHttpFilterValues200ResponseInner> = apiInstance.listHttpFilterValues(startTime, endTime, resolutionSeconds, service, project, environment, host, statusCode, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#listHttpFilterValues")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#listHttpFilterValues")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **resolutionSeconds** | **kotlin.Int**| The resolution of the returned data | [optional] |
| **service** | **kotlin.String**| Service ID to query. The only resource parameter this endpoint accepts — it rejects &#x60;resource&#x60;. See Scripts/metrics-quirks.py. | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **host** | **kotlin.String**| The hosts of HTTP requests to filter to. When multiple host query params are provided, they are ORed together | [optional] |
| **statusCode** | **kotlin.String**| The status codes of HTTP requests to filter to. When multiple status code query params are provided, they are ORed together | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

### Return type

[**kotlin.collections.List&lt;ListHttpFilterValues200ResponseInner&gt;**](ListHttpFilterValues200ResponseInner.md)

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

<a id="listPathFilterValues"></a>
# **listPathFilterValues**
> kotlin.collections.List&lt;kotlin.String&gt; listPathFilterValues(resource, service, project, environment, host, statusCode, path, region)

List queryable paths

The path suggestions are based on the most recent 5000 log lines as filtered by the provided filters

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val resource : kotlin.String = srv-xxxxx // kotlin.String | Service ID to query. When multiple service ids are provided, they are ORed together
val service : kotlin.String = srv-xxxxx // kotlin.String | This parameter is deprecated. Please use `resource` instead
val project : kotlin.String = prj-xxxxx // kotlin.String | The ID of a project to query. The query covers the resources in the project that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn't exist or that you can't access returns a 404.
val environment : kotlin.String = evm-xxxxx // kotlin.String | The ID of an environment to query. The query covers the resources in the environment that you can view, so `resource` is optional when this is provided. If `resource` is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If `project` is also provided, the environment must belong to that project. An environment that doesn't exist or that you can't access returns a 404.
val host : kotlin.String = example.com // kotlin.String | The hosts of HTTP requests to filter to. When multiple host query params are provided, they are ORed together
val statusCode : kotlin.String = 200 // kotlin.String | The status codes of HTTP requests to filter to. When multiple status code query params are provided, they are ORed together
val path : kotlin.String = /graphql // kotlin.String | The paths of HTTP requests to filter to. When multiple path query params are provided, they are ORed together
val region : kotlin.String = oregon // kotlin.String | The region to query when querying by `project` or `environment`. Required when the project's or environment's resources are in more than one region
try {
    val result : kotlin.collections.List<kotlin.String> = apiInstance.listPathFilterValues(resource, service, project, environment, host, statusCode, path, region)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#listPathFilterValues")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#listPathFilterValues")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **resource** | **kotlin.String**| Service ID to query. When multiple service ids are provided, they are ORed together | [optional] |
| **service** | **kotlin.String**| This parameter is deprecated. Please use &#x60;resource&#x60; instead | [optional] |
| **project** | **kotlin.String**| The ID of a project to query. The query covers the resources in the project that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the project. Only one project can be provided. A project that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **environment** | **kotlin.String**| The ID of an environment to query. The query covers the resources in the environment that you can view, so &#x60;resource&#x60; is optional when this is provided. If &#x60;resource&#x60; is also provided, the query covers only those resources, and each must belong to the environment. Only one environment can be provided. If &#x60;project&#x60; is also provided, the environment must belong to that project. An environment that doesn&#39;t exist or that you can&#39;t access returns a 404. | [optional] |
| **host** | **kotlin.String**| The hosts of HTTP requests to filter to. When multiple host query params are provided, they are ORed together | [optional] |
| **statusCode** | **kotlin.String**| The status codes of HTTP requests to filter to. When multiple status code query params are provided, they are ORed together | [optional] |
| **path** | **kotlin.String**| The paths of HTTP requests to filter to. When multiple path query params are provided, they are ORed together | [optional] |
| **region** | **kotlin.String**| The region to query when querying by &#x60;project&#x60; or &#x60;environment&#x60;. Required when the project&#39;s or environment&#39;s resources are in more than one region | [optional] |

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

<a id="upsertOwnerMetricsStream"></a>
# **upsertOwnerMetricsStream**
> GetOwnerMetricsStream200Response upsertOwnerMetricsStream(ownerId, upsertOwnerMetricsStreamRequest)

Create or update metrics stream

Creates or updates the metrics stream for the specified workspace.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = MetricsApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace to return metrics stream information for
val upsertOwnerMetricsStreamRequest : UpsertOwnerMetricsStreamRequest =  // UpsertOwnerMetricsStreamRequest | 
try {
    val result : GetOwnerMetricsStream200Response = apiInstance.upsertOwnerMetricsStream(ownerId, upsertOwnerMetricsStreamRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MetricsApi#upsertOwnerMetricsStream")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MetricsApi#upsertOwnerMetricsStream")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace to return metrics stream information for | |
| **upsertOwnerMetricsStreamRequest** | [**UpsertOwnerMetricsStreamRequest**](UpsertOwnerMetricsStreamRequest.md)|  | |

### Return type

[**GetOwnerMetricsStream200Response**](GetOwnerMetricsStream200Response.md)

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

