package com.example.to_do.data.local.repository

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.to_do.data.local.models.UserModel

@Dao
interface UserRepository {
    @Insert
    suspend fun insertUser(userModel: UserModel)

    @Query("SELECT * FROM user")
    suspend fun getAllUsers(): List<UserModel>

    @Delete
    suspend fun deleteUser(userModel: UserModel)

    @Update
    suspend fun update(userModel: UserModel)
}