# ServicesApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**addOrUpdateSecretFile**](ServicesApi.md#addOrUpdateSecretFile) | **PUT** /services/{serviceId}/secret-files/{envVarKey} | Add or update secret file |
| [**autoscaleService**](ServicesApi.md#autoscaleService) | **PUT** /services/{serviceId}/autoscaling | Update autoscaling config |
| [**createService**](ServicesApi.md#createService) | **POST** /services | Create service |
| [**deleteAutoscalingConfig**](ServicesApi.md#deleteAutoscalingConfig) | **DELETE** /services/{serviceId}/autoscaling | Delete autoscaling config |
| [**deleteEnvVar**](ServicesApi.md#deleteEnvVar) | **DELETE** /services/{serviceId}/env-vars/{envVarKey} | Delete environment variable |
| [**deleteSecretFile**](ServicesApi.md#deleteSecretFile) | **DELETE** /services/{serviceId}/secret-files/{envVarKey} | Delete secret file |
| [**deleteService**](ServicesApi.md#deleteService) | **DELETE** /services/{serviceId} | Delete service |
| [**getEnvVarsForService**](ServicesApi.md#getEnvVarsForService) | **GET** /services/{serviceId}/env-vars | List environment variables |
| [**listEvents**](ServicesApi.md#listEvents) | **GET** /services/{serviceId}/events | List events |
| [**listInstances**](ServicesApi.md#listInstances) | **GET** /services/{serviceId}/instances | List instances |
| [**listSecretFilesForService**](ServicesApi.md#listSecretFilesForService) | **GET** /services/{serviceId}/secret-files | List secret files |
| [**listServices**](ServicesApi.md#listServices) | **GET** /services | List services |
| [**previewService**](ServicesApi.md#previewService) | **POST** /services/{serviceId}/preview | Create service preview (image-backed) |
| [**purgeCache**](ServicesApi.md#purgeCache) | **POST** /services/{serviceId}/cache/purge | Purge Web Service Cache |
| [**restartService**](ServicesApi.md#restartService) | **POST** /services/{serviceId}/restart | Restart service |
| [**resumeService**](ServicesApi.md#resumeService) | **POST** /services/{serviceId}/resume | Resume service |
| [**retrieveEnvVar**](ServicesApi.md#retrieveEnvVar) | **GET** /services/{serviceId}/env-vars/{envVarKey} | Retrieve environment variable |
| [**retrieveSecretFile**](ServicesApi.md#retrieveSecretFile) | **GET** /services/{serviceId}/secret-files/{envVarKey} | Retrieve secret file |
| [**retrieveService**](ServicesApi.md#retrieveService) | **GET** /services/{serviceId} | Retrieve service |
| [**retrieveServiceOutboundIps**](ServicesApi.md#retrieveServiceOutboundIps) | **GET** /services/{serviceId}/outbound-ips | Retrieve service outbound IPs |
| [**scaleService**](ServicesApi.md#scaleService) | **POST** /services/{serviceId}/scale | Scale instance count |
| [**suspendService**](ServicesApi.md#suspendService) | **POST** /services/{serviceId}/suspend | Suspend service |
| [**updateEnvVar**](ServicesApi.md#updateEnvVar) | **PUT** /services/{serviceId}/env-vars/{envVarKey} | Add or update environment variable |
| [**updateEnvVarsForService**](ServicesApi.md#updateEnvVarsForService) | **PUT** /services/{serviceId}/env-vars | Update environment variables |
| [**updateSecretFilesForService**](ServicesApi.md#updateSecretFilesForService) | **PUT** /services/{serviceId}/secret-files | Update secret files |
| [**updateService**](ServicesApi.md#updateService) | **PATCH** /services/{serviceId} | Update service |


<a id="addOrUpdateSecretFile"></a>
# **addOrUpdateSecretFile**
> SecretFile addOrUpdateSecretFile(serviceId, envVarKey, addOrUpdateSecretFileRequest)

Add or update secret file

Add or update a particular secret file for a particular service.  This only applies to secret files set directly on the service, not to secret files in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The file name of the secret file
val addOrUpdateSecretFileRequest : AddOrUpdateSecretFileRequest =  // AddOrUpdateSecretFileRequest | 
try {
    val result : SecretFile = apiInstance.addOrUpdateSecretFile(serviceId, envVarKey, addOrUpdateSecretFileRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#addOrUpdateSecretFile")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#addOrUpdateSecretFile")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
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

<a id="autoscaleService"></a>
# **autoscaleService**
> AutoscaleServiceRequest autoscaleService(serviceId, autoscaleServiceRequest)

Update autoscaling config

Update the [autoscaling](https://render.com/docs/scaling#autoscaling) config for the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val autoscaleServiceRequest : AutoscaleServiceRequest =  // AutoscaleServiceRequest | 
try {
    val result : AutoscaleServiceRequest = apiInstance.autoscaleService(serviceId, autoscaleServiceRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#autoscaleService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#autoscaleService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **autoscaleServiceRequest** | [**AutoscaleServiceRequest**](AutoscaleServiceRequest.md)|  | |

### Return type

[**AutoscaleServiceRequest**](AutoscaleServiceRequest.md)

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

<a id="createService"></a>
# **createService**
> ServiceAndDeploy createService(servicePOST)

Create service

Creates a new Render service in the specified workspace with the specified configuration.  400 with &#x60;code: build_source_region_mismatch&#x60; if &#x60;buildSourceId&#x60; names a git-backed Build Source in a different region than the service. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val servicePOST : ServicePOST =  // ServicePOST | 
try {
    val result : ServiceAndDeploy = apiInstance.createService(servicePOST)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#createService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#createService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **servicePOST** | [**ServicePOST**](ServicePOST.md)|  | |

### Return type

[**ServiceAndDeploy**](ServiceAndDeploy.md)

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

<a id="deleteAutoscalingConfig"></a>
# **deleteAutoscalingConfig**
> deleteAutoscalingConfig(serviceId)

Delete autoscaling config

Delete the autoscaling config for a service given the service id. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    apiInstance.deleteAutoscalingConfig(serviceId)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#deleteAutoscalingConfig")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#deleteAutoscalingConfig")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |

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

<a id="deleteEnvVar"></a>
# **deleteEnvVar**
> deleteEnvVar(serviceId, envVarKey)

Delete environment variable

Delete a particular environment variable from a particular service.  This only applies to environment variables set directly on the service, not to environment variables in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the environment variable
try {
    apiInstance.deleteEnvVar(serviceId, envVarKey)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#deleteEnvVar")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#deleteEnvVar")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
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

<a id="deleteSecretFile"></a>
# **deleteSecretFile**
> deleteSecretFile(serviceId, envVarKey)

Delete secret file

Delete a particular secret file from a particular service.  This only applies to secret files set directly on the service, not to secret files in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The file name of the secret file
try {
    apiInstance.deleteSecretFile(serviceId, envVarKey)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#deleteSecretFile")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#deleteSecretFile")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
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

<a id="deleteService"></a>
# **deleteService**
> deleteService(serviceId)

Delete service

Delete the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    apiInstance.deleteService(serviceId)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#deleteService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#deleteService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |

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

<a id="getEnvVarsForService"></a>
# **getEnvVarsForService**
> kotlin.collections.List&lt;EnvVarWithCursor&gt; getEnvVarsForService(serviceId, cursor, limit)

List environment variables

List all environment variables for the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<EnvVarWithCursor> = apiInstance.getEnvVarsForService(serviceId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#getEnvVarsForService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#getEnvVarsForService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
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

<a id="listEvents"></a>
# **listEvents**
> kotlin.collections.List&lt;ServiceEventWithCursor&gt; listEvents(serviceId, type, startTime, endTime, cursor, limit)

List events

List recent events that occurred for the service with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val type : kotlin.String = type_example // kotlin.String | The type of event to filter to
val startTime : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of start of time range to return. Defaults to `now() - 1 hour`.
val endTime : java.time.OffsetDateTime = 2021-06-17T08:30:30Z // java.time.OffsetDateTime | Epoch/Unix timestamp of end of time range to return. Defaults to `now()`.
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<ServiceEventWithCursor> = apiInstance.listEvents(serviceId, type, startTime, endTime, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#listEvents")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#listEvents")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **type** | **kotlin.String**| The type of event to filter to | [optional] [enum: artifact_fetch_failed, artifact_source_changed, autoscaling_config_changed, autoscaling_ended, autoscaling_started, branch_deleted, build_ended, build_started, commit_ignored, cron_job_run_ended, cron_job_run_started, deploy_ended, deploy_started, disk_created, disk_updated, disk_deleted, disk_snapshot_restored, edge_cache_disabled, edge_cache_enabled, edge_cache_purged, service_disk_usage_high, service_disk_usage_recovered, image_pull_failed, initial_deploy_hook_ended, initial_deploy_hook_started, instance_count_changed, job_run_ended, maintenance_mode_enabled, maintenance_mode_uri_updated, maintenance_ended, maintenance_started, pipeline_minutes_exhausted, plan_changed, pre_deploy_ended, pre_deploy_started, server_available, server_failed, server_hardware_failure, server_restarted, service_resumed, service_suspended, suspender_added, suspender_removed, zero_downtime_redeploy_ended, zero_downtime_redeploy_started, auto_deploy_disabled, auto_deploy_enabled, workflow_version_ended, postgres_available, postgres_backup_completed, postgres_backup_failed, postgres_backup_started, postgres_cluster_leader_changed, postgres_connection_pool_changed, postgres_connection_pool_enabled_changed, postgres_created, postgres_disk_size_changed, postgres_disk_autoscaling_enabled_changed, postgres_ha_status_changed, postgres_restarted, postgres_unavailable, postgres_upgrade_failed, postgres_upgrade_started, postgres_upgrade_succeeded, postgres_restore_failed, postgres_restore_succeeded, postgres_read_replicas_changed, postgres_pitr_checkpoint_started, postgres_pitr_checkpoint_failed, postgres_pitr_checkpoint_completed, postgres_read_replica_stale, postgres_wal_archive_failed, key_value_available, key_value_config_restart, key_value_unhealthy] |
| **startTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of start of time range to return. Defaults to &#x60;now() - 1 hour&#x60;. | [optional] |
| **endTime** | **java.time.OffsetDateTime**| Epoch/Unix timestamp of end of time range to return. Defaults to &#x60;now()&#x60;. | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;ServiceEventWithCursor&gt;**](ServiceEventWithCursor.md)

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

<a id="listInstances"></a>
# **listInstances**
> kotlin.collections.List&lt;ServiceInstance&gt; listInstances(serviceId)

List instances

List instances for the provided service.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    val result : kotlin.collections.List<ServiceInstance> = apiInstance.listInstances(serviceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#listInstances")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#listInstances")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |

### Return type

[**kotlin.collections.List&lt;ServiceInstance&gt;**](ServiceInstance.md)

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

<a id="listSecretFilesForService"></a>
# **listSecretFilesForService**
> kotlin.collections.List&lt;SecretFileWithCursor&gt; listSecretFilesForService(serviceId, cursor, limit)

List secret files

List all secret files for the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<SecretFileWithCursor> = apiInstance.listSecretFilesForService(serviceId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#listSecretFilesForService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#listSecretFilesForService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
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

<a id="listServices"></a>
# **listServices**
> kotlin.collections.List&lt;ServiceWithCursor&gt; listServices(name, type, environmentId, env, region, suspended, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, includePreviews, cursor, limit)

List services

List services matching the provided filters. If no filters are provided, returns all services you have permissions to view. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by name
val type : kotlin.collections.List<ServiceType> =  // kotlin.collections.List<ServiceType> | Filter for types of services
val environmentId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for resources that belong to an environment
val env : kotlin.collections.List<ServiceRuntime> =  // kotlin.collections.List<ServiceRuntime> | Filter for environments (runtimes) of services (deprecated; use `runtime` instead)
val region : kotlin.collections.List<Region> =  // kotlin.collections.List<Region> | Filter by resource region
val suspended : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter resources based on whether they're suspended or not suspended
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created after a certain time (specified as an ISO 8601 timestamp)
val updatedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated before a certain time (specified as an ISO 8601 timestamp)
val updatedAfter : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated after a certain time (specified as an ISO 8601 timestamp)
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val includePreviews : kotlin.Boolean = true // kotlin.Boolean | Include previews in the response
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<ServiceWithCursor> = apiInstance.listServices(name, type, environmentId, env, region, suspended, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, includePreviews, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#listServices")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#listServices")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by name | [optional] |
| **type** | [**kotlin.collections.List&lt;ServiceType&gt;**](ServiceType.md)| Filter for types of services | [optional] |
| **environmentId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for resources that belong to an environment | [optional] |
| **env** | [**kotlin.collections.List&lt;ServiceRuntime&gt;**](ServiceRuntime.md)| Filter for environments (runtimes) of services (deprecated; use &#x60;runtime&#x60; instead) | [optional] |
| **region** | [**kotlin.collections.List&lt;Region&gt;**](Region.md)| Filter by resource region | [optional] |
| **suspended** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter resources based on whether they&#39;re suspended or not suspended | [optional] [enum: suspended, not_suspended] |
| **createdBefore** | **java.time.OffsetDateTime**| Filter for resources created before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **createdAfter** | **java.time.OffsetDateTime**| Filter for resources created after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedBefore** | **java.time.OffsetDateTime**| Filter for resources updated before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedAfter** | **java.time.OffsetDateTime**| Filter for resources updated after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **includePreviews** | **kotlin.Boolean**| Include previews in the response | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;ServiceWithCursor&gt;**](ServiceWithCursor.md)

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

<a id="previewService"></a>
# **previewService**
> ServiceAndDeploy previewService(serviceId, previewInput)

Create service preview (image-backed)

Create a preview instance for an image-backed service. The preview uses the settings of the base service (referenced by &#x60;serviceId&#x60;), except settings overridden via provided parameters.  View all active previews from your service&#39;s Previews tab in the Render Dashboard.  Note that you can&#39;t create previews for Git-backed services using the Render API. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val previewInput : PreviewInput =  // PreviewInput | 
try {
    val result : ServiceAndDeploy = apiInstance.previewService(serviceId, previewInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#previewService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#previewService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **previewInput** | [**PreviewInput**](PreviewInput.md)|  | |

### Return type

[**ServiceAndDeploy**](ServiceAndDeploy.md)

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

<a id="purgeCache"></a>
# **purgeCache**
> purgeCache(serviceId)

Purge Web Service Cache

Trigger cache purge for the web service if caching is enabled. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    apiInstance.purgeCache(serviceId)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#purgeCache")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#purgeCache")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |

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

<a id="restartService"></a>
# **restartService**
> restartService(serviceId)

Restart service

Restart the service with the provided ID.  Not supported for cron jobs. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    apiInstance.restartService(serviceId)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#restartService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#restartService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |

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

<a id="resumeService"></a>
# **resumeService**
> resumeService(serviceId)

Resume service

Resume the service with the provided ID (if it&#39;s currently suspended). 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    apiInstance.resumeService(serviceId)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#resumeService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#resumeService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |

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

<a id="retrieveEnvVar"></a>
# **retrieveEnvVar**
> EnvVar retrieveEnvVar(serviceId, envVarKey)

Retrieve environment variable

Retrieve a particular environment variable for a particular service.  This only applies to environment variables set directly on the service, not to environment variables in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the environment variable
try {
    val result : EnvVar = apiInstance.retrieveEnvVar(serviceId, envVarKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#retrieveEnvVar")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#retrieveEnvVar")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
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

<a id="retrieveSecretFile"></a>
# **retrieveSecretFile**
> SecretFile retrieveSecretFile(serviceId, envVarKey)

Retrieve secret file

Retrieve a particular secret file for a particular service.  This only applies to secret files set directly on the service, not to secret files in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The file name of the secret file
try {
    val result : SecretFile = apiInstance.retrieveSecretFile(serviceId, envVarKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#retrieveSecretFile")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#retrieveSecretFile")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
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

<a id="retrieveService"></a>
# **retrieveService**
> Service retrieveService(serviceId)

Retrieve service

Retrieve the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    val result : Service = apiInstance.retrieveService(serviceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#retrieveService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#retrieveService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |

### Return type

[**Service**](Service.md)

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

<a id="retrieveServiceOutboundIps"></a>
# **retrieveServiceOutboundIps**
> OutboundIps retrieveServiceOutboundIps(serviceId)

Retrieve service outbound IPs

Retrieve the IP addresses the service&#39;s outbound traffic originates from.  A service uses either a dedicated IP set that applies to it, or the shared Render IPs for its region. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    val result : OutboundIps = apiInstance.retrieveServiceOutboundIps(serviceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#retrieveServiceOutboundIps")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#retrieveServiceOutboundIps")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |

### Return type

[**OutboundIps**](OutboundIps.md)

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

<a id="scaleService"></a>
# **scaleService**
> scaleService(serviceId, scaleServiceRequest)

Scale instance count

[Scale](https://render.com/docs/scaling#manual-scaling) the service with the provided ID to a fixed number of instances.  Render ignores this value as long as autoscaling is enabled for the service. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val scaleServiceRequest : ScaleServiceRequest =  // ScaleServiceRequest | 
try {
    apiInstance.scaleService(serviceId, scaleServiceRequest)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#scaleService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#scaleService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **scaleServiceRequest** | [**ScaleServiceRequest**](ScaleServiceRequest.md)|  | |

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

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="suspendService"></a>
# **suspendService**
> suspendService(serviceId)

Suspend service

Suspend the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
try {
    apiInstance.suspendService(serviceId)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#suspendService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#suspendService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |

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

<a id="updateEnvVar"></a>
# **updateEnvVar**
> EnvVar updateEnvVar(serviceId, envVarKey, addUpdateEnvVarInput)

Add or update environment variable

Add or update a particular environment variable for a particular service.  This only applies to environment variables set directly on the service, not to environment variables in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val envVarKey : kotlin.String = envVarKey_example // kotlin.String | The name of the environment variable
val addUpdateEnvVarInput : AddUpdateEnvVarInput =  // AddUpdateEnvVarInput | 
try {
    val result : EnvVar = apiInstance.updateEnvVar(serviceId, envVarKey, addUpdateEnvVarInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#updateEnvVar")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#updateEnvVar")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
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

<a id="updateEnvVarsForService"></a>
# **updateEnvVarsForService**
> kotlin.collections.List&lt;EnvVarWithCursor&gt; updateEnvVarsForService(serviceId, updateEnvVarsForServiceRequestInner)

Update environment variables

Replace all environment variables for a service with the provided list of environment variables.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val updateEnvVarsForServiceRequestInner : kotlin.collections.List<UpdateEnvVarsForServiceRequestInner> =  // kotlin.collections.List<UpdateEnvVarsForServiceRequestInner> | 
try {
    val result : kotlin.collections.List<EnvVarWithCursor> = apiInstance.updateEnvVarsForService(serviceId, updateEnvVarsForServiceRequestInner)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#updateEnvVarsForService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#updateEnvVarsForService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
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

<a id="updateSecretFilesForService"></a>
# **updateSecretFilesForService**
> kotlin.collections.List&lt;SecretFileWithCursor&gt; updateSecretFilesForService(serviceId, updateSecretFilesForServiceRequestInner)

Update secret files

Replace all secret files for a service with the provided list of secret files.  **Any of the service&#39;s existing secret files not included in this request will be deleted.**  This only applies to secret files set directly on the service, not to secret files in a linked environment group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val updateSecretFilesForServiceRequestInner : kotlin.collections.List<UpdateSecretFilesForServiceRequestInner> =  // kotlin.collections.List<UpdateSecretFilesForServiceRequestInner> | 
try {
    val result : kotlin.collections.List<SecretFileWithCursor> = apiInstance.updateSecretFilesForService(serviceId, updateSecretFilesForServiceRequestInner)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#updateSecretFilesForService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#updateSecretFilesForService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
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

<a id="updateService"></a>
# **updateService**
> Service updateService(serviceId, servicePATCH)

Update service

Update the service with the provided ID.  400 with &#x60;code: build_source_region_mismatch&#x60; if &#x60;buildSourceId&#x60; names a git-backed Build Source in a different region than the service. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = ServicesApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val servicePATCH : ServicePATCH =  // ServicePATCH | 
try {
    val result : Service = apiInstance.updateService(serviceId, servicePATCH)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ServicesApi#updateService")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ServicesApi#updateService")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **servicePATCH** | [**ServicePATCH**](ServicePATCH.md)|  | |

### Return type

[**Service**](Service.md)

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

