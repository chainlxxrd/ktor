package com.example.data.model

data class UserModel(
    val id: Int,
    val username: String,
    val password: String,
    val email: String,
    val phone: String,
    val schoolNumber: Int,
    val isActive: Boolean = false,
    val role: RoleModel,
)