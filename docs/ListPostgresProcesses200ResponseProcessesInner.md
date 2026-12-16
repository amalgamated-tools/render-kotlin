
# ListPostgresProcesses200ResponseProcessesInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **pid** | **kotlin.Int** |  |  [optional] |
| **databaseName** | **kotlin.String** |  |  [optional] |
| **username** | **kotlin.String** |  |  [optional] |
| **applicationName** | **kotlin.String** |  |  [optional] |
| **clientAddr** | **kotlin.String** |  |  [optional] |
| **backendStart** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **queryStart** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **state** | **kotlin.String** |  |  [optional] |
| **waitEvent** | **kotlin.String** |  |  [optional] |
| **waitEventType** | **kotlin.String** |  |  [optional] |
| **query** | **kotlin.String** |  |  [optional] |
| **duration** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | Duration of the query, in seconds. |  [optional] |
| **isLeader** | **kotlin.Boolean** | Whether this process is running against the primary instance of a highly available database. |  [optional] |



