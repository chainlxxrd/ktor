package com.example.plugins

import com.example.authentification.JwtService
import com.example.data.repository.UserRepositoryImpl
import com.example.data.model.RoleModel
import com.example.data.model.UserModel
import com.example.domain.usecase.UserUseCase
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.plugins.calllogging.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.coroutines.runBlocking
import org.jetbrains.exposed.sql.*
import org.slf4j.event.*

fun Application.configureSecurity(userUseCase: UserUseCase) {



    authentication {
        jwt("auth-jwt") {
            verifier(userUseCase.getJwtVerifier())
            realm = "Service server"
            validate {
                val payload = it.payload
                val email = payload.getClaim("email").asString()
                val user = userUseCase.findUserByEmail(email = email)

                user
            }

        }
    }
}
