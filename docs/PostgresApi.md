# PostgresApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createPostgres**](PostgresApi.md#createPostgres) | **POST** /postgres | Create Postgres instance |
| [**createPostgresExport**](PostgresApi.md#createPostgresExport) | **POST** /postgres/{postgresId}/export | Create Postgres export |
| [**createPostgresUser**](PostgresApi.md#createPostgresUser) | **POST** /postgres/{postgresId}/credentials | Create PostgreSQL User |
| [**deletePostgres**](PostgresApi.md#deletePostgres) | **DELETE** /postgres/{postgresId} | Delete Postgres instance |
| [**deletePostgresUser**](PostgresApi.md#deletePostgresUser) | **DELETE** /postgres/{postgresId}/credentials/{username} | Delete PostgreSQL User |
| [**failoverPostgres**](PostgresApi.md#failoverPostgres) | **POST** /postgres/{postgresId}/failover | Failover Postgres instance |
| [**listPostgres**](PostgresApi.md#listPostgres) | **GET** /postgres | List Postgres instances |
| [**listPostgresExport**](PostgresApi.md#listPostgresExport) | **GET** /postgres/{postgresId}/export | List Postgres exports |
| [**listPostgresProcesses**](PostgresApi.md#listPostgresProcesses) | **GET** /postgres/{postgresId}/query/processes | List live queries |
| [**listPostgresSizes**](PostgresApi.md#listPostgresSizes) | **GET** /postgres/{postgresId}/query/sizes | List database, table, and index sizes |
| [**listPostgresTableScans**](PostgresApi.md#listPostgresTableScans) | **GET** /postgres/{postgresId}/query/table-scans | List table scans |
| [**listPostgresTopQueries**](PostgresApi.md#listPostgresTopQueries) | **GET** /postgres/{postgresId}/query/top-queries | List top queries |
| [**listPostgresUsers**](PostgresApi.md#listPostgresUsers) | **GET** /postgres/{postgresId}/credentials | List PostgreSQL Users |
| [**recoverPostgres**](PostgresApi.md#recoverPostgres) | **POST** /postgres/{postgresId}/recovery | Trigger point-in-time recovery |
| [**restartPostgres**](PostgresApi.md#restartPostgres) | **POST** /postgres/{postgresId}/restart | Restart Postgres instance |
| [**resumePostgres**](PostgresApi.md#resumePostgres) | **POST** /postgres/{postgresId}/resume | Resume Postgres instance |
| [**retrievePostgres**](PostgresApi.md#retrievePostgres) | **GET** /postgres/{postgresId} | Retrieve Postgres instance |
| [**retrievePostgresConnectionInfo**](PostgresApi.md#retrievePostgresConnectionInfo) | **GET** /postgres/{postgresId}/connection-info | Retrieve Postgres connection info |
| [**retrievePostgresRecoveryInfo**](PostgresApi.md#retrievePostgresRecoveryInfo) | **GET** /postgres/{postgresId}/recovery | Retrieve point-in-time recovery status |
| [**suspendPostgres**](PostgresApi.md#suspendPostgres) | **POST** /postgres/{postgresId}/suspend | Suspend Postgres instance |
| [**updatePostgres**](PostgresApi.md#updatePostgres) | **PATCH** /postgres/{postgresId} | Update Postgres instance |


<a id="createPostgres"></a>
# **createPostgres**
> PostgresDetail createPostgres(postgresPOSTInput)

Create Postgres instance

Create a new Postgres instance. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresPOSTInput : PostgresPOSTInput =  // PostgresPOSTInput | 
try {
    val result : PostgresDetail = apiInstance.createPostgres(postgresPOSTInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#createPostgres")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#createPostgres")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresPOSTInput** | [**PostgresPOSTInput**](PostgresPOSTInput.md)|  | |

### Return type

[**PostgresDetail**](PostgresDetail.md)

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

<a id="createPostgresExport"></a>
# **createPostgresExport**
> createPostgresExport(postgresId)

Create Postgres export

Create an [export](https://render.com/docs/postgresql-backups#logical-backups) of a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    apiInstance.createPostgresExport(postgresId)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#createPostgresExport")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#createPostgresExport")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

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

<a id="createPostgresUser"></a>
# **createPostgresUser**
> kotlin.Any createPostgresUser(postgresId, createPostgresUserRequest)

Create PostgreSQL User

Create a new PostgreSQL user for the Render Postgres instance with the provided ID. This becomes the database&#39;s new \&quot;default\&quot; user. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
val createPostgresUserRequest : CreatePostgresUserRequest =  // CreatePostgresUserRequest | 
try {
    val result : kotlin.Any = apiInstance.createPostgresUser(postgresId, createPostgresUserRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#createPostgresUser")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#createPostgresUser")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |
| **createPostgresUserRequest** | [**CreatePostgresUserRequest**](CreatePostgresUserRequest.md)|  | |

### Return type

[**kotlin.Any**](kotlin.Any.md)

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

<a id="deletePostgres"></a>
# **deletePostgres**
> deletePostgres(postgresId)

Delete Postgres instance

Delete a Postgres instance by ID. This operation is irreversible, and all data will be lost. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    apiInstance.deletePostgres(postgresId)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#deletePostgres")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#deletePostgres")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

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

<a id="deletePostgresUser"></a>
# **deletePostgresUser**
> deletePostgresUser(postgresId, username)

Delete PostgreSQL User

Delete a PostgreSQL user from the Render Postgres instance with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
val username : kotlin.String = username_example // kotlin.String | 
try {
    apiInstance.deletePostgresUser(postgresId, username)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#deletePostgresUser")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#deletePostgresUser")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |
| **username** | **kotlin.String**|  | |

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

<a id="failoverPostgres"></a>
# **failoverPostgres**
> failoverPostgres(postgresId)

Failover Postgres instance

Failover a [highly available Postgres](https://render.com/docs/postgresql-high-availability) instance. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    apiInstance.failoverPostgres(postgresId)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#failoverPostgres")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#failoverPostgres")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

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

<a id="listPostgres"></a>
# **listPostgres**
> kotlin.collections.List&lt;PostgresWithCursor&gt; listPostgres(name, region, suspended, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, environmentId, includeReplicas, cursor, limit)

List Postgres instances

List Postgres instances matching the provided filters. If no filters are provided, all Postgres instances are returned. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter by name
val region : kotlin.collections.List<Region> =  // kotlin.collections.List<Region> | Filter by resource region
val suspended : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter resources based on whether they're suspended or not suspended
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources created after a certain time (specified as an ISO 8601 timestamp)
val updatedBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated before a certain time (specified as an ISO 8601 timestamp)
val updatedAfter : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources updated after a certain time (specified as an ISO 8601 timestamp)
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
val environmentId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for resources that belong to an environment
val includeReplicas : kotlin.Boolean = true // kotlin.Boolean | Include replicas in the response
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<PostgresWithCursor> = apiInstance.listPostgres(name, region, suspended, createdBefore, createdAfter, updatedBefore, updatedAfter, ownerId, environmentId, includeReplicas, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#listPostgres")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#listPostgres")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter by name | [optional] |
| **region** | [**kotlin.collections.List&lt;Region&gt;**](Region.md)| Filter by resource region | [optional] |
| **suspended** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter resources based on whether they&#39;re suspended or not suspended | [optional] [enum: suspended, not_suspended] |
| **createdBefore** | **java.time.OffsetDateTime**| Filter for resources created before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **createdAfter** | **java.time.OffsetDateTime**| Filter for resources created after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedBefore** | **java.time.OffsetDateTime**| Filter for resources updated before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **updatedAfter** | **java.time.OffsetDateTime**| Filter for resources updated after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |
| **environmentId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for resources that belong to an environment | [optional] |
| **includeReplicas** | **kotlin.Boolean**| Include replicas in the response | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;PostgresWithCursor&gt;**](PostgresWithCursor.md)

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

<a id="listPostgresExport"></a>
# **listPostgresExport**
> kotlin.collections.List&lt;ListPostgresExport200ResponseInner&gt; listPostgresExport(postgresId)

List Postgres exports

List [exports](https://render.com/docs/postgresql-backups#logical-backups) for a Postgres instance by ID. Returns a URL to download the export. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    val result : kotlin.collections.List<ListPostgresExport200ResponseInner> = apiInstance.listPostgresExport(postgresId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#listPostgresExport")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#listPostgresExport")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

### Return type

[**kotlin.collections.List&lt;ListPostgresExport200ResponseInner&gt;**](ListPostgresExport200ResponseInner.md)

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

<a id="listPostgresProcesses"></a>
# **listPostgresProcesses**
> ListPostgresProcesses200Response listPostgresProcesses(postgresId)

List live queries

List currently running queries (from &#x60;pg_stat_activity&#x60;) on a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    val result : ListPostgresProcesses200Response = apiInstance.listPostgresProcesses(postgresId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#listPostgresProcesses")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#listPostgresProcesses")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

### Return type

[**ListPostgresProcesses200Response**](ListPostgresProcesses200Response.md)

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

<a id="listPostgresSizes"></a>
# **listPostgresSizes**
> ListPostgresSizes200Response listPostgresSizes(postgresId)

List database, table, and index sizes

List the sizes of databases, tables, and indexes on a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    val result : ListPostgresSizes200Response = apiInstance.listPostgresSizes(postgresId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#listPostgresSizes")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#listPostgresSizes")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

### Return type

[**ListPostgresSizes200Response**](ListPostgresSizes200Response.md)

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

<a id="listPostgresTableScans"></a>
# **listPostgresTableScans**
> ListPostgresTableScans200Response listPostgresTableScans(postgresId)

List table scans

List the number of sequential scans performed against each table on a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    val result : ListPostgresTableScans200Response = apiInstance.listPostgresTableScans(postgresId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#listPostgresTableScans")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#listPostgresTableScans")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

### Return type

[**ListPostgresTableScans200Response**](ListPostgresTableScans200Response.md)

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

<a id="listPostgresTopQueries"></a>
# **listPostgresTopQueries**
> ListPostgresTopQueries200Response listPostgresTopQueries(postgresId)

List top queries

List the top 50 queries by total execution time (from &#x60;pg_stat_statements&#x60;) on a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    val result : ListPostgresTopQueries200Response = apiInstance.listPostgresTopQueries(postgresId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#listPostgresTopQueries")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#listPostgresTopQueries")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

### Return type

[**ListPostgresTopQueries200Response**](ListPostgresTopQueries200Response.md)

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

<a id="listPostgresUsers"></a>
# **listPostgresUsers**
> kotlin.collections.List&lt;ListPostgresUsers200ResponseInner&gt; listPostgresUsers(postgresId)

List PostgreSQL Users

List PostgreSQL users for the Render Postgres instance with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    val result : kotlin.collections.List<ListPostgresUsers200ResponseInner> = apiInstance.listPostgresUsers(postgresId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#listPostgresUsers")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#listPostgresUsers")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

### Return type

[**kotlin.collections.List&lt;ListPostgresUsers200ResponseInner&gt;**](ListPostgresUsers200ResponseInner.md)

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

<a id="recoverPostgres"></a>
# **recoverPostgres**
> PostgresDetail recoverPostgres(postgresId, recoverPostgresRequest)

Trigger point-in-time recovery

Trigger [point-in-time recovery](https://render.com/docs/postgresql-backups) on the Postgres instance with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
val recoverPostgresRequest : RecoverPostgresRequest =  // RecoverPostgresRequest | 
try {
    val result : PostgresDetail = apiInstance.recoverPostgres(postgresId, recoverPostgresRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#recoverPostgres")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#recoverPostgres")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |
| **recoverPostgresRequest** | [**RecoverPostgresRequest**](RecoverPostgresRequest.md)|  | |

### Return type

[**PostgresDetail**](PostgresDetail.md)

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

<a id="restartPostgres"></a>
# **restartPostgres**
> restartPostgres(postgresId)

Restart Postgres instance

Restart a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    apiInstance.restartPostgres(postgresId)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#restartPostgres")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#restartPostgres")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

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

<a id="resumePostgres"></a>
# **resumePostgres**
> resumePostgres(postgresId)

Resume Postgres instance

Resume a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    apiInstance.resumePostgres(postgresId)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#resumePostgres")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#resumePostgres")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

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

<a id="retrievePostgres"></a>
# **retrievePostgres**
> PostgresDetail retrievePostgres(postgresId)

Retrieve Postgres instance

Retrieve a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    val result : PostgresDetail = apiInstance.retrievePostgres(postgresId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#retrievePostgres")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#retrievePostgres")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

### Return type

[**PostgresDetail**](PostgresDetail.md)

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

<a id="retrievePostgresConnectionInfo"></a>
# **retrievePostgresConnectionInfo**
> PostgresConnectionInfo retrievePostgresConnectionInfo(postgresId)

Retrieve Postgres connection info

Retrieve connection info for a Postgres instance by ID. Connection info includes sensitive information. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    val result : PostgresConnectionInfo = apiInstance.retrievePostgresConnectionInfo(postgresId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#retrievePostgresConnectionInfo")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#retrievePostgresConnectionInfo")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

### Return type

[**PostgresConnectionInfo**](PostgresConnectionInfo.md)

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

<a id="retrievePostgresRecoveryInfo"></a>
# **retrievePostgresRecoveryInfo**
> RetrievePostgresRecoveryInfo200Response retrievePostgresRecoveryInfo(postgresId)

Retrieve point-in-time recovery status

Retrieve information on the availability of Postgres point-in-time recovery for a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    val result : RetrievePostgresRecoveryInfo200Response = apiInstance.retrievePostgresRecoveryInfo(postgresId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#retrievePostgresRecoveryInfo")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#retrievePostgresRecoveryInfo")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

### Return type

[**RetrievePostgresRecoveryInfo200Response**](RetrievePostgresRecoveryInfo200Response.md)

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

<a id="suspendPostgres"></a>
# **suspendPostgres**
> suspendPostgres(postgresId)

Suspend Postgres instance

Suspend a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
try {
    apiInstance.suspendPostgres(postgresId)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#suspendPostgres")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#suspendPostgres")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |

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

<a id="updatePostgres"></a>
# **updatePostgres**
> PostgresDetail updatePostgres(postgresId, postgresPATCHInput)

Update Postgres instance

Update a Postgres instance by ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = PostgresApi()
val postgresId : kotlin.String = postgresId_example // kotlin.String | 
val postgresPATCHInput : PostgresPATCHInput =  // PostgresPATCHInput | 
try {
    val result : PostgresDetail = apiInstance.updatePostgres(postgresId, postgresPATCHInput)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PostgresApi#updatePostgres")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PostgresApi#updatePostgres")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **postgresId** | **kotlin.String**|  | |
| **postgresPATCHInput** | [**PostgresPATCHInput**](PostgresPATCHInput.md)|  | |

### Return type

[**PostgresDetail**](PostgresDetail.md)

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

