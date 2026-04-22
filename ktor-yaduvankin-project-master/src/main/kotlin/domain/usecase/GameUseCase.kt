package com.example.domain.usecase

import com.example.data.model.UserModel
import com.example.data.model.GameModel
import com.example.domain.repository.GameRepository

class GameUseCase(
    private val gameRepository: GameRepository
) {
    suspend fun addGame(game: GameModel) {
        gameRepository.addGame(game = game)
    }
    suspend fun deleteGame(gameId: Int) {
        gameRepository.deleteGame(gameId = gameId)
    }
    suspend fun getAllGames(): List<GameModel> {
        return gameRepository.getAllGames()
    }
    suspend fun updateGame(game: GameModel,id: Int) {
        gameRepository.updateGame(game = game,id = id)
    }
}