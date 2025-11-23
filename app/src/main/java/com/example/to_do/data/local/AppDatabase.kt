package com.example.to_do.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.to_do.data.local.models.Converters
import com.example.to_do.data.local.models.UserModel
import com.example.to_do.data.local.repository.UserRepository
import com.example.to_do.domain.models.UserUI

@Database(entities = [UserModel::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase: RoomDatabase() {

    abstract fun userDao(): UserRepository

}