// Checks the hand-written client setup and a few of render-openapi's patches against stubbed
// responses. No network access to Render: the stub interceptor answers every request.

package io.github.amalgamatedtools.render

import io.github.amalgamatedtools.render.apis.ServicesApi
import io.github.amalgamatedtools.render.apis.WorkflowTasksApi
import io.github.amalgamatedtools.render.apis.WorkflowsApi
import io.github.amalgamatedtools.render.infrastructure.ApiClient
import io.github.amalgamatedtools.render.infrastructure.ClientError
import io.github.amalgamatedtools.render.infrastructure.ClientException
import io.github.amalgamatedtools.render.infrastructure.Serializer
import io.github.amalgamatedtools.render.models.ServicePATCH
import io.github.amalgamatedtools.render.models.ServicePATCHServiceDetails
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotSame
import kotlin.test.assertNull

class RenderClientTest {
    private val base = "http://render.test/v1"
    private val requests = mutableListOf<Request>()

    /** A RenderClient whose requests are answered by [respond] instead of the network. */
    private fun render(status: Int = 200, body: String = "[]", respond: (Request) -> Unit = {}): RenderClient {
        val stub = OkHttpClient.Builder().addInterceptor { chain ->
            val request = chain.request()
            requests += request
            respond(request)
            Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(status).message("stub")
                .body(body.toResponseBody("application/json".toMediaType())).build()
        }.build()
        return RenderClient("rnd_test", base, stub)
    }

    @Test
    fun `sends the api key and decodes a list`() {
        val services = render().api<ServicesApi>().listServices(limit = 1)

        assertEquals(emptyList(), services)
        val request = requests.single()
        assertEquals("Bearer rnd_test", request.header("Authorization"))
        assertEquals("$base/services?limit=1", request.url.toString())
    }

    @Test
    fun `each client has its own key`() {
        val first = render()
        val second = RenderClient("rnd_other", base, first.httpClient)

        assertNotSame(first.httpClient, second.httpClient)
        assertNull(ApiClient.accessToken)
        assertEquals(RenderClient.DEFAULT_BASE_URL, RenderClient("rnd_other").baseUrl)
    }

    @Test
    fun `the generated constructor takes the same settings as api`() {
        val render = render()
        ServicesApi(render.baseUrl, render.httpClient).listServices()

        assertEquals("Bearer rnd_test", requests.single().header("Authorization"))
    }

    @Test
    fun `rejects an api key that cannot be a header`() {
        assertFailsWith<IllegalArgumentException> { RenderClient("bad\nkey") }
        assertFailsWith<IllegalArgumentException> { RenderClient("") }
    }

    @Test
    fun `a null list decodes as empty`() {
        // The API returns `null` from GET /workflows for an empty workspace. The generated method
        // returns a non-null List, so RenderClient turns the `null` into `[]`.
        assertEquals(emptyList(), render(body = "null").api<WorkflowsApi>().listWorkflows())
        assertEquals(emptyList(), render(body = " null\n").api<WorkflowTasksApi>().listTasks())
    }

    @Test
    fun `only a successful get has its null replaced`() {
        val error = assertFailsWith<ClientException> {
            render(404, "null").api<ServicesApi>().retrieveService("srv-missing")
        }
        assertEquals("null", (error.response as ClientError<*>).body)
    }

    @Test
    fun `declared errors throw with the status and body`() {
        val error = assertFailsWith<ClientException> {
            render(404, """{"id":"not-found","message":"not found"}""").api<ServicesApi>().retrieveService("srv-missing")
        }

        assertEquals(404, error.statusCode)
        assertEquals("""{"id":"not-found","message":"not found"}""", (error.response as ClientError<*>).body)
    }

    // render-openapi's kotlin-spec.py makes `input` free-form: the API sends either a list of
    // arguments or an object of named ones. A run that hasn't finished has `"results": null`.
    @Test
    fun `task run input decodes in both forms`() {
        for (input in listOf("[7]", """{"n":7}""")) {
            val body = """{"id":"trn-1","taskId":"tsk-1","status":"running","input":$input,"parentTaskRunId":"",
                "rootTaskRunId":"trn-1","retries":0,"attempts":[],"results":null}"""
            val run = render(body = body).api<WorkflowTasksApi>().getTaskRun("trn-1")

            assertEquals(Serializer.moshi.adapter(Any::class.java).fromJson(input), run.input)
            assertNull(run.results)
        }
    }

    @Test
    fun `an update sends only the fields that were set`() {
        // kotlin-spec.py moves schema defaults into descriptions, so leaving a field out sends nothing.
        val json = Serializer.moshi.adapter(ServicePATCH::class.java)
            .toJson(ServicePATCH(serviceDetails = ServicePATCHServiceDetails()))

        assertEquals("""{"serviceDetails":{}}""", json)
    }
}
