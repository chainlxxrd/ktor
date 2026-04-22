package com.example.data.model.requests

import com.example.data.model.RoleModel
import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequests(
    val email: String,
    val username: String,
    val password: String,
    val phone: String,
    val schoolNumber: Int,
    val isActive: Boolean = false,
    val role: String,
)