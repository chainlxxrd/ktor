package com.example.data.repository

import com.example.data.model.GameModel
import com.example.data.model.tables.GameTable
import com.example.data.model.tables.GameTable.descriptionGame
import com.example.data.model.tables.GameTable.id
import com.example.data.model.tables.GameTable.titleGame
import com.example.data.model.tables.GameTable.type
import com.example.domain.repository.GameRepository
import com.example.plugins.DatabasesFactory.dbQuery
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.update

class GameRepositoryImpl: GameRepository {
    override suspend fun addGame(game: GameModel) {
        dbQuery {
            GameTable.insert { table ->
                table[titleGame]=game.titleGame
                table[descriptionGame]=game.descriptionGame
                table[type]=game.type
            }
        }
    }

    override suspend fun getAllGames(): List<GameModel> {
        return dbQuery {
            GameTable.selectAll().mapNotNull {
                rowToGame(it)
            }
        }
    }

    override suspend fun updateGame(game: GameModel, id: Int) {
        dbQuery {
            GameTable.update({ GameTable.id.eq(game.id) }) { table ->
                table[titleGame]=game.titleGame
                table[descriptionGame]=game.descriptionGame
                table[type]=game.type

            }
        }
    }

    override suspend fun deleteGame(gameId: Int) {
        dbQuery {
            GameTable.deleteWhere { GameTable.id.eq(gameId) }
        }
    }


    private fun rowToGame(row: ResultRow?): GameModel? {
        if (row == null) return null
        return GameModel(
            id = row[id],
            titleGame = row[titleGame],
            descriptionGame = row[descriptionGame],
            type = row[type],

        )
    }

}