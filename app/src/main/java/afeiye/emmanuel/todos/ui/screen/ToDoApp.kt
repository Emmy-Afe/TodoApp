package afeiye.emmanuel.todos.ui.screen


import afeiye.emmanuel.todos.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch


@Composable
fun ToDoApp(
    viewModel: MyViewModel = viewModel(factory = MyViewModel.Factory)
) {
    var showDialog by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    val uiState = viewModel.uiState.collectAsState().value.list

    Scaffold(
        Modifier.fillMaxSize(), floatingActionButton = {
            FloatingActionButton({showDialog = true}) {
                Text("+", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
        }
    ) { innerPadding ->
        LazyColumn(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            if (uiState.isNotEmpty()) {
                items(uiState) { item ->
                    ToDo(
                        item.isChecked,item.toDoTitle,
                        {
                            coroutineScope.launch {
                                viewModel.updateItem(item)
                            }
                        },
                        {
                            coroutineScope.launch {
                                viewModel.deleteItem(item)
                            }
                        },
                         Modifier.padding(8.dp)
                    )
                }
            }
        }

        if (uiState.isEmpty()) {
            EmptyScreen(Modifier.fillMaxSize()
                .padding(innerPadding))
        }
    }

    if(showDialog) {
        CreateToDoItem({showDialog = false}, {
            coroutineScope.launch {
                viewModel.addItem(it)
            }
            showDialog = false
        })
    }
}

@Composable
fun CreateToDoItem(
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    Dialog(onDismiss) {
        Card {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Add New Item",
                    style = MaterialTheme.typography.titleLarge
                )

                var textInput by remember { mutableStateOf("") }

                OutlinedTextField(
                    textInput,
                    { textInput = it },
                    label = { Text("Item Name") }
                )

                Row(
                    Modifier.fillMaxWidth(),
                    Arrangement.SpaceBetween
                ) {
                    TextButton(onDismiss) { Text("Cancel") }
                    TextButton({onSave(textInput)}) { Text("Save") }
                }
            }
        }
    }
}

@Composable
fun ToDo(
    isChecked: Boolean,
    toDoTitle: String,
    onCheckClicked: (Boolean) -> Unit,
    onDeleteIconClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isLongPressed by remember { mutableStateOf(false) }

    Card(modifier) {
        Column(
            Modifier
                .padding(8.dp)
                .clickable {
                    isLongPressed = !isLongPressed
                }
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                Arrangement.spacedBy(8.dp),
                Alignment.CenterVertically
            ) {
                Checkbox(isChecked, onCheckClicked)
                Text(toDoTitle, fontSize = 24.sp)
            }

            if(isLongPressed) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    Arrangement.SpaceBetween
                ) {
                    Text(stringResource(R.string.delete), fontSize = 18.sp)
                    Image(
                        painterResource(R.drawable.baseline_delete_24),
                        stringResource(R.string.delete_icon),
                        Modifier.clickable(onClick = onDeleteIconClicked)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun EmptyScreen(modifier: Modifier = Modifier) {
    Box(
        modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Empty ToDo List",
            fontSize = 48.sp, textAlign = TextAlign.Center)
    }
}

@Preview
@Composable
fun MyPreview() {
    ToDo(true, "Get Home",
        {}, {})
}
