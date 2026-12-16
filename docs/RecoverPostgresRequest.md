
# RecoverPostgresRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **restoreName** | **kotlin.String** | Name of the new database. |  [optional] |
| **restoreTime** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The point in time to restore the database to. See &#x60;/recovery-info&#x60; for restore availability |  [optional] |
| **datadogApiKey** | **kotlin.String** | Datadog API key to use for monitoring the new database. Defaults to the API key of the original database. Use an empty string to prevent copying of the API key to the new database. |  [optional] |
| **datadogSite** | **kotlin.String** | Datadog region code to use for monitoring the new database. Defaults to the region code of the original database. Use an empty string to prevent copying of the region code to the new database. |  [optional] |
| **plan** | **kotlin.String** | The plan to use for the new database. Defaults to the same plan as the original database. Cannot be a lower tier plan than the original database. |  [optional] |
| **environmentId** | **kotlin.String** | The environment to create the new database in. Defaults to the environment of the original database. |  [optional] |



