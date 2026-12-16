
# KeyValue

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | The ID of the Key Value instance |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The creation time of the Key Value instance |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The last updated time of the Key Value instance |  |
| **status** | [**DatabaseStatus**](DatabaseStatus.md) |  |  |
| **region** | [**Region**](Region.md) |  |  |
| **plan** | [**KeyValuePlan**](KeyValuePlan.md) |  |  |
| **name** | **kotlin.String** | The name of the Key Value instance |  |
| **owner** | [**Owner**](Owner.md) |  |  |
| **options** | [**KeyValueOptions**](KeyValueOptions.md) |  |  |
| **version** | **kotlin.String** | The version of Key Value |  |
| **dashboardUrl** | **kotlin.String** | The URL to view the Key Value instance in the Render Dashboard |  |
| **ipAllowList** | [**kotlin.collections.List&lt;CidrBlockAndDescription&gt;**](CidrBlockAndDescription.md) | The IP allow list for the Key Value instance |  [optional] |
| **environmentId** | **kotlin.String** | The ID of the environment the Key Value instance is associated with |  [optional] |



