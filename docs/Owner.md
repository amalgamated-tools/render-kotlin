
# Owner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **email** | **kotlin.String** |  |  |
| **type** | [**inline**](#Type) |  |  |
| **ipAllowList** | [**kotlin.collections.List&lt;CidrBlockAndDescription&gt;**](CidrBlockAndDescription.md) |  |  [optional] |
| **twoFactorAuthEnabled** | **kotlin.Boolean** | Whether two-factor authentication is enabled for the owner. Only present if &#x60;type&#x60; is &#x60;user&#x60;. |  [optional] |


<a id="Type"></a>
## Enum: type
| Name | Value |
| ---- | ----- |
| type | user, team |



