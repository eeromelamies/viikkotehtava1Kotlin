package domain.viikkotehtava1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import domain.viikkotehtava1.domain.mockTodos
import domain.viikkotehtava1.domain.toggleDone
import domain.viikkotehtava1.domain.filterByDone
import domain.viikkotehtava1.ui.theme.Viikkotehtava1Theme
import androidx.compose.runtime.setValue
import domain.viikkotehtava1.domain.Task
import domain.viikkotehtava1.domain.addTask
import domain.viikkotehtava1.domain.sortByDueDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Viikkotehtava1Theme {

                val allTasks = remember { mutableStateListOf<Task>().apply { addAll(mockTodos) } }
                var tasks by remember { mutableStateOf(mockTodos) }
                var showDone by remember { mutableStateOf<Boolean?>(null) }
                var sortAscending by remember { mutableStateOf(true) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        tasks = tasks,
                        onToggleDone = { id ->
                            val updated = toggleDone(allTasks.toList(), id)
                            allTasks.clear()
                            allTasks.addAll(updated)
                            tasks = if (showDone == null) updated else filterByDone(updated, showDone!!)
                        },
                        addTask = {
                            val newTask = Task(
                                id = tasks.size + 1,
                                title = "New task",
                                description = "Added by button",
                                priority = 1,
                                dueDate = "2026-01-20",
                                done = false
                            )
                            tasks = addTask(tasks, newTask)
                            allTasks.add(newTask)
                        },
                        onFilter = { done ->
                            tasks = filterByDone(allTasks, done)
                            showDone = done
                        },
                        onSort = {
                            tasks = if (sortAscending) {
                                sortByDueDate(tasks)
                            } else {
                                tasks.sortedBy { it.id }
                            }
                            sortAscending = !sortAscending
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}








