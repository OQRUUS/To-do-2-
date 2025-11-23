package com.example.to_do

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.to_do.domain.models.UserUI
import com.example.to_do.ui.theme.TodoViewModel
import java.text.SimpleDateFormat
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Screen(viewModel: TodoViewModel) {
    Image(
        painter = painterResource(id = R.drawable.nigth),
        contentDescription = "im1",
        modifier = Modifier
            .fillMaxSize()
            .alpha(0.8f),
        contentScale = ContentScale.FillBounds
    )

    val state by viewModel.state.collectAsState()
    val statika = remember { mutableStateOf(false) }
    var inputText by remember {
        mutableStateOf("")
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.systemBars)
            .padding(horizontal = 10.dp)
            .padding(top = 48.dp)
    ) {
        if (state.users.isEmpty()) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                text = "No items yet",
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        else {
            LazyColumn {
                items(state.users) { user ->
                    TodoItem(userUi = user, viewModel)
                }
            }
        }
            IconButton(onClick = {statika.value = true}, modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Button Add",
                    modifier = Modifier.size(48.dp)
                )
            }
            if (statika.value) {
                Column(modifier = Modifier.fillMaxSize(),horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center) {
                    AlertDialog(
                        onDismissRequest = {statika.value = false},
                        title = {
                            OutlinedTextField(
                                value = inputText,
                                onValueChange = { inputText = it },
                                textStyle = TextStyle(color = MaterialTheme.colorScheme.onSurface)
                            )
                        }
                        ,
                        confirmButton = {
                            IconButton(onClick = {viewModel.addUser(inputText)
                                inputText = ""
                                statika.value = false
                            }) {
                                Icon(
                                    imageVector = Icons.Filled.Done,
                                    contentDescription = "Add"
                                )
                            }
                        },
                        dismissButton = {
                            IconButton(onClick = {statika.value = false}) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "Close"
                                )
                            }
                        }
                    )
                }
            }
        }
    }

@Composable
private fun TodoItem(userUi: UserUI, viewModel: TodoViewModel) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clip(RoundedCornerShape(16.dp))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = userUi.isCompleted,
            onCheckedChange = { newValue ->
                viewModel.toggleCompleted(userUi)
            },
            colors = CheckboxDefaults.colors(
                checkedColor = Color.Green,
                uncheckedColor = MaterialTheme.colorScheme.onSurface
            )
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp)
        ) {
            Text(
                text = SimpleDateFormat("HH:mm a, dd/M", Locale.ENGLISH).format(userUi.createdAt),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = userUi.title,
                fontSize = 20.sp,
                color = if (userUi.isCompleted) Color.Green else MaterialTheme.colorScheme.onSurface,
                textDecoration = if (userUi.isCompleted) TextDecoration.LineThrough else TextDecoration.None
            )
        }

        IconButton(onClick = { viewModel.deleteUser(userUi) }) {
            Icon(
                painter = painterResource(id = R.drawable.butom),
                contentDescription = "Delete",
            )
        }
    }
}
