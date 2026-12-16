
# RedisDetail

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The ID of the Redis instance |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The creation time of the Redis instance |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The last updated time of the Redis instance |  |
| **status** | [**DatabaseStatus**](DatabaseStatus.md) |  |  |
| **region** | [**Region**](Region.md) |  |  |
| **plan** | [**RedisPlan**](RedisPlan.md) |  |  |
| **name** | **kotlin.String** | The name of the Redis instance |  |
| **owner** | [**Owner**](Owner.md) |  |  |
| **options** | [**RedisOptions**](RedisOptions.md) |  |  |
| **ipAllowList** | [**kotlin.collections.List&lt;CidrBlockAndDescription&gt;**](CidrBlockAndDescription.md) | The IP allow list for the Redis instance |  |
| **version** | **kotlin.String** | The version of Redis |  |
| **environmentId** | **kotlin.String** | The ID of the environment the Redis instance is associated with |  [optional] |
| **maintenance** | [**KeyValueDetailMaintenance**](KeyValueDetailMaintenance.md) |  |  [optional] |



