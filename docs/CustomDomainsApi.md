# CustomDomainsApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**createCustomDomain**](CustomDomainsApi.md#createCustomDomain) | **POST** /services/{serviceId}/custom-domains | Add custom domain |
| [**deleteCustomDomain**](CustomDomainsApi.md#deleteCustomDomain) | **DELETE** /services/{serviceId}/custom-domains/{customDomainNameOrID} | Delete custom domain |
| [**listCustomDomains**](CustomDomainsApi.md#listCustomDomains) | **GET** /services/{serviceId}/custom-domains | List custom domains |
| [**refreshCustomDomain**](CustomDomainsApi.md#refreshCustomDomain) | **POST** /services/{serviceId}/custom-domains/{customDomainNameOrID}/verify | Verify DNS configuration |
| [**retrieveCustomDomain**](CustomDomainsApi.md#retrieveCustomDomain) | **GET** /services/{serviceId}/custom-domains/{customDomainNameOrID} | Retrieve custom domain |


<a id="createCustomDomain"></a>
# **createCustomDomain**
> kotlin.collections.List&lt;CustomDomain&gt; createCustomDomain(serviceId, createCustomDomainRequest)

Add custom domain

Add a custom domain to the service with the provided ID. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = CustomDomainsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val createCustomDomainRequest : CreateCustomDomainRequest =  // CreateCustomDomainRequest | 
try {
    val result : kotlin.collections.List<CustomDomain> = apiInstance.createCustomDomain(serviceId, createCustomDomainRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CustomDomainsApi#createCustomDomain")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CustomDomainsApi#createCustomDomain")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **createCustomDomainRequest** | [**CreateCustomDomainRequest**](CreateCustomDomainRequest.md)|  | |

### Return type

[**kotlin.collections.List&lt;CustomDomain&gt;**](CustomDomain.md)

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

<a id="deleteCustomDomain"></a>
# **deleteCustomDomain**
> deleteCustomDomain(serviceId, customDomainNameOrID)

Delete custom domain

Delete a custom domain for a service given the service id and custom domain id or name. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = CustomDomainsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val customDomainNameOrID : kotlin.String = customDomainNameOrID_example // kotlin.String | The ID or name of the custom domain
try {
    apiInstance.deleteCustomDomain(serviceId, customDomainNameOrID)
} catch (e: ClientException) {
    println("4xx response calling CustomDomainsApi#deleteCustomDomain")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CustomDomainsApi#deleteCustomDomain")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **customDomainNameOrID** | **kotlin.String**| The ID or name of the custom domain | |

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

<a id="listCustomDomains"></a>
# **listCustomDomains**
> kotlin.collections.List&lt;CustomDomainWithCursor&gt; listCustomDomains(serviceId, cursor, limit, name, domainType, verificationStatus, createdBefore, createdAfter)

List custom domains

List a particular service&#39;s custom domains that match the provided filters. If no filters are provided, all custom domains for the service are returned. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = CustomDomainsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val name : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for the names of custom domain
val domainType : kotlin.String = domainType_example // kotlin.String | Filter for domain type
val verificationStatus : kotlin.String = verificationStatus_example // kotlin.String | Filter for domain verification status (`verified` or `unverified`)
val createdBefore : java.time.OffsetDateTime = 2021-06-17T08:15:30Z // java.time.OffsetDateTime | Filter for custom domains created before a certain time (specified as an ISO 8601 timestamp)
val createdAfter : java.time.OffsetDateTime = 2021-02-17T08:15:30Z // java.time.OffsetDateTime | Filter for custom domains created after a certain time (specified as an ISO 8601 timestamp)
try {
    val result : kotlin.collections.List<CustomDomainWithCursor> = apiInstance.listCustomDomains(serviceId, cursor, limit, name, domainType, verificationStatus, createdBefore, createdAfter)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CustomDomainsApi#listCustomDomains")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CustomDomainsApi#listCustomDomains")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **name** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for the names of custom domain | [optional] |
| **domainType** | **kotlin.String**| Filter for domain type | [optional] [enum: apex, subdomain] |
| **verificationStatus** | **kotlin.String**| Filter for domain verification status (&#x60;verified&#x60; or &#x60;unverified&#x60;) | [optional] [enum: verified, unverified] |
| **createdBefore** | **java.time.OffsetDateTime**| Filter for custom domains created before a certain time (specified as an ISO 8601 timestamp) | [optional] |
| **createdAfter** | **java.time.OffsetDateTime**| Filter for custom domains created after a certain time (specified as an ISO 8601 timestamp) | [optional] |

### Return type

[**kotlin.collections.List&lt;CustomDomainWithCursor&gt;**](CustomDomainWithCursor.md)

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

<a id="refreshCustomDomain"></a>
# **refreshCustomDomain**
> refreshCustomDomain(serviceId, customDomainNameOrID)

Verify DNS configuration

Verify the DNS configuration for a custom domain. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = CustomDomainsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val customDomainNameOrID : kotlin.String = customDomainNameOrID_example // kotlin.String | The ID or name of the custom domain
try {
    apiInstance.refreshCustomDomain(serviceId, customDomainNameOrID)
} catch (e: ClientException) {
    println("4xx response calling CustomDomainsApi#refreshCustomDomain")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CustomDomainsApi#refreshCustomDomain")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **customDomainNameOrID** | **kotlin.String**| The ID or name of the custom domain | |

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

<a id="retrieveCustomDomain"></a>
# **retrieveCustomDomain**
> CustomDomain retrieveCustomDomain(serviceId, customDomainNameOrID)

Retrieve custom domain

Retrieve a particular custom domain for a particular service. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = CustomDomainsApi()
val serviceId : kotlin.String = serviceId_example // kotlin.String | The ID of the service
val customDomainNameOrID : kotlin.String = customDomainNameOrID_example // kotlin.String | The ID or name of the custom domain
try {
    val result : CustomDomain = apiInstance.retrieveCustomDomain(serviceId, customDomainNameOrID)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling CustomDomainsApi#retrieveCustomDomain")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling CustomDomainsApi#retrieveCustomDomain")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **serviceId** | **kotlin.String**| The ID of the service | |
| **customDomainNameOrID** | **kotlin.String**| The ID or name of the custom domain | |

### Return type

[**CustomDomain**](CustomDomain.md)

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

