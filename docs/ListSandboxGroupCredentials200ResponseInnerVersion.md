
# ListSandboxGroupCredentials200ResponseInnerVersion

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.Long** | The ID of the credential version. Each new version receives a higher ID, including versions created by a restore. |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The timestamp when this credential version was created, in ISO 8601 format. |  |
| **updatedBy** | **kotlin.String** | The ID of the authenticated identity that created this credential version. |  |
| **fingerprint** | **kotlin.String** | A fingerprint of the routing settings, injection settings, and secret value. Matching fingerprints identify equivalent credential configurations within the same sandbox group. Fingerprints cannot be compared across groups.  |  |
| **restoredFromVersionId** | **kotlin.Long** | The ID of the credential version restored to create this version. Omitted for versions created by a create or update request. |  [optional] |



