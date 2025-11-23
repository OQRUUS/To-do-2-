package com.example.to_do.data.local.repositoryImpl

import com.example.to_do.data.local.repository.UserRepository
import com.example.to_do.data.mapper.toModel
import com.example.to_do.data.mapper.toUi
import com.example.to_do.domain.models.UserUI
import javax.inject.Inject

class  UserRepositoryImpl @Inject constructor(private val userRepository: UserRepository) {

    suspend fun getAllUsers(): List<UserUI> {
        return userRepository.getAllUsers().map { it.toUi() }
    }

    suspend fun insertUser(user: UserUI) {
        userRepository.insertUser(user.toModel())
    }


    suspend fun deleteUser(user: UserUI) {
        userRepository.deleteUser(user.toModel())
    }

    suspend fun updateUser(userUI: UserUI) {
        userRepository.update(userUI.toModel())
    }
}