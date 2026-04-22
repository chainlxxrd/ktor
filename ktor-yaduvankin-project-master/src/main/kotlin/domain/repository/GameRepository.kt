package com.example.domain.repository

import com.example.data.model.GameModel
import org.h2.engine.User

interface GameRepository {
    suspend fun  addGame(game: GameModel)
    suspend fun getAllGames(): List<GameModel>
    suspend fun updateGame(game: GameModel, id: Int)
    suspend fun deleteGame(gameId:Int)
}