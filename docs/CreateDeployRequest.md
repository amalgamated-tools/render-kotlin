
# CreateDeployRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **buildId** | **kotlin.String** | The ID of the build to deploy. Cannot be combined with &#x60;commitId&#x60;, &#x60;imageUrl&#x60;, or &#x60;deployMode&#x60;.  |  [optional] |
| **clearCache** | [**inline**](#ClearCache) | If &#x60;clear&#x60;, Render clears the service&#39;s build cache before deploying. This can be useful if you&#39;re experiencing issues with your build.  Render&#39;s default: &#x60;\&quot;do_not_clear\&quot;&#x60;. |  [optional] |
| **commitId** | **kotlin.String** | The SHA of a specific Git commit to deploy for a service. Defaults to the latest commit on the service&#39;s connected branch. Cannot be combined with &#x60;buildId&#x60;, &#x60;imageUrl&#x60;, or &#x60;deployMode: deploy_only&#x60;.  Note that deploying a specific commit with this endpoint does not disable autodeploys for the service.  You can toggle autodeploys for your service with the [Update service](https://api-docs.render.com/reference/update-service) endpoint or in the Render Dashboard.  Not supported for cron jobs.  |  [optional] |
| **imageUrl** | **kotlin.String** | The URL of the image to deploy for an image-backed service. Cannot be combined with &#x60;buildId&#x60;, &#x60;commitId&#x60;, or &#x60;deployMode: deploy_only&#x60;.  The host, repository, and image name all must match the currently configured image for the service.  |  [optional] |
| **deployMode** | [**DeployMode**](DeployMode.md) |  |  [optional] |


<a id="ClearCache"></a>
## Enum: clearCache
| Name | Value |
| ---- | ----- |
| clearCache | clear, do_not_clear |



