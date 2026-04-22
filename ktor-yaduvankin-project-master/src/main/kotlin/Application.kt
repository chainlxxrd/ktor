package com.example

import com.example.authentification.JwtService
import com.example.data.repository.GameRepositoryImpl
import com.example.data.repository.UserRepositoryImpl
import com.example.domain.usecase.GameUseCase
import com.example.domain.usecase.UserUseCase
import com.example.plugins.DatabasesFactory.initializeDatabase
import com.example.plugins.configureMonitoring
import com.example.plugins.configureRouting
import com.example.plugins.configureSecurity
import com.example.plugins.configureSerialization
import io.ktor.server.application.*
import io.ktor.server.netty.EngineMain

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {

    val jwtService = JwtService()
    val userRepository= UserRepositoryImpl()
    val gameRepository = GameRepositoryImpl()
    val userUseCase = UserUseCase(userRepository, jwtService)
    val gameUseCase = GameUseCase(gameRepository)

    configureSerialization()
    initializeDatabase()
    configureRouting(userUseCase,gameUseCase)
    configureMonitoring()
    configureSecurity(userUseCase)
}
