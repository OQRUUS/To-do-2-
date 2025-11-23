package com.example.to_do.data.local.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "user")
data class UserModel(
    @PrimaryKey val id: Long,
    val title: String,
    val createdAt: Long,
    val isCompleted: Boolean = false
)
