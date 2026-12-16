
# GetFlowRun200ResponseErrorDetails

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **code** | [**inline**](#Code) |  |  |
| **message** | **kotlin.String** |  |  |
| **seq** | **kotlin.Int** |  |  [optional] |
| **subKey** | **kotlin.String** |  |  [optional] |
| **flowAttempt** | **kotlin.Int** |  |  [optional] |
| **kind** | [**inline**](#Kind) |  |  [optional] |
| **expected** | **kotlin.String** |  |  [optional] |
| **&#x60;actual&#x60;** | **kotlin.String** |  |  [optional] |
| **limit** | **kotlin.Long** |  |  [optional] |
| **&#x60;value&#x60;** | **kotlin.Long** |  |  [optional] |


<a id="Code"></a>
## Enum: code
| Name | Value |
| ---- | ----- |
| code | flow_determinism_error, flow_step_limit_exceeded, flow_payload_too_large, flow_history_too_large |


<a id="Kind"></a>
## Enum: kind
| Name | Value |
| ---- | ----- |
| kind | input_hash, type, unknown_type |



