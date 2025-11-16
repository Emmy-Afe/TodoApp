package afeiye.emmanuel.todos.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "toDoItems")
data class ToDoItem (
    @PrimaryKey(true)
    val id: Int = 0,
    val name: String,
    val isCompleted: Boolean
)