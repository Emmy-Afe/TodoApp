package afeiye.emmanuel.todos

import afeiye.emmanuel.todos.data.OfflineRepository
import afeiye.emmanuel.todos.data.ToDoDatabase
import android.app.Application

class AppContainer(): Application() {
    val itemsRepository by lazy {
        OfflineRepository(ToDoDatabase.getDatabase(this).getDao())
    }

    override fun onCreate() {
        super.onCreate()
        itemsRepository
    }
}