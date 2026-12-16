
# CreateSandbox201ResponseAllOfNetworkPolicy

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **type** | [**inline**](#Type) | How Render handles outbound traffic from the sandbox. The &#x60;allow-list&#x60; policy requires &#x60;rules&#x60;. |  |
| **default** | [**inline**](#Default) | How Render handles outbound traffic from the sandbox. The &#x60;allow-list&#x60; policy requires &#x60;rules&#x60;. |  [optional] |
| **rules** | [**kotlin.collections.List&lt;CreateSandboxRequestNetworkPolicyRulesInner&gt;**](CreateSandboxRequestNetworkPolicyRulesInner.md) | Destinations the sandbox may reach, present when &#x60;type&#x60; is &#x60;allow-list&#x60; and absent otherwise. Each domain may be listed once.  |  [optional] |


<a id="Type"></a>
## Enum: type
| Name | Value |
| ---- | ----- |
| type | allow-all, deny-all, allow-list |


<a id="Default"></a>
## Enum: default
| Name | Value |
| ---- | ----- |
| default | allow-all, deny-all, allow-list |



