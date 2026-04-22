package com.example.data.model.tables

import org.jetbrains.exposed.sql.Column
import org.jetbrains.exposed.sql.Table

object GameTable: Table() {
    val id: Column<Int> = integer("gameId")
    val titleGame: Column<String> = varchar("title", 50)
    val descriptionGame: Column<String> = varchar("description", 255)
    val type: Column<String> = varchar("type", 50)

    override val primaryKey = PrimaryKey(id)

}