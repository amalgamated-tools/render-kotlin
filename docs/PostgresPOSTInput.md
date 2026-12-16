
# PostgresPOSTInput

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** | The name of the database as it will appear in the Render Dashboard |  |
| **ownerId** | **kotlin.String** | The ID of the workspace to create the database for |  |
| **plan** | [**inline**](#Plan) |  |  |
| **version** | [**PostgresVersion**](PostgresVersion.md) |  |  |
| **databaseName** | **kotlin.String** | Render&#39;s default: &#x60;\&quot;randomly generated\&quot;&#x60;. |  [optional] |
| **databaseUser** | **kotlin.String** | Render&#39;s default: &#x60;\&quot;randomly generated\&quot;&#x60;. |  [optional] |
| **datadogAPIKey** | **kotlin.String** | The Datadog API key for the Datadog agent to monitor the new database. |  [optional] |
| **datadogSite** | **kotlin.String** | Datadog region to use for monitoring the new database. Defaults to &#39;US1&#39;. |  [optional] |
| **enableHighAvailability** | **kotlin.Boolean** | Render&#39;s default: &#x60;false&#x60;. |  [optional] |
| **environmentId** | **kotlin.String** |  |  [optional] |
| **diskSizeGB** | **kotlin.Int** | The number of gigabytes of disk space to allocate for the database |  [optional] |
| **enableDiskAutoscaling** | **kotlin.Boolean** | Render&#39;s default: &#x60;false&#x60;. |  [optional] |
| **connectionPool** | **kotlin.String** | What connection pool to use (if any) out of &#39;pgbouncer&#39; and &#39;none&#39;  Render&#39;s default: &#x60;\&quot;none\&quot;&#x60;. |  [optional] |
| **region** | [**Region**](Region.md) |  |  [optional] |
| **ipAllowList** | [**kotlin.collections.List&lt;CidrBlockAndDescription&gt;**](CidrBlockAndDescription.md) |  |  [optional] |
| **readReplicas** | [**kotlin.collections.List&lt;ReadReplicaInput&gt;**](ReadReplicaInput.md) |  |  [optional] |


<a id="Plan"></a>
## Enum: plan
| Name | Value |
| ---- | ----- |
| plan | free, starter, standard, pro, pro_plus, custom, basic_256mb, basic_1gb, basic_4gb, pro_4gb, pro_8gb, pro_16gb, pro_32gb, pro_64gb, pro_128gb, pro_192gb, pro_256gb, pro_384gb, pro_512gb, accelerated_16gb, accelerated_32gb, accelerated_64gb, accelerated_128gb, accelerated_256gb, accelerated_384gb, accelerated_512gb, accelerated_768gb, accelerated_1024gb, 0.1c-256mb, 0.5c-1g, 1c-2g, 1c-4g, 2c-4g, 2c-8g, 2c-16g, 4c-16g, 4c-32g, 8c-32g, 8c-64g, 16c-64g, 16c-128g, 32c-128g, 32c-256g, 48c-192g, 48c-384g, 64c-256g, 64c-512g, 96c-384g, 96c-768g, 128c-512g, 128c-1024g |



