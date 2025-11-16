package afeiye.emmanuel.todos.ui.screen

import afeiye.emmanuel.todos.AppContainer
import afeiye.emmanuel.todos.data.ToDoItem
import afeiye.emmanuel.todos.data.ToDoRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class MyViewModel(private val toDoRepository: ToDoRepository): ViewModel() {
    val uiState: StateFlow<ListUiState> = toDoRepository.getAllItems().map {
        ListUiState(it.map { item ->
            UiState( item.id, item.name, item.isCompleted)
        })
    }.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(1_000L),
            ListUiState()
        )

    suspend fun addItem(string: String) {
        toDoRepository.insert(ToDoItem(name = string, isCompleted = false))
    }

    suspend fun updateItem(uiState: UiState) {
        val currentItem = uiState.toToDoItem()
        toDoRepository.update(currentItem.copy(isCompleted = !currentItem.isCompleted))
    }

    suspend fun deleteItem(uiState: UiState) {
        val currentItem = uiState.toToDoItem()
        toDoRepository.delete(currentItem)
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this [APPLICATION_KEY] as AppContainer)
                val toDoRepository = application.itemsRepository
                MyViewModel(toDoRepository)
            }
        }
    }
}

data class ListUiState(val list: List<UiState> = listOf())

data class UiState(
    val id: Int,
    val toDoTitle: String,
    val isChecked: Boolean
) {
    fun toToDoItem(): ToDoItem = ToDoItem(id = id, name = toDoTitle, isCompleted = isChecked)
}