
# ListBuildSources200ResponseInnerBuildSource

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **ownerId** | **kotlin.String** | ID of the workspace this build source belongs to. |  |
| **createdAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **serviceLinks** | [**kotlin.collections.List&lt;ListBuildSources200ResponseInnerBuildSourceServiceLinksInner&gt;**](ListBuildSources200ResponseInnerBuildSourceServiceLinksInner.md) | Services currently linked to this build source, leaving out PR previews. |  |
| **projectId** | **kotlin.String** | ID of the project this build source is scoped to, if any. |  [optional] |
| **git** | [**ListBuildSources200ResponseInnerBuildSourceGit**](ListBuildSources200ResponseInnerBuildSourceGit.md) |  |  [optional] |
| **image** | [**ListBuildSources200ResponseInnerBuildSourceImage**](ListBuildSources200ResponseInnerBuildSourceImage.md) |  |  [optional] |



