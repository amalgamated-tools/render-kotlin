
# OutboundIps

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **type** | [**inline**](#Type) | &#x60;dedicated&#x60; if a dedicated IP set applies to the resource, &#x60;shared&#x60; if its traffic originates from the shared Render IPs for its region.  |  |
| **ips** | **kotlin.collections.List&lt;kotlin.String&gt;** | The IP addresses the resource&#39;s outbound traffic originates from. |  |
| **dedicatedIpId** | **kotlin.String** | The dedicated IP set the traffic originates from. Only present when &#x60;type&#x60; is &#x60;dedicated&#x60;. |  [optional] |


<a id="Type"></a>
## Enum: type
| Name | Value |
| ---- | ----- |
| type | shared, dedicated |



