package com.example.data.model.tables

import  org.jetbrains.exposed.sql.Column
import  org.jetbrains.exposed.sql.Table

object UserTable: Table("user") {
    val id: Column<Int> = integer("id").autoIncrement()
    val email: Column<String> = varchar("email", 50)
    val username: Column<String> = varchar("username", 50).uniqueIndex()
    val password: Column<String> = varchar("password", 50)
    val phone: Column<String> = varchar("phone", 11).uniqueIndex()
    val role: Column<String> = varchar("role", 20)
    val isActive: Column<Boolean> = bool("isActive")
     val schoolNumber: Column<Int> = integer("school")

    override val primaryKey = PrimaryKey(id)

}