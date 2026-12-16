// Lists every service in the workspaces the key can see, following the cursor across pages.
// Read-only. Run with: RENDER_API_KEY=rnd_… ./gradlew runExample

import io.github.amalgamatedtools.render.RenderClient
import io.github.amalgamatedtools.render.apis.ServicesApi

fun main() {
    val apiKey = System.getenv("RENDER_API_KEY") ?: error("Set RENDER_API_KEY")
    val services = RenderClient(apiKey).api<ServicesApi>()

    var cursor: String? = null
    do {
        val page = services.listServices(limit = 100, cursor = cursor)
        page.forEach { println("${it.service.id}  ${it.service.type}  ${it.service.name}") }
        cursor = page.lastOrNull()?.cursor
    } while (page.size == 100)
}
