
# UpsertOwnerMetricsStreamRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **provider** | [**inline**](#Provider) | Provider to send metrics to |  [optional] |
| **url** | **kotlin.String** | The endpoint URL to stream metrics to |  [optional] |
| **token** | **kotlin.String** | Authentication token for the metrics stream |  [optional] |


<a id="Provider"></a>
## Enum: provider
| Name | Value |
| ---- | ----- |
| provider | BETTER_STACK, GRAFANA, DATADOG, NEW_RELIC, HONEYCOMB, SIGNOZ, GROUNDCOVER, LOGFIRE, CUSTOM |



