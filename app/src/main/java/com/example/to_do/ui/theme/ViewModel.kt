package com.example.to_do.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.to_do.data.local.repositoryImpl.UserRepositoryImpl
import com.example.to_do.domain.models.UserUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject


@HiltViewModel
class TodoViewModel @Inject constructor(private val userRepositoryImpl: UserRepositoryImpl): ViewModel() {

    val state = MutableStateFlow(MainState.InitState)

    init {
        getAllUsers()
    }

    fun addUser(inputText: String) {
        viewModelScope.launch {
            if (inputText.isNotBlank()) {
                val newUser = UserUI(
                    id = System.currentTimeMillis(),
                    title = inputText,
                    createdAt = Date()
                )
                userRepositoryImpl.insertUser(newUser)
                getAllUsers()
            }
        }
    }

    fun getAllUsers() {
        viewModelScope.launch {
            userRepositoryImpl.getAllUsers().let { users ->
                state.update { it.copy(users = users) }
            }
        }
    }

    fun deleteUser(userUI: UserUI) {
        viewModelScope.launch {
            userRepositoryImpl.deleteUser(userUI).apply {
                getAllUsers()
            }
        }
    }
    fun toggleCompleted(userUI: UserUI) {
        viewModelScope.launch {
            val updatedUser = userUI.copy(isCompleted = !userUI.isCompleted)
            userRepositoryImpl.updateUser(updatedUser)
            getAllUsers()
        }
    }
}