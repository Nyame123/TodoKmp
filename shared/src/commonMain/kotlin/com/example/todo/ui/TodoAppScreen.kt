package com.example.todo.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.todo.resources.Res
import com.example.todo.resources.add
import com.example.todo.resources.delete_task
import com.example.todo.resources.enter_new_task
import com.example.todo.ui.theme.AppColors
import com.example.todo.ui.theme.Dimens
import com.example.todo.viewModel.TodoViewModel
import org.jetbrains.compose.resources.stringResource

@Composable
fun TodoAppScreen(viewModel: TodoViewModel = remember { TodoViewModel() }) {
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()
    var textInput by remember { mutableStateOf("") }
    Scaffold(
        containerColor = AppColors.CardBackgroundDark
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues).padding(Dimens.PaddingMedium)) {
            // Task Input Section
            Row(
                modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = textInput,
                    onValueChange = { textInput = it },
                    placeholder = { Text(stringResource(Res.string.enter_new_task)) },
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(Dimens.PaddingSmall))
                Button(onClick = {
                    viewModel.addTask(textInput)
                    textInput = ""
                }) {
                    Text(stringResource(Res.string.add))
                }
            }

            Spacer(modifier = Modifier.height(Dimens.PaddingMedium))

            // Task List Section
            LazyColumn {
                items(tasks, key = { it.id }) { task ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = Dimens.PaddingSmall / 2),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = task.isCompleted,
                            onCheckedChange = { viewModel.toggleTaskCompletion(task.id) })
                        Text(
                            text = task.title,
                            modifier = Modifier.weight(1f),
                            color = AppColors.TextWhite,
                            textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                        )
                        IconButton(onClick = { viewModel.deleteTask(task.id) }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = stringResource(Res.string.delete_task),
                                tint = AppColors.TextGray
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
@Preview
fun TodoAppScreenPreview() {
    TodoAppScreen()
}
