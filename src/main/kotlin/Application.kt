package dev.nilsschlegel

import dev.nilsschlegel.blog.adapters.persistence.ExposedBlogRepository
import dev.nilsschlegel.blog.adapters.web.blogRoutes
import dev.nilsschlegel.blog.application.BlogService
import io.github.nijasc.ktor.svelte.Svelte
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import kotlinx.serialization.Serializable
import kotlin.time.Clock
import kotlin.time.Instant
import kotlin.uuid.Uuid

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
        get("/api/temp2") {
            call.respond(
                BlogPost(
                    title = "",
                    description = "",
                    publishedAt = Clock.System.now(),
                    thumbnailUrl = "",
                    id = Uuid.random()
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

@Serializable
data class BlogPost(
    val id: Uuid,
    val title: String,
    val description: String,
    val thumbnailUrl: String,
    val publishedAt: Instant
)
