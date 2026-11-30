package game.core.routes

import encore.fancam.Fancam
import encore.route.RouteHandler
import encore.route.guard.NoAuthGuard
import encore.route.handle
import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.response.respondFile
import io.ktor.server.response.respondText
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import java.io.File

class GameRoutes : RouteHandler {
    override fun Route.install() {
        get("/DF2D.swf") {
            call.respondFile(File("assets/DF2D.swf"))
        }
        get("/DeadFrontierOnline_secure.swf") {
            call.respondFile(File("assets/DeadFrontierOnline_secure.swf"))
        }
        get("/server.txt") {
            // skip server.txt and hardcode server IP and port in client
            call.respond(HttpStatusCode.OK)
        }
        get("/sounds/{name}") {
            val name = call.pathParameters["name"] ?: return@get
            call.respondFile(File("assets/sounds/$name"))
        }
        get("/game/{name}") {
            val name = call.pathParameters["name"] ?: return@get
            call.respondFile(File("assets/game/$name"))
        }
        post("get_values.php") {
            handle(call, NoAuthGuard) {
                val data = mapOf(
                    "df_cash" to 10_000,
                    "df_minioutpost" to 0,
                    "df_positionx" to 10,
                    "df_positiony" to 10,
                    "df_positionz" to 0,
                    "df_itemgen1_type" to "beretta800",
                    "df_itemgen1_quantity" to "1",
                    "df_partner" to "1"
                )
                call.respondText(data.toVars())
            }
        }
        post("password_check.php") {
            handle(call, NoAuthGuard) {
                call.respondText("&stamp=1")
            }
        }
        post("dfdata/get_allstats.php") {
            handle(call, NoAuthGuard) {
                call.respondFile(File("assets/allstats.txt"))
            }
        }
        post("hunger.php") {
            handle(call, NoAuthGuard) {
                call.respondText("&hunger_connection_good=1")
            }
        }
        post("doubledanger.php") {
            handle(call, NoAuthGuard) {
                call.respondText("&doubledanger_connection_good=1")
            }
        }
        post("dfdata/get_interior.php") {
            handle(call, NoAuthGuard) {
                Fancam.warn { "Unhandled get_interior.php" }
                call.respond(HttpStatusCode.NotFound)
            }
        }

        post("dfdata/get_areas.php") {
            handle(call, NoAuthGuard) {
                Fancam.debug { "dfdata/get_areas.php" }
                call.respond(HttpStatusCode.OK)
            }
        }
        post("gameplay.php") {
            handle(call, NoAuthGuard) {
                Fancam.debug { "gameplay.php" }
                call.respond(HttpStatusCode.OK)
            }
        }
    }
}

fun Map<String, Any>.toVars(): String {
    val vars = StringBuilder()
    for ((k, v) in this) {
        vars.append("&$k=$v")
    }
    return vars.toString()
}
