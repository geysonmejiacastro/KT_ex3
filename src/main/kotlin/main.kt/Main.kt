import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable

fun main() {

    embeddedServer(Netty, port = 8080) {

        install(ContentNegotiation) {
            json()
        }

        routing {

            // ex1
            get("/") {
                call.respondText("Server is online at Lehman College.")
            }

            // ex2
            get("/greet/{name}") {
                val n = call.parameters["name"]
                call.respondText("Hello, $n! Welcome to CMP 269.")
            }

            // ex3
            get("/grade/{studentId}") {

                val grades = mapOf("123" to 95, "456" to 82)

                val sid = call.parameters["studentId"]

                if (sid != null && grades[sid] != null) {
                    call.respondText("Grade: ${grades[sid]}")
                } else {
                    call.respond(HttpStatusCode.NotFound, "Student not found")
                }
            }

            // ex4 (static)
            staticResources("/static", "static")

            // ex5
            get("/api/stock/{symbol}") {
                val sym = call.parameters["symbol"] ?: "NA"
                val s = Stock(sym, 150.25)
                call.respond(s)
            }
        }

    }.start(wait = true)
}

@Serializable
data class Stock(val symbol: String, val price: Double)