
# CronJobRun

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The ID of the run |  |
| **status** | [**inline**](#Status) |  |  |
| **startedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **finishedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **triggeredBy** | **kotlin.String** | user who triggered the cron job run |  [optional] |
| **canceledBy** | **kotlin.String** | user who canceled the cron job run |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | pending, successful, unsuccessful, canceled |



