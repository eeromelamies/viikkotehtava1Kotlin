package domain.viikkotehtava1

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import domain.viikkotehtava1.domain.Task
import androidx.compose.material3.Button
import androidx.compose.runtime.*

@Composable
fun HomeScreen(
    tasks: List<Task>,
    addTask: () -> Unit,
    onToggleDone: (Int) -> Unit,
    onFilter: (Boolean) -> Unit,
    onSort: () -> Unit,
    modifier: Modifier = Modifier,
) {

    var showDone by remember { mutableStateOf(false) }

    LazyColumn(modifier = modifier) {

        item {

            Button(
                onClick = { addTask() },
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Add task")
            }

            Button(
                onClick = {
                    showDone = !showDone
                    onFilter(showDone)
                },
                modifier = Modifier.padding(8.dp)
            ) {
                Text(if (showDone) "Show undone" else "Show done")
            }

            Button(
                onClick = { onSort() },
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Sort by due date")
            }

        }

        items(tasks) { task ->

            if (task.done == showDone) {
                Text(
                    text = "${task.id}. ${task.title}",
                    modifier = Modifier.padding(8.dp)
                )

                Button(
                    onClick = { onToggleDone(task.id) },
                    modifier = Modifier.padding(8.dp)
                ) {
                    Text(if (task.done) "Undo" else "Done")
                }
            }
        }
    }
}







