package afeiye.emmanuel.todos.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ToDoDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(item: ToDoItem)

    @Update
    suspend fun update(item: ToDoItem)

    @Delete
    suspend fun delete(item: ToDoItem)

    @Query("SELECT * from TODOITEMS WHERE id = :id")
    fun getItem(id: Int): Flow<ToDoItem>

    @Query("Select * from todoitems Order by id")
    fun getAllItem(): Flow<List<ToDoItem>>
}