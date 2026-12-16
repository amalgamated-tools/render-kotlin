
# EnvGroup

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **ownerId** | **kotlin.String** |  |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **serviceLinks** | [**kotlin.collections.List&lt;EnvGroupLink&gt;**](EnvGroupLink.md) | List of serviceIds linked to the envGroup |  |
| **environmentId** | **kotlin.String** |  |  [optional] |
| **envVars** | [**kotlin.collections.List&lt;EnvVar&gt;**](EnvVar.md) | Omitted if the caller doesn&#39;t have the permission to read the environment group&#39;s secret values. |  [optional] |
| **secretFiles** | [**kotlin.collections.List&lt;SecretFile&gt;**](SecretFile.md) | Omitted if the caller doesn&#39;t have the permission to read the environment group&#39;s secret values. |  [optional] |



