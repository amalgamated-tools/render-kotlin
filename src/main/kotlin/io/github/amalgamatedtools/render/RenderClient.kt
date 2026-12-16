// Hand-written; not touched by Scripts/generate-api.sh.

package io.github.amalgamatedtools.render

import io.github.amalgamatedtools.render.infrastructure.ApiClient
import okhttp3.Call
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

/**
 * Connection settings for the Render API: the base URL and an OkHttp client that sends [apiKey] as
 * a bearer token. Pass both to any generated API class:
 *
 * ```
 * val render = RenderClient(System.getenv("RENDER_API_KEY"))
 * val services = ServicesApi(render.baseUrl, render.httpClient).listServices(limit = 20)
 * ```
 *
 * or use [api], which does the same: `render.api<ServicesApi>()`.
 *
 * The key lives on this client's own [httpClient], so clients with different keys don't share
 * state, and the generated `ApiClient.accessToken`, a global, is left alone.
 *
 * [httpClient] also turns a successful `null` response to a GET into `[]`. Render sends `null`
 * instead of an empty list from some list endpoints (`GET /workflows`, `/workflowversions`,
 * `/tasks`, `/logs/streams/resource`, `/metrics/filters/path`). render-openapi marks those
 * responses nullable, but the generated methods return a non-null `List` and would throw a
 * `NullPointerException`. An API class built without this client doesn't get the fix.
 *
 * @param apiKey a Render API key.
 * @param baseUrl overrides `https://api.render.com/v1`, for example to point at a local stub server.
 * @param httpClient a client to build on, to share its connection pool or add timeouts and
 *   interceptors. The bearer-token interceptor runs before its own.
 */
class RenderClient(
    apiKey: String,
    val baseUrl: String = DEFAULT_BASE_URL,
    httpClient: OkHttpClient = ApiClient.defaultClient,
) {
    init {
        require(apiKey.isNotEmpty()) { "apiKey must not be empty" }
        require(apiKey.none { it == '\r' || it == '\n' }) { "apiKey must not contain line breaks" }
    }

    val httpClient: OkHttpClient = httpClient.newBuilder()
        .apply {
            interceptors().add(0, Interceptor { chain ->
                val response = chain.proceed(
                    chain.request().newBuilder().header("Authorization", "Bearer $apiKey").build(),
                )
                nullListAsEmpty(response)
            })
        }
        .build()

    /** Returns a generated API class, such as `ServicesApi`, that uses this client. */
    inline fun <reified T : ApiClient> api(): T =
        T::class.java.getConstructor(String::class.java, Call.Factory::class.java).newInstance(baseUrl, httpClient)

    companion object {
        const val DEFAULT_BASE_URL: String = "https://api.render.com/v1"

        private fun nullListAsEmpty(response: Response): Response {
            if (response.request.method != "GET" || !response.isSuccessful) return response
            // Peek a little more than "null" so a longer body is never mistaken for it.
            if (response.peekBody(16).string().trim() != "null") return response
            val type = response.body.contentType()
            response.close()
            return response.newBuilder().body("[]".toResponseBody(type)).build()
        }
    }
}
