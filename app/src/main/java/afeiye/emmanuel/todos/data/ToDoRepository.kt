package afeiye.emmanuel.todos.data

import kotlinx.coroutines.flow.Flow

interface ToDoRepository {
    fun getAllItems(): Flow<List<ToDoItem>>

    fun getItem(id: Int): Flow<ToDoItem>

    suspend fun insert(item: ToDoItem)

    suspend fun delete(item: ToDoItem)

    suspend fun update(item: ToDoItem)
}

class OfflineRepository(private val itemDao: ToDoDao): ToDoRepository {
    override fun getAllItems(): Flow<List<ToDoItem>> = itemDao.getAllItem()

    override fun getItem(id: Int): Flow<ToDoItem> {
        return itemDao.getItem(id)
    }

    override suspend fun insert(item: ToDoItem) = itemDao.insert(item)

    override suspend fun delete(item: ToDoItem) = itemDao.delete(item)

    override suspend fun update(item: ToDoItem) = itemDao.update(item)
}