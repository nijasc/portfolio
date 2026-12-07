package dev.nilsschlegel

import dev.nilsschlegel.blog.adapters.persistence.ExposedBlogRepository
import dev.nilsschlegel.blog.adapters.web.blogRoutes
import dev.nilsschlegel.blog.application.BlogService
import io.github.nijasc.ktor.svelte.Svelte
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable

@Serializable
data class Greeting(
    val message: String,
)

fun main() {
    val port = env("PORT")?.toInt() ?: 8080
    embeddedServer(Netty, port = port, module = Application::module).start(wait = true)
}

fun Application.module() {
    install(Svelte) {
        generateTs = true
        healthEndpoint = true
        transport {
            json()
            compression()
        }
    }
    configureErrors()
    configureDatabase()
    configureAuth()

    routing {
        get("/api/hello") {
            call.respond(Greeting("Hello from Ktor"))
        }
        get("/api/temp") {
            call.respond(
                Project(
                    thumbnailUrl = "",
                    name = "",
                    description = "",
                    descriptionLong = "",
                    tags = listOf(),
                    githubUrl = null,
                    websiteUrl = null,
                    imageUrls = emptyList(),
                ),
            )
        }
        databaseRoutes()
        authRoutes(DatabaseUserStore())
        blogRoutes(BlogService(ExposedBlogRepository()))
    }
}

@Serializable
data class Project(
    val name: String,
    val description: String,
    val descriptionLong: String,
    val thumbnailUrl: String,
    val tags: List<String>,
    val githubUrl: String?,
    val websiteUrl: String?,
    val imageUrls: List<String>,
)
