package com.example.to_do.ui.theme

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.to_do.Todo
import java.sql.Date
import java.time.Instant

object TodoManager {
    private val todoList = mutableListOf<Todo>()
    fun getAllToDo(): List<Todo>{
        return todoList
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun addTodo(title: String){
        todoList.add(Todo(System.currentTimeMillis().toInt(),title, Date.from(Instant.now())))
    }

    fun deleteTodo(id: Int){
        todoList.removeIf {
            it.id == id
        }
    }
}