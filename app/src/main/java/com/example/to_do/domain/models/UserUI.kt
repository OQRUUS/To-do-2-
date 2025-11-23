package com.example.to_do.domain.models

import java.util.Date

data class UserUI (
    val id: Long,
    var title: String,
    var createdAt: Date,
    val isCompleted: Boolean = false
) {
    companion object {
        val Default = UserUI(
            id = 0,
            title = "",
            createdAt = Date()
        )
    }
}
