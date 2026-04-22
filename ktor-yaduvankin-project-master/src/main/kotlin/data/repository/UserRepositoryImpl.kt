package com.example.data.repository

import com.example.data.model.UserModel
import com.example.data.model.getRoleModel
import com.example.data.model.getStringByRole
import com.example.data.model.tables.UserTable
import com.example.domain.repository.UserRepository
import com.example.plugins.DatabasesFactory.dbQuery
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select

class UserRepositoryImpl: UserRepository {
    override suspend fun getUserByEmail(email: String): UserModel? {
        return dbQuery {
            UserTable.select(UserTable.email.eq(email)).map { rowToUser(row = it) }.singleOrNull()
        }
    }

    override suspend fun insertUser(user: UserModel) {
        dbQuery {
            UserTable.insert { table ->
                table[email] = user.email
                table[username] = user.username
                table[password] = user.password
                table[isActive] = user.isActive
                table[phone] = user.phone
                table[schoolNumber] = user.schoolNumber
                table[role] = user.role.getStringByRole()
            }
        }
    }
    private fun rowToUser(row: ResultRow?): UserModel? {
        if (row == null) {
            return null
        }
        return UserModel(
            id = row[UserTable.id],
            email = row[UserTable.email],
            username = row[UserTable.username],
            password = row[UserTable.password],
            isActive = row[UserTable.isActive],
            phone = row[UserTable.phone],
            schoolNumber = row[UserTable.schoolNumber],
            role = row[UserTable.role].getRoleModel(),
        )
    }
}
