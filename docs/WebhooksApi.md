# WebhooksApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createWebhook**](WebhooksApi.md#createWebhook) | **POST** /webhooks | Create a webhook |
| [**deleteWebhook**](WebhooksApi.md#deleteWebhook) | **DELETE** /webhooks/{webhookId} | Delete a webhook |
| [**listWebhookEvents**](WebhooksApi.md#listWebhookEvents) | **GET** /webhooks/{webhookId}/events | List webhook events |
| [**listWebhooks**](WebhooksApi.md#listWebhooks) | **GET** /webhooks | List webhooks |
| [**retrieveWebhook**](WebhooksApi.md#retrieveWebhook) | **GET** /webhooks/{webhookId} | Retrieve a webhook |
| [**updateWebhook**](WebhooksApi.md#updateWebhook) | **PATCH** /webhooks/{webhookId} | Update a webhook |


<a id="createWebhook"></a>
# **createWebhook**
> CreateWebhook201Response createWebhook(createWebhookRequest)

Create a webhook

Create a new webhook. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WebhooksApi()
val createWebhookRequest : CreateWebhookRequest =  // CreateWebhookRequest | 
try {
    val result : CreateWebhook201Response = apiInstance.createWebhook(createWebhookRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#createWebhook")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#createWebhook")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createWebhookRequest** | [**CreateWebhookRequest**](CreateWebhookRequest.md)|  | |

### Return type

[**CreateWebhook201Response**](CreateWebhook201Response.md)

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

<a id="deleteWebhook"></a>
# **deleteWebhook**
> deleteWebhook(webhookId)

Delete a webhook

Delete the webhook with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WebhooksApi()
val webhookId : kotlin.String = whk-d04m9b1r0fns73ckp94f // kotlin.String | Unique identifier for the webhook
try {
    apiInstance.deleteWebhook(webhookId)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#deleteWebhook")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#deleteWebhook")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookId** | **kotlin.String**| Unique identifier for the webhook | |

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

<a id="listWebhookEvents"></a>
# **listWebhookEvents**
> kotlin.collections.List&lt;WebhookEventWithCursor&gt; listWebhookEvents(webhookId, sentBefore, sentAfter, limit, cursor)

List webhook events

Retrieve a list of events that have been sent to this webhook, with optional filtering by timestamp. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WebhooksApi()
val webhookId : kotlin.String = whk-d04m9b1r0fns73ckp94f // kotlin.String | Unique identifier for the webhook
val sentBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter events sent before this time (specified as an ISO 8601 timestamp)
val sentAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for resources sent after a certain time (specified as an ISO 8601 timestamp)
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<WebhookEventWithCursor> = apiInstance.listWebhookEvents(webhookId, sentBefore, sentAfter, limit, cursor)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#listWebhookEvents")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#listWebhookEvents")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookId** | **kotlin.String**| Unique identifier for the webhook | |
| **sentBefore** | **java.time.OffsetDateTime**| Filter events sent before this time (specified as an ISO 8601 timestamp) | [optional] |
| **sentAfter** | **java.time.OffsetDateTime**| Filter for resources sent after a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;WebhookEventWithCursor&gt;**](WebhookEventWithCursor.md)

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

<a id="listWebhooks"></a>
# **listWebhooks**
> kotlin.collections.List&lt;WebhookWithCursor&gt; listWebhooks(cursor, limit, ownerId)

List webhooks

List webhooks

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WebhooksApi()
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val ownerId : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | The ID of the workspaces to return resources for
try {
    val result : kotlin.collections.List<WebhookWithCursor> = apiInstance.listWebhooks(cursor, limit, ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#listWebhooks")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#listWebhooks")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **ownerId** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| The ID of the workspaces to return resources for | [optional] |

### Return type

[**kotlin.collections.List&lt;WebhookWithCursor&gt;**](WebhookWithCursor.md)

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

<a id="retrieveWebhook"></a>
# **retrieveWebhook**
> CreateWebhook201Response retrieveWebhook(webhookId)

Retrieve a webhook

Retrieve the webhook with the provided ID

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WebhooksApi()
val webhookId : kotlin.String = whk-d04m9b1r0fns73ckp94f // kotlin.String | Unique identifier for the webhook
try {
    val result : CreateWebhook201Response = apiInstance.retrieveWebhook(webhookId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#retrieveWebhook")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#retrieveWebhook")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookId** | **kotlin.String**| Unique identifier for the webhook | |

### Return type

[**CreateWebhook201Response**](CreateWebhook201Response.md)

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

<a id="updateWebhook"></a>
# **updateWebhook**
> CreateWebhook201Response updateWebhook(webhookId, updateWebhookRequest)

Update a webhook

Update the webhook with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = WebhooksApi()
val webhookId : kotlin.String = whk-d04m9b1r0fns73ckp94f // kotlin.String | Unique identifier for the webhook
val updateWebhookRequest : UpdateWebhookRequest =  // UpdateWebhookRequest | 
try {
    val result : CreateWebhook201Response = apiInstance.updateWebhook(webhookId, updateWebhookRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WebhooksApi#updateWebhook")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WebhooksApi#updateWebhook")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookId** | **kotlin.String**| Unique identifier for the webhook | |
| **updateWebhookRequest** | [**UpdateWebhookRequest**](UpdateWebhookRequest.md)|  | |

### Return type

[**CreateWebhook201Response**](CreateWebhook201Response.md)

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

