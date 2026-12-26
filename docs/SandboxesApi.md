# SandboxesApi

All URIs are relative to *https://api.render.com/v1*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**connectSandboxFiles**](SandboxesApi.md#connectSandboxFiles) | **POST** /sandboxes/{sandboxId}/files/{operation}/token | Mint a connect token for a sandbox file transfer |
| [**connectSandboxRun**](SandboxesApi.md#connectSandboxRun) | **POST** /sandboxes/{sandboxId}/runs/{operation}/token | Create a connect token for a sandbox run |
| [**createSandbox**](SandboxesApi.md#createSandbox) | **POST** /sandboxes | Create sandbox |
| [**createSandboxBuild**](SandboxesApi.md#createSandboxBuild) | **POST** /sandbox-groups/{sandboxGroupId}/builds | Create sandbox build |
| [**createSandboxGroup**](SandboxesApi.md#createSandboxGroup) | **POST** /sandbox-groups | Create sandbox group |
| [**createSandboxGroupCredential**](SandboxesApi.md#createSandboxGroupCredential) | **POST** /sandbox-groups/{sandboxGroupId}/credentials | Create sandbox group credential |
| [**createSandboxSnapshot**](SandboxesApi.md#createSandboxSnapshot) | **POST** /sandboxes/{sandboxId}/snapshots | Create sandbox snapshot |
| [**deleteSandboxBuild**](SandboxesApi.md#deleteSandboxBuild) | **DELETE** /sandbox-groups/{sandboxGroupId}/builds/{buildId} | Delete sandbox build |
| [**deleteSandboxGroupCredential**](SandboxesApi.md#deleteSandboxGroupCredential) | **DELETE** /sandbox-groups/{sandboxGroupId}/credentials/{credentialId} | Delete sandbox group credential |
| [**deleteSandboxSnapshot**](SandboxesApi.md#deleteSandboxSnapshot) | **DELETE** /sandbox-groups/{sandboxGroupId}/snapshots/{snapshotId} | Delete sandbox snapshot |
| [**exposeSandboxPort**](SandboxesApi.md#exposeSandboxPort) | **PUT** /sandboxes/{sandboxId}/ports/{port} | Expose a sandbox port |
| [**hideSandboxPort**](SandboxesApi.md#hideSandboxPort) | **DELETE** /sandboxes/{sandboxId}/ports/{port} | Hide a sandbox port |
| [**listSandboxBuilds**](SandboxesApi.md#listSandboxBuilds) | **GET** /sandbox-groups/{sandboxGroupId}/builds | List sandbox builds |
| [**listSandboxExecutions**](SandboxesApi.md#listSandboxExecutions) | **GET** /sandboxes/{sandboxId}/execs | List executions |
| [**listSandboxGroupCredentialVersions**](SandboxesApi.md#listSandboxGroupCredentialVersions) | **GET** /sandbox-groups/{sandboxGroupId}/credentials/{credentialId}/versions | List sandbox credential versions |
| [**listSandboxGroupCredentials**](SandboxesApi.md#listSandboxGroupCredentials) | **GET** /sandbox-groups/{sandboxGroupId}/credentials | List sandbox group credentials |
| [**listSandboxGroups**](SandboxesApi.md#listSandboxGroups) | **GET** /sandbox-groups | List sandbox groups |
| [**listSandboxPorts**](SandboxesApi.md#listSandboxPorts) | **GET** /sandboxes/{sandboxId}/ports | List exposed sandbox ports |
| [**listSandboxSnapshots**](SandboxesApi.md#listSandboxSnapshots) | **GET** /sandbox-groups/{sandboxGroupId}/snapshots | List sandbox snapshots |
| [**listSandboxes**](SandboxesApi.md#listSandboxes) | **GET** /sandboxes | List sandboxes |
| [**restoreSandboxGroupCredential**](SandboxesApi.md#restoreSandboxGroupCredential) | **POST** /sandbox-groups/{sandboxGroupId}/credentials/{credentialId}/restore | Restore sandbox credential configuration |
| [**retrieveSandbox**](SandboxesApi.md#retrieveSandbox) | **GET** /sandboxes/{sandboxId} | Retrieve sandbox |
| [**retrieveSandboxBuild**](SandboxesApi.md#retrieveSandboxBuild) | **GET** /sandbox-groups/{sandboxGroupId}/builds/{buildId} | Retrieve sandbox build |
| [**retrieveSandboxExecution**](SandboxesApi.md#retrieveSandboxExecution) | **GET** /sandboxes/{sandboxId}/execs/{execId} | Retrieve execution |
| [**retrieveSandboxGroup**](SandboxesApi.md#retrieveSandboxGroup) | **GET** /sandbox-groups/{sandboxGroupId} | Retrieve sandbox group |
| [**retrieveSandboxGroupCredential**](SandboxesApi.md#retrieveSandboxGroupCredential) | **GET** /sandbox-groups/{sandboxGroupId}/credentials/{credentialId} | Retrieve sandbox group credential |
| [**retrieveSandboxPort**](SandboxesApi.md#retrieveSandboxPort) | **GET** /sandboxes/{sandboxId}/ports/{port} | Retrieve an exposed sandbox port |
| [**retrieveSandboxSnapshot**](SandboxesApi.md#retrieveSandboxSnapshot) | **GET** /sandbox-groups/{sandboxGroupId}/snapshots/{snapshotId} | Retrieve sandbox snapshot |
| [**stopSandboxExecution**](SandboxesApi.md#stopSandboxExecution) | **POST** /sandboxes/{sandboxId}/execs/{execId}/stop | Stop execution |
| [**suspendSandbox**](SandboxesApi.md#suspendSandbox) | **POST** /sandboxes/{sandboxId}/suspend | Suspend sandbox |
| [**terminateSandbox**](SandboxesApi.md#terminateSandbox) | **POST** /sandboxes/{sandboxId}/terminate | Terminate sandbox |
| [**updateSandboxGroup**](SandboxesApi.md#updateSandboxGroup) | **PATCH** /sandbox-groups/{sandboxGroupId} | Update sandbox group |
| [**updateSandboxGroupCredential**](SandboxesApi.md#updateSandboxGroupCredential) | **PATCH** /sandbox-groups/{sandboxGroupId}/credentials/{credentialId} | Update sandbox group credential |


<a id="connectSandboxFiles"></a>
# **connectSandboxFiles**
> ConnectSandboxRun201Response connectSandboxFiles(sandboxId, operation, path, ownerId)

Mint a connect token for a sandbox file transfer

Create a short-lived connect token for a file upload or download. Transfer the file directly to or from the URL in the response, using the token as the bearer token. The token authorizes only the specified sandbox, operation, and path. Its expiration time is returned in &#x60;expiresAt&#x60;.  Use &#x60;application/octet-stream&#x60; for a single file or &#x60;application/x-tar&#x60; for a directory archive. For gzip compression, also set &#x60;Content-Encoding: gzip&#x60;. Directory downloads return &#x60;application/x-tar&#x60; with &#x60;Content-Encoding: gzip&#x60;. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val operation : kotlin.String = operation_example // kotlin.String | The file transfer operation to authorize. Use `upload` to send a file or tar archive with HTTP PUT, or `download` to retrieve a file or directory archive with HTTP GET.
val path : kotlin.String = path_example // kotlin.String | The file or directory path the token authorizes. For archive uploads, this is the directory to extract into. For downloads, it is the file or directory to retrieve.  Relative paths are resolved from the image's `WORKDIR`, or the home directory if no `WORKDIR` is set. Use `.` for that working directory. Absolute paths are resolved from the sandbox filesystem root. 
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    val result : ConnectSandboxRun201Response = apiInstance.connectSandboxFiles(sandboxId, operation, path, ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#connectSandboxFiles")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#connectSandboxFiles")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **operation** | **kotlin.String**| The file transfer operation to authorize. Use &#x60;upload&#x60; to send a file or tar archive with HTTP PUT, or &#x60;download&#x60; to retrieve a file or directory archive with HTTP GET. | [enum: upload, download] |
| **path** | **kotlin.String**| The file or directory path the token authorizes. For archive uploads, this is the directory to extract into. For downloads, it is the file or directory to retrieve.  Relative paths are resolved from the image&#39;s &#x60;WORKDIR&#x60;, or the home directory if no &#x60;WORKDIR&#x60; is set. Use &#x60;.&#x60; for that working directory. Absolute paths are resolved from the sandbox filesystem root.  | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

### Return type

[**ConnectSandboxRun201Response**](ConnectSandboxRun201Response.md)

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

<a id="connectSandboxRun"></a>
# **connectSandboxRun**
> ConnectSandboxRun201Response connectSandboxRun(sandboxId, operation, ownerId)

Create a connect token for a sandbox run

Create a short-lived connect token for a command run in this sandbox. Send the command to the URL in the response, using the token as the bearer token. The token authorizes only the requested operation. A &#x60;session&#x60; opens a WebSocket at &#x60;uri&#x60;, using the &#x60;wss&#x60; scheme, with the &#x60;render.sandbox-exec.v1&#x60; subprotocol. While the connection is open, the caller can write to the command&#39;s stdin, close stdin, and send it signals. If the connection closes, the command keeps running, as other runs do: its later output is dropped and its stdin closes immediately. Send it a signal before closing, or stop the execution, to end it. A sandbox that started before sessions were available answers the upgrade with 501; recreate it to use sessions. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val operation : kotlin.String = operation_example // kotlin.String | The command run operation to authorize. Use `sync` for a buffered response, `stream` for server-sent events, or `session` for a WebSocket that also carries the command's stdin. 
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    val result : ConnectSandboxRun201Response = apiInstance.connectSandboxRun(sandboxId, operation, ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#connectSandboxRun")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#connectSandboxRun")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **operation** | **kotlin.String**| The command run operation to authorize. Use &#x60;sync&#x60; for a buffered response, &#x60;stream&#x60; for server-sent events, or &#x60;session&#x60; for a WebSocket that also carries the command&#39;s stdin.  | [enum: sync, stream, session] |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

### Return type

[**ConnectSandboxRun201Response**](ConnectSandboxRun201Response.md)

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

<a id="createSandbox"></a>
# **createSandbox**
> CreateSandbox201Response createSandbox(createSandboxRequest)

Create sandbox

Create a sandbox and return its initial state. The sandbox might still be starting when the response is returned. To use a saved snapshot or custom image, provide &#x60;snapshotId&#x60;, &#x60;snapshotName&#x60;, &#x60;buildId&#x60;, or &#x60;buildName&#x60;. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val createSandboxRequest : CreateSandboxRequest = {"ownerId":"tea-cph1rs3idesc73a2b2mg","networkPolicy":{"type":"deny-all"},"plan":"standard","timeoutSeconds":7200,"idleTimeoutSeconds":900} // CreateSandboxRequest | 
try {
    val result : CreateSandbox201Response = apiInstance.createSandbox(createSandboxRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#createSandbox")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#createSandbox")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createSandboxRequest** | [**CreateSandboxRequest**](CreateSandboxRequest.md)|  | |

### Return type

[**CreateSandbox201Response**](CreateSandbox201Response.md)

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

<a id="createSandboxBuild"></a>
# **createSandboxBuild**
> CreateSandboxBuild201Response createSandboxBuild(sandboxGroupId, createSandboxBuildRequest)

Create sandbox build

Start converting an OCI container image into an image that sandboxes can use. New builds run asynchronously. Retrieve the build until its status is &#x60;succeeded&#x60; or &#x60;failed&#x60;. After it succeeds, provide its ID as &#x60;buildId&#x60; when creating a sandbox.  Render preserves the source image&#39;s package repository configuration. If sandboxes created from a custom Debian or Ubuntu image will run &#x60;apt-get&#x60; under an &#x60;allow-list&#x60; network policy (which permits only HTTPS egress), configure &#x60;https://&#x60; apt sources in the source image.  If the group already has a pending, running, or succeeded build for the same name and image digest, Render returns that build. Retrying a failed build starts a new build. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val createSandboxBuildRequest : CreateSandboxBuildRequest =  // CreateSandboxBuildRequest | 
try {
    val result : CreateSandboxBuild201Response = apiInstance.createSandboxBuild(sandboxGroupId, createSandboxBuildRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#createSandboxBuild")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#createSandboxBuild")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **createSandboxBuildRequest** | [**CreateSandboxBuildRequest**](CreateSandboxBuildRequest.md)|  | |

### Return type

[**CreateSandboxBuild201Response**](CreateSandboxBuild201Response.md)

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

<a id="createSandboxGroup"></a>
# **createSandboxGroup**
> CreateSandboxGroup201Response createSandboxGroup(createSandboxGroupRequest)

Create sandbox group

Create a sandbox group. The first group created outside an environment becomes the workspace&#39;s default.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val createSandboxGroupRequest : CreateSandboxGroupRequest = {"ownerId":"tea-cph1rs3idesc73a2b2mg","name":"CI agents"} // CreateSandboxGroupRequest | 
try {
    val result : CreateSandboxGroup201Response = apiInstance.createSandboxGroup(createSandboxGroupRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#createSandboxGroup")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#createSandboxGroup")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **createSandboxGroupRequest** | [**CreateSandboxGroupRequest**](CreateSandboxGroupRequest.md)|  | |

### Return type

[**CreateSandboxGroup201Response**](CreateSandboxGroup201Response.md)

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

<a id="createSandboxGroupCredential"></a>
# **createSandboxGroupCredential**
> ListSandboxGroupCredentials200ResponseInner createSandboxGroupCredential(sandboxGroupId, createSandboxGroupCredentialRequest)

Create sandbox group credential

Configure a credential for injection into matching outbound HTTPS requests from sandboxes in this group. You assign the credential ID.  Each group supports up to 25 credentials. Current credential settings and secret values have a combined serialized size limit of 200 KiB (204800 bytes). Render retains the current configuration and three distinct prior configurations per credential, with a total storage limit of 1 MiB including version metadata.  The response confirms the configuration was saved. It does not confirm that credential injection is active for a particular sandbox. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val createSandboxGroupCredentialRequest : CreateSandboxGroupCredentialRequest =  // CreateSandboxGroupCredentialRequest | 
try {
    val result : ListSandboxGroupCredentials200ResponseInner = apiInstance.createSandboxGroupCredential(sandboxGroupId, createSandboxGroupCredentialRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#createSandboxGroupCredential")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#createSandboxGroupCredential")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **createSandboxGroupCredentialRequest** | [**CreateSandboxGroupCredentialRequest**](CreateSandboxGroupCredentialRequest.md)|  | |

### Return type

[**ListSandboxGroupCredentials200ResponseInner**](ListSandboxGroupCredentials200ResponseInner.md)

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

<a id="createSandboxSnapshot"></a>
# **createSandboxSnapshot**
> CreateSandboxSnapshot202Response createSandboxSnapshot(sandboxId, ownerId, createSandboxSnapshotRequest)

Create sandbox snapshot

Capture a snapshot of a running sandbox. Returns HTTP 202 with the snapshot in &#x60;creating&#x60; status. Retrieve the snapshot until its status is &#x60;available&#x60; or &#x60;failed&#x60;. The sandbox continues running, with a brief pause when capturing a runtime snapshot. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
val createSandboxSnapshotRequest : CreateSandboxSnapshotRequest =  // CreateSandboxSnapshotRequest | 
try {
    val result : CreateSandboxSnapshot202Response = apiInstance.createSandboxSnapshot(sandboxId, ownerId, createSandboxSnapshotRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#createSandboxSnapshot")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#createSandboxSnapshot")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |
| **createSandboxSnapshotRequest** | [**CreateSandboxSnapshotRequest**](CreateSandboxSnapshotRequest.md)|  | [optional] |

### Return type

[**CreateSandboxSnapshot202Response**](CreateSandboxSnapshot202Response.md)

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

<a id="deleteSandboxBuild"></a>
# **deleteSandboxBuild**
> deleteSandboxBuild(sandboxGroupId, buildId)

Delete sandbox build

Delete a build of a sandbox image. The build no longer appears in lists and cannot be retrieved or used to create sandboxes, including by image name. Repeated requests to delete the build return HTTP 204. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val buildId : kotlin.String = sbb-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox build.
try {
    apiInstance.deleteSandboxBuild(sandboxGroupId, buildId)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#deleteSandboxBuild")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#deleteSandboxBuild")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **buildId** | **kotlin.String**| The ID of the sandbox build. | |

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

<a id="deleteSandboxGroupCredential"></a>
# **deleteSandboxGroupCredential**
> deleteSandboxGroupCredential(sandboxGroupId, credentialId)

Delete sandbox group credential

Delete a credential from the sandbox group. Requires an admin. Repeated delete requests are accepted, including if the credential is already absent. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val credentialId : kotlin.String = my-inference-key // kotlin.String | The ID of the credential. Must be unique within this sandbox group.
try {
    apiInstance.deleteSandboxGroupCredential(sandboxGroupId, credentialId)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#deleteSandboxGroupCredential")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#deleteSandboxGroupCredential")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **credentialId** | **kotlin.String**| The ID of the credential. Must be unique within this sandbox group. | |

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

<a id="deleteSandboxSnapshot"></a>
# **deleteSandboxSnapshot**
> deleteSandboxSnapshot(sandboxGroupId, snapshotId, ownerId)

Delete sandbox snapshot

Delete a snapshot. Sandboxes created from it are not affected. Returns HTTP 204 if the snapshot is already deleted or expired. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val snapshotId : kotlin.String = snp-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox snapshot.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox group belongs to.
try {
    apiInstance.deleteSandboxSnapshot(sandboxGroupId, snapshotId, ownerId)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#deleteSandboxSnapshot")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#deleteSandboxSnapshot")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **snapshotId** | **kotlin.String**| The ID of the sandbox snapshot. | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox group belongs to. | [optional] |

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

<a id="exposeSandboxPort"></a>
# **exposeSandboxPort**
> CreateSandbox201ResponseAllOfExposedPortsInner exposeSandboxPort(sandboxId, port, ownerId)

Expose a sandbox port

Expose a port publicly. Works while the sandbox is creating, running, resuming, suspending or suspended; a sandbox without a running VM applies the port when it starts. Returns the same URL if already exposed. Changes propagate asynchronously. Render does not check application readiness.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val port : kotlin.Int = 56 // kotlin.Int | 
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    val result : CreateSandbox201ResponseAllOfExposedPortsInner = apiInstance.exposeSandboxPort(sandboxId, port, ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#exposeSandboxPort")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#exposeSandboxPort")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **port** | **kotlin.Int**|  | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

### Return type

[**CreateSandbox201ResponseAllOfExposedPortsInner**](CreateSandbox201ResponseAllOfExposedPortsInner.md)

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

<a id="hideSandboxPort"></a>
# **hideSandboxPort**
> hideSandboxPort(sandboxId, port, ownerId)

Hide a sandbox port

Hide a configured port without waking a suspended sandbox. Ports are hidden by default. Works in any status but errored. Succeeds if the port is already closed. While the sandbox has a running VM, returns only after routing to the port is revoked and its open connections, including WebSockets and streaming responses, are disconnected. If that can&#39;t be confirmed, the port stays closed and the request fails with a 503; retrying confirms again.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val port : kotlin.Int = 56 // kotlin.Int | 
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    apiInstance.hideSandboxPort(sandboxId, port, ownerId)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#hideSandboxPort")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#hideSandboxPort")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **port** | **kotlin.Int**|  | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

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

<a id="listSandboxBuilds"></a>
# **listSandboxBuilds**
> kotlin.collections.List&lt;SandboxBuildWithCursor&gt; listSandboxBuilds(sandboxGroupId, cursor, limit, name, status)

List sandbox builds

List builds in a sandbox group, newest first.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val name : kotlin.String = name_example // kotlin.String | Filter for builds with exactly this image name.
val status : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for builds with the specified statuses.
try {
    val result : kotlin.collections.List<SandboxBuildWithCursor> = apiInstance.listSandboxBuilds(sandboxGroupId, cursor, limit, name, status)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#listSandboxBuilds")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#listSandboxBuilds")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **name** | **kotlin.String**| Filter for builds with exactly this image name. | [optional] |
| **status** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for builds with the specified statuses. | [optional] [enum: pending, running, succeeded, failed] |

### Return type

[**kotlin.collections.List&lt;SandboxBuildWithCursor&gt;**](SandboxBuildWithCursor.md)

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

<a id="listSandboxExecutions"></a>
# **listSandboxExecutions**
> kotlin.collections.List&lt;ExecutionWithCursor&gt; listSandboxExecutions(sandboxId, ownerId, cursor, limit)

List executions

List execution records for the sandbox, ordered by start time, newest first.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
try {
    val result : kotlin.collections.List<ExecutionWithCursor> = apiInstance.listSandboxExecutions(sandboxId, ownerId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#listSandboxExecutions")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#listSandboxExecutions")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |

### Return type

[**kotlin.collections.List&lt;ExecutionWithCursor&gt;**](ExecutionWithCursor.md)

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

<a id="listSandboxGroupCredentialVersions"></a>
# **listSandboxGroupCredentialVersions**
> kotlin.collections.List&lt;ListSandboxGroupCredentials200ResponseInnerVersion&gt; listSandboxGroupCredentialVersions(sandboxGroupId, credentialId)

List sandbox credential versions

List retained credential versions, newest version ID first. Versions with identical settings and secret values share a fingerprint.  Render retains the current configuration and the three distinct prior configurations most recently active. When an older configuration is removed, all versions that refer to it are also removed. These endpoints do not return secret values. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val credentialId : kotlin.String = my-inference-key // kotlin.String | The ID of the credential. Must be unique within this sandbox group.
try {
    val result : kotlin.collections.List<ListSandboxGroupCredentials200ResponseInnerVersion> = apiInstance.listSandboxGroupCredentialVersions(sandboxGroupId, credentialId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#listSandboxGroupCredentialVersions")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#listSandboxGroupCredentialVersions")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **credentialId** | **kotlin.String**| The ID of the credential. Must be unique within this sandbox group. | |

### Return type

[**kotlin.collections.List&lt;ListSandboxGroupCredentials200ResponseInnerVersion&gt;**](ListSandboxGroupCredentials200ResponseInnerVersion.md)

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

<a id="listSandboxGroupCredentials"></a>
# **listSandboxGroupCredentials**
> kotlin.collections.List&lt;ListSandboxGroupCredentials200ResponseInner&gt; listSandboxGroupCredentials(sandboxGroupId)

List sandbox group credentials

List credentials in the sandbox group, sorted by credential ID. Returns credential settings and metadata. These endpoints do not return secret values, including to admins. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
try {
    val result : kotlin.collections.List<ListSandboxGroupCredentials200ResponseInner> = apiInstance.listSandboxGroupCredentials(sandboxGroupId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#listSandboxGroupCredentials")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#listSandboxGroupCredentials")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |

### Return type

[**kotlin.collections.List&lt;ListSandboxGroupCredentials200ResponseInner&gt;**](ListSandboxGroupCredentials200ResponseInner.md)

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

<a id="listSandboxGroups"></a>
# **listSandboxGroups**
> kotlin.collections.List&lt;SandboxGroupWithCursor&gt; listSandboxGroups(ownerId, cursor, limit)

List sandbox groups

List sandbox groups in a workspace, newest first. Returns up to 20 groups by default, with a maximum of 100. To fetch the next page, pass the last result&#39;s cursor as &#x60;cursor&#x60;. Continue until the response is empty. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace whose sandbox groups to return.
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of sandbox groups to return, between 1 and 100. Defaults to 20.
try {
    val result : kotlin.collections.List<SandboxGroupWithCursor> = apiInstance.listSandboxGroups(ownerId, cursor, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#listSandboxGroups")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#listSandboxGroups")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace whose sandbox groups to return. | |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of sandbox groups to return, between 1 and 100. Defaults to 20. | [optional] |

### Return type

[**kotlin.collections.List&lt;SandboxGroupWithCursor&gt;**](SandboxGroupWithCursor.md)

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

<a id="listSandboxPorts"></a>
# **listSandboxPorts**
> kotlin.collections.List&lt;CreateSandbox201ResponseAllOfExposedPortsInner&gt; listSandboxPorts(sandboxId, ownerId)

List exposed sandbox ports

List configured public ports and their HTTPS URLs. Returns an empty array if no ports are exposed.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    val result : kotlin.collections.List<CreateSandbox201ResponseAllOfExposedPortsInner> = apiInstance.listSandboxPorts(sandboxId, ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#listSandboxPorts")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#listSandboxPorts")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

### Return type

[**kotlin.collections.List&lt;CreateSandbox201ResponseAllOfExposedPortsInner&gt;**](CreateSandbox201ResponseAllOfExposedPortsInner.md)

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

<a id="listSandboxSnapshots"></a>
# **listSandboxSnapshots**
> kotlin.collections.List&lt;SandboxSnapshotWithCursor&gt; listSandboxSnapshots(sandboxGroupId, ownerId, name, cursor, limit, status)

List sandbox snapshots

List snapshots in a sandbox group, newest first. Excludes expired and deleted snapshots. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace whose snapshots to return.
val name : kotlin.String = name_example // kotlin.String | Filter for snapshots with exactly this name. Multiple snapshots can share a name; results include each version, newest first. When creating a sandbox with `snapshotName`, Render uses the most recently created snapshot with that name that is `available` and unexpired. 
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val status : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for snapshots with the specified statuses.
try {
    val result : kotlin.collections.List<SandboxSnapshotWithCursor> = apiInstance.listSandboxSnapshots(sandboxGroupId, ownerId, name, cursor, limit, status)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#listSandboxSnapshots")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#listSandboxSnapshots")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **ownerId** | **kotlin.String**| The ID of the workspace whose snapshots to return. | |
| **name** | **kotlin.String**| Filter for snapshots with exactly this name. Multiple snapshots can share a name; results include each version, newest first. When creating a sandbox with &#x60;snapshotName&#x60;, Render uses the most recently created snapshot with that name that is &#x60;available&#x60; and unexpired.  | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **status** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for snapshots with the specified statuses. | [optional] [enum: creating, available, failed] |

### Return type

[**kotlin.collections.List&lt;SandboxSnapshotWithCursor&gt;**](SandboxSnapshotWithCursor.md)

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

<a id="listSandboxes"></a>
# **listSandboxes**
> kotlin.collections.List&lt;SandboxWithCursor&gt; listSandboxes(ownerId, sandboxGroupId, name, cursor, limit, status)

List sandboxes

List sandboxes in a workspace. Each request must specify one workspace. Sandboxes run in the region of their sandbox group. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace whose sandboxes to return.
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | Filter for sandboxes in this group. The group must belong to the workspace specified by `ownerId`.
val name : kotlin.String = name_example // kotlin.String | Filter for sandboxes with exactly this name. Names are not unique, so multiple sandboxes can match.
val cursor : kotlin.String = cursor_example // kotlin.String | The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val limit : kotlin.Int = 56 // kotlin.Int | The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination).
val status : kotlin.collections.List<kotlin.String> =  // kotlin.collections.List<kotlin.String> | Filter for sandboxes with the specified statuses. By default, returns all statuses except `terminated`. Include `terminated` explicitly to return terminated sandboxes. 
try {
    val result : kotlin.collections.List<SandboxWithCursor> = apiInstance.listSandboxes(ownerId, sandboxGroupId, name, cursor, limit, status)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#listSandboxes")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#listSandboxes")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ownerId** | **kotlin.String**| The ID of the workspace whose sandboxes to return. | |
| **sandboxGroupId** | **kotlin.String**| Filter for sandboxes in this group. The group must belong to the workspace specified by &#x60;ownerId&#x60;. | [optional] |
| **name** | **kotlin.String**| Filter for sandboxes with exactly this name. Names are not unique, so multiple sandboxes can match. | [optional] |
| **cursor** | **kotlin.String**| The position in the result list to start from when fetching paginated results. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **limit** | **kotlin.Int**| The maximum number of items to return. For details, see [Pagination](https://api-docs.render.com/reference/pagination). | [optional] |
| **status** | [**kotlin.collections.List&lt;kotlin.String&gt;**](kotlin.String.md)| Filter for sandboxes with the specified statuses. By default, returns all statuses except &#x60;terminated&#x60;. Include &#x60;terminated&#x60; explicitly to return terminated sandboxes.  | [optional] [enum: creating, running, suspending, suspended, resuming, errored, terminated] |

### Return type

[**kotlin.collections.List&lt;SandboxWithCursor&gt;**](SandboxWithCursor.md)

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

<a id="restoreSandboxGroupCredential"></a>
# **restoreSandboxGroupCredential**
> ListSandboxGroupCredentials200ResponseInner restoreSandboxGroupCredential(sandboxGroupId, credentialId, restoreSandboxGroupCredentialRequest)

Restore sandbox credential configuration

Restore a retained credential version, including its routing settings, injection settings, and secret value, as a new current version. Requires an admin.  The new version has a higher ID, records who restored it and when, and identifies the source in &#x60;restoredFromVersionId&#x60;. Its fingerprint matches the source version. Render retains the current configuration and the three distinct prior configurations most recently active. Removing an older configuration also removes all versions that refer to it.  The response confirms the configuration was saved. It does not confirm that credential injection is active for a particular sandbox.  These endpoints do not return secret values. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val credentialId : kotlin.String = my-inference-key // kotlin.String | The ID of the credential. Must be unique within this sandbox group.
val restoreSandboxGroupCredentialRequest : RestoreSandboxGroupCredentialRequest =  // RestoreSandboxGroupCredentialRequest | 
try {
    val result : ListSandboxGroupCredentials200ResponseInner = apiInstance.restoreSandboxGroupCredential(sandboxGroupId, credentialId, restoreSandboxGroupCredentialRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#restoreSandboxGroupCredential")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#restoreSandboxGroupCredential")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **credentialId** | **kotlin.String**| The ID of the credential. Must be unique within this sandbox group. | |
| **restoreSandboxGroupCredentialRequest** | [**RestoreSandboxGroupCredentialRequest**](RestoreSandboxGroupCredentialRequest.md)|  | |

### Return type

[**ListSandboxGroupCredentials200ResponseInner**](ListSandboxGroupCredentials200ResponseInner.md)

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

<a id="retrieveSandbox"></a>
# **retrieveSandbox**
> RetrieveSandbox200Response retrieveSandbox(sandboxId, ownerId)

Retrieve sandbox

Retrieve the sandbox with the provided ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    val result : RetrieveSandbox200Response = apiInstance.retrieveSandbox(sandboxId, ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#retrieveSandbox")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#retrieveSandbox")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

### Return type

[**RetrieveSandbox200Response**](RetrieveSandbox200Response.md)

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

<a id="retrieveSandboxBuild"></a>
# **retrieveSandboxBuild**
> RetrieveSandboxBuild200Response retrieveSandboxBuild(sandboxGroupId, buildId)

Retrieve sandbox build

Retrieve a build by ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val buildId : kotlin.String = sbb-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox build.
try {
    val result : RetrieveSandboxBuild200Response = apiInstance.retrieveSandboxBuild(sandboxGroupId, buildId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#retrieveSandboxBuild")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#retrieveSandboxBuild")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **buildId** | **kotlin.String**| The ID of the sandbox build. | |

### Return type

[**RetrieveSandboxBuild200Response**](RetrieveSandboxBuild200Response.md)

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

<a id="retrieveSandboxExecution"></a>
# **retrieveSandboxExecution**
> RetrieveSandboxExecution200Response retrieveSandboxExecution(sandboxId, execId, ownerId)

Retrieve execution

Retrieve one execution record for the sandbox.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val execId : kotlin.String = exe-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox execution.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    val result : RetrieveSandboxExecution200Response = apiInstance.retrieveSandboxExecution(sandboxId, execId, ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#retrieveSandboxExecution")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#retrieveSandboxExecution")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **execId** | **kotlin.String**| The ID of the sandbox execution. | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

### Return type

[**RetrieveSandboxExecution200Response**](RetrieveSandboxExecution200Response.md)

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

<a id="retrieveSandboxGroup"></a>
# **retrieveSandboxGroup**
> CreateSandboxGroup201Response retrieveSandboxGroup(sandboxGroupId)

Retrieve sandbox group

Retrieve a sandbox group by ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
try {
    val result : CreateSandboxGroup201Response = apiInstance.retrieveSandboxGroup(sandboxGroupId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#retrieveSandboxGroup")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#retrieveSandboxGroup")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |

### Return type

[**CreateSandboxGroup201Response**](CreateSandboxGroup201Response.md)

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

<a id="retrieveSandboxGroupCredential"></a>
# **retrieveSandboxGroupCredential**
> ListSandboxGroupCredentials200ResponseInner retrieveSandboxGroupCredential(sandboxGroupId, credentialId)

Retrieve sandbox group credential

Retrieve the settings and metadata for a credential in this sandbox group. These endpoints do not return secret values, including to admins. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val credentialId : kotlin.String = my-inference-key // kotlin.String | The ID of the credential. Must be unique within this sandbox group.
try {
    val result : ListSandboxGroupCredentials200ResponseInner = apiInstance.retrieveSandboxGroupCredential(sandboxGroupId, credentialId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#retrieveSandboxGroupCredential")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#retrieveSandboxGroupCredential")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **credentialId** | **kotlin.String**| The ID of the credential. Must be unique within this sandbox group. | |

### Return type

[**ListSandboxGroupCredentials200ResponseInner**](ListSandboxGroupCredentials200ResponseInner.md)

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

<a id="retrieveSandboxPort"></a>
# **retrieveSandboxPort**
> CreateSandbox201ResponseAllOfExposedPortsInner retrieveSandboxPort(sandboxId, port, ownerId)

Retrieve an exposed sandbox port

Return the configured HTTPS URL without changing exposure or checking application readiness.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val port : kotlin.Int = 56 // kotlin.Int | 
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    val result : CreateSandbox201ResponseAllOfExposedPortsInner = apiInstance.retrieveSandboxPort(sandboxId, port, ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#retrieveSandboxPort")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#retrieveSandboxPort")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **port** | **kotlin.Int**|  | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

### Return type

[**CreateSandbox201ResponseAllOfExposedPortsInner**](CreateSandbox201ResponseAllOfExposedPortsInner.md)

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

<a id="retrieveSandboxSnapshot"></a>
# **retrieveSandboxSnapshot**
> RetrieveSandboxSnapshot200Response retrieveSandboxSnapshot(sandboxGroupId, snapshotId, ownerId)

Retrieve sandbox snapshot

Retrieve a snapshot by ID.

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val snapshotId : kotlin.String = snp-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox snapshot.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox group belongs to.
try {
    val result : RetrieveSandboxSnapshot200Response = apiInstance.retrieveSandboxSnapshot(sandboxGroupId, snapshotId, ownerId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#retrieveSandboxSnapshot")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#retrieveSandboxSnapshot")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **snapshotId** | **kotlin.String**| The ID of the sandbox snapshot. | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox group belongs to. | [optional] |

### Return type

[**RetrieveSandboxSnapshot200Response**](RetrieveSandboxSnapshot200Response.md)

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

<a id="stopSandboxExecution"></a>
# **stopSandboxExecution**
> stopSandboxExecution(sandboxId, execId, ownerId)

Stop execution

Stop a running command without terminating the sandbox. This operation is idempotent when the command has already finished. File-transfer executions cannot be stopped with this endpoint. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val execId : kotlin.String = exe-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox execution.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    apiInstance.stopSandboxExecution(sandboxId, execId, ownerId)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#stopSandboxExecution")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#stopSandboxExecution")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **execId** | **kotlin.String**| The ID of the sandbox execution. | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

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

<a id="suspendSandbox"></a>
# **suspendSandbox**
> suspendSandbox(sandboxId, ownerId)

Suspend sandbox

Suspend the running sandbox with the provided ID. Returns HTTP 202 after the sandbox starts suspending, or if it is already &#x60;suspending&#x60; or &#x60;suspended&#x60;. Retrieve the sandbox until its status is &#x60;suspended&#x60;. Open commands and connections end. The next connection resumes the sandbox. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    apiInstance.suspendSandbox(sandboxId, ownerId)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#suspendSandbox")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#suspendSandbox")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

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

<a id="terminateSandbox"></a>
# **terminateSandbox**
> terminateSandbox(sandboxId, ownerId)

Terminate sandbox

Terminate the sandbox with the provided ID. Returns HTTP 204 even if the sandbox is already terminated. You can also terminate a sandbox while it is starting (&#x60;creating&#x60;). 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxId : kotlin.String = sbx-1cd4gcph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox.
val ownerId : kotlin.String = ownerId_example // kotlin.String | The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox's workspace. If omitted, Render determines the workspace from the sandbox ID.
try {
    apiInstance.terminateSandbox(sandboxId, ownerId)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#terminateSandbox")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#terminateSandbox")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxId** | **kotlin.String**| The ID of the sandbox. | |
| **ownerId** | **kotlin.String**| The ID of the workspace the sandbox belongs to. If provided, it must match the sandbox&#39;s workspace. If omitted, Render determines the workspace from the sandbox ID. | [optional] |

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

<a id="updateSandboxGroup"></a>
# **updateSandboxGroup**
> CreateSandboxGroup201Response updateSandboxGroup(sandboxGroupId, updateSandboxGroupRequest)

Update sandbox group

Update a sandbox group&#39;s concurrency limit. The response contains the effective limit after applying Render&#39;s limit for the workspace. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val updateSandboxGroupRequest : UpdateSandboxGroupRequest = {"concurrencyLimit":10} // UpdateSandboxGroupRequest | 
try {
    val result : CreateSandboxGroup201Response = apiInstance.updateSandboxGroup(sandboxGroupId, updateSandboxGroupRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#updateSandboxGroup")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#updateSandboxGroup")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **updateSandboxGroupRequest** | [**UpdateSandboxGroupRequest**](UpdateSandboxGroupRequest.md)|  | |

### Return type

[**CreateSandboxGroup201Response**](CreateSandboxGroup201Response.md)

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

<a id="updateSandboxGroupCredential"></a>
# **updateSandboxGroupCredential**
> ListSandboxGroupCredentials200ResponseInner updateSandboxGroupCredential(sandboxGroupId, credentialId, updateSandboxGroupCredentialRequest)

Update sandbox group credential

Update a credential. Developers can change &#x60;injection&#x60;, &#x60;methods&#x60;, &#x60;paths&#x60;, and &#x60;enabled&#x60;. Changing &#x60;domain&#x60; or &#x60;value&#x60; requires an admin.  Omitted top-level fields keep their current values. Providing &#x60;injection&#x60; replaces the entire object. Its &#x60;template&#x60; defaults to &#x60;${SECRET}&#x60; when omitted. An empty &#x60;methods&#x60; or &#x60;paths&#x60; list removes that filter. Providing &#x60;value&#x60; creates a new version. The combined serialized size of current credential settings and secret values in the group must remain within 200 KiB (204800 bytes).  The response confirms the configuration was saved. It does not confirm that credential injection is active for a particular sandbox. 

### Example
```kotlin
// Import classes:
//import io.github.amalgamatedtools.render.infrastructure.*
//import io.github.amalgamatedtools.render.models.*

val apiInstance = SandboxesApi()
val sandboxGroupId : kotlin.String = sbg-cph1rs3idesc73a2b2mg // kotlin.String | The ID of the sandbox group.
val credentialId : kotlin.String = my-inference-key // kotlin.String | The ID of the credential. Must be unique within this sandbox group.
val updateSandboxGroupCredentialRequest : UpdateSandboxGroupCredentialRequest =  // UpdateSandboxGroupCredentialRequest | 
try {
    val result : ListSandboxGroupCredentials200ResponseInner = apiInstance.updateSandboxGroupCredential(sandboxGroupId, credentialId, updateSandboxGroupCredentialRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SandboxesApi#updateSandboxGroupCredential")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SandboxesApi#updateSandboxGroupCredential")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **sandboxGroupId** | **kotlin.String**| The ID of the sandbox group. | |
| **credentialId** | **kotlin.String**| The ID of the credential. Must be unique within this sandbox group. | |
| **updateSandboxGroupCredentialRequest** | [**UpdateSandboxGroupCredentialRequest**](UpdateSandboxGroupCredentialRequest.md)|  | |

### Return type

[**ListSandboxGroupCredentials200ResponseInner**](ListSandboxGroupCredentials200ResponseInner.md)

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

