package com.example.to_do.data.mapper

import com.example.to_do.data.local.models.UserModel
import com.example.to_do.domain.models.UserUI
import java.util.Date

fun UserModel.toUi(): UserUI {
    return UserUI (id = id, title = title, createdAt = Date(createdAt), isCompleted = isCompleted)
}

fun UserUI.toModel(): UserModel {
    return UserModel(id = id, title = title, createdAt = createdAt.time, isCompleted = isCompleted)
}