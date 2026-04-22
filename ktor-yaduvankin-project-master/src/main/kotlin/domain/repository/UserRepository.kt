package com.example.domain.repository

import com.example.data.model.UserModel
import org.h2.engine.User

interface UserRepository {
    suspend fun getUserByEmail(email: String): UserModel?

    suspend fun insertUser(userModel: UserModel)
}