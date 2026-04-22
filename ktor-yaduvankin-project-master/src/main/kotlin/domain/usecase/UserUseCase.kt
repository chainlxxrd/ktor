package com.example.domain.usecase

import com.auth0.jwt.JWTVerifier
import com.example.authentification.JwtService
import com.example.data.model.UserModel
import com.example.domain.repository.UserRepository
import org.h2.engine.User

class UserUseCase(
    private val repository: UserRepository,
    private val jwtService: JwtService,
) {
    suspend fun createUser(userModel: UserModel) = repository.insertUser(userModel = userModel)

    suspend fun findUserByEmail(email:String) = repository.getUserByEmail(email = email)

    fun getJwtVerifier(): JWTVerifier = jwtService.getVerifier()
    fun generateToken(userModel: UserModel): String = jwtService.generateToken(userModel)
}