package com.example.data.model

import com.example.utils.Constants

enum class RoleModel {
    ADMIN,
    TEACHER,
    SCHOOL_MAN,
}

fun String.getRoleModel(): RoleModel {
    return when (this) {
        Constants.Role.ADMIN -> RoleModel.ADMIN
        Constants.Role.TEACHER -> RoleModel.TEACHER
        else -> RoleModel.SCHOOL_MAN

    }
}

fun RoleModel.getStringByRole():String{
    return when (this) {
        RoleModel.ADMIN -> Constants.Role.ADMIN
        RoleModel.TEACHER -> Constants.Role.TEACHER
        else -> Constants.Role.STUDENT_MAN
    }
}