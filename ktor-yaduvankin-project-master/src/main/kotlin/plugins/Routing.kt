package com.example.plugins

import com.example.domain.usecase.GameUseCase
import com.example.domain.usecase.UserUseCase
import com.example.routes.userRoute
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting(userUseCase: UserUseCase, gameUseCase: GameUseCase) {

    routing {
        userRoute(userUseCase= userUseCase)
    }
}
