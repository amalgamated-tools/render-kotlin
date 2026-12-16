
# WebhookEventWithCursorWebhookEvent

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** | the id of the webhook event |  |
| **eventId** | **kotlin.String** | the id of the event that triggered the webhook |  |
| **eventType** | **kotlin.String** | The type of the event delivered. Free text: see Scripts/webhook-quirks.py. |  |
| **sentAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **statusCode** | **kotlin.Int** |  |  [optional] |
| **responseBody** | **kotlin.String** |  |  [optional] |
| **error** | **kotlin.String** | error is populated when an error occurs without a response such as a timeout |  [optional] |



