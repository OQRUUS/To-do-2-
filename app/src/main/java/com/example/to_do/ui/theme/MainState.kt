package com.example.to_do.ui.theme

import com.example.to_do.domain.models.UserUI

data class MainState (
    val users: List<UserUI>,
    val tempAddUserUI: UserUI?
) {
    companion object {
        val InitState = MainState(
            users = emptyList(),
            tempAddUserUI = null
        )
    }
}
