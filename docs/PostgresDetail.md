
# PostgresDetail

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **dashboardUrl** | **kotlin.String** | The URL to view the Postgres instance in the Render Dashboard |  |
| **databaseName** | **kotlin.String** |  |  |
| **databaseUser** | **kotlin.String** |  |  |
| **highAvailabilityEnabled** | **kotlin.Boolean** |  |  |
| **name** | **kotlin.String** |  |  |
| **owner** | [**Owner**](Owner.md) |  |  |
| **plan** | [**inline**](#Plan) |  |  |
| **region** | [**Region**](Region.md) |  |  |
| **readReplicas** | [**kotlin.collections.List&lt;ReadReplica&gt;**](ReadReplica.md) |  |  |
| **role** | [**DatabaseRole**](DatabaseRole.md) |  |  |
| **status** | [**DatabaseStatus**](DatabaseStatus.md) |  |  |
| **version** | [**PostgresVersion**](PostgresVersion.md) |  |  |
| **suspended** | [**inline**](#Suspended) |  |  |
| **suspenders** | [**kotlin.collections.List&lt;SuspenderType&gt;**](SuspenderType.md) |  |  |
| **diskAutoscalingEnabled** | **kotlin.Boolean** |  |  |
| **connectionPool** | **kotlin.String** | What connection pool to use (if any) out of &#39;pgbouncer&#39; and &#39;none&#39; |  |
| **ipAllowList** | [**kotlin.collections.List&lt;CidrBlockAndDescription&gt;**](CidrBlockAndDescription.md) |  |  [optional] |
| **expiresAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The time at which the database will be expire. Applies to free tier databases only. |  [optional] |
| **passwordEncryption** | **kotlin.String** | Configured default for future password changes. Existing role passwords may use a different format. |  [optional] [readonly] |
| **environmentId** | **kotlin.String** |  |  [optional] |
| **maintenance** | [**KeyValueDetailMaintenance**](KeyValueDetailMaintenance.md) |  |  [optional] |
| **diskSizeGB** | **kotlin.Int** |  |  [optional] |
| **primaryPostgresID** | **kotlin.String** |  |  [optional] |
| **minorVersion** | **kotlin.String** |  |  [optional] |


<a id="Plan"></a>
## Enum: plan
| Name | Value |
| ---- | ----- |
| plan | free, starter, standard, pro, pro_plus, custom, basic_256mb, basic_1gb, basic_4gb, pro_4gb, pro_8gb, pro_16gb, pro_32gb, pro_64gb, pro_128gb, pro_192gb, pro_256gb, pro_384gb, pro_512gb, accelerated_16gb, accelerated_32gb, accelerated_64gb, accelerated_128gb, accelerated_256gb, accelerated_384gb, accelerated_512gb, accelerated_768gb, accelerated_1024gb, 0.1c-256mb, 0.5c-1g, 1c-2g, 1c-4g, 2c-4g, 2c-8g, 2c-16g, 4c-16g, 4c-32g, 8c-32g, 8c-64g, 16c-64g, 16c-128g, 32c-128g, 32c-256g, 48c-192g, 48c-384g, 64c-256g, 64c-512g, 96c-384g, 96c-768g, 128c-512g, 128c-1024g, starter_legacy |


<a id="Suspended"></a>
## Enum: suspended
| Name | Value |
| ---- | ----- |
| suspended | suspended, not_suspended |



