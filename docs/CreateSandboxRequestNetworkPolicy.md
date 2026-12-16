
# CreateSandboxRequestNetworkPolicy

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **type** | [**inline**](#Type) | How Render handles outbound traffic from the sandbox. The &#x60;allow-list&#x60; policy requires &#x60;rules&#x60;. |  [optional] |
| **default** | [**inline**](#Default) | How Render handles outbound traffic from the sandbox. The &#x60;allow-list&#x60; policy requires &#x60;rules&#x60;. |  [optional] |
| **rules** | [**kotlin.collections.List&lt;CreateSandboxRequestNetworkPolicyRulesInner&gt;**](CreateSandboxRequestNetworkPolicyRulesInner.md) | Destinations the sandbox may reach, required when the policy is &#x60;allow-list&#x60; and rejected otherwise. Each domain may be listed once.  |  [optional] |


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



