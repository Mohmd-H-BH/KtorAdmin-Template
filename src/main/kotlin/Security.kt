package ir.amirreza

import ir.amirroid.ktoradmin.authentication.KtorAdminPrincipal
import ir.amirroid.ktoradmin.authentication.ktorAdminFormAuth
import ir.amirroid.ktoradmin.authentication.ktorAdminTokenAuth
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import ir.amirreza.data.services.TokenService
import ir.amirroid.ktoradmin.models.forms.LoginFiled
import org.jetbrains.exposed.sql.Database

fun Application.configureSecurity(database: Database) {
    val tokenService = TokenService(database)
    install(Authentication) {
        ktorAdminTokenAuth("admin-token") {
            validateForm { credentials ->
                tokenService.getTokenWithUsernameAndPassword(
                    credentials["username"] ?: return@validateForm null,
                    credentials["password"] ?: return@validateForm null,
                )
            }

            validateToken { token ->
                tokenService.getUserPrincipalWithToken(token)
            }
        }

        ktorAdminFormAuth(name = "admin") {
            validate { credentials ->
                if (credentials["username"] == "admin" && credentials["password"] == "password") {
                    KtorAdminPrincipal("Amirreza", roles = listOf("admin"))
                } else null
            }
        }
    }
}

val loginFields = listOf(
    LoginFiled(
        "username",
        "username",
        autoComplete = "username"
    ),
    LoginFiled(
        "password",
        "password",
        type = "password",
        autoComplete = "password"
    ),
)