
# CustomDomain

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **domainType** | [**inline**](#DomainType) |  |  |
| **publicSuffix** | **kotlin.String** |  |  |
| **redirectForName** | **kotlin.String** |  |  |
| **verificationStatus** | [**inline**](#VerificationStatus) |  |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **server** | [**CustomDomainServer**](CustomDomainServer.md) |  |  [optional] |


<a id="DomainType"></a>
## Enum: domainType
| Name | Value |
| ---- | ----- |
| domainType | apex, subdomain |


<a id="VerificationStatus"></a>
## Enum: verificationStatus
| Name | Value |
| ---- | ----- |
| verificationStatus | verified, unverified |



