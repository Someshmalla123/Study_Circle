package view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.circle.ui.theme.CircleTheme
import com.example.circle.ui.theme.Ink
import com.example.circle.ui.theme.Slate200
import com.example.circle.ui.theme.Slate500

private val TaskBlue = Color(0xFF3B82F6)
private val TaskBlueLight = Color(0xFFEFF6FF)
private val TaskGreen = Color(0xFF16A34A)
private val TaskRed = Color(0xFFDC2626)
private val TaskOrange = Color(0xFFEA580C)

private data class StudyTask(
    val title: String,
    val dueDate: String,
    val priority: String,
    val completed: Boolean
)

@Composable
fun TasksScreen(
    modifier: Modifier = Modifier
) {
    var showAddDialog by remember {
        mutableStateOf(false)
    }

    var taskTitle by rememberSaveable {
        mutableStateOf("")
    }

    var taskDueDate by rememberSaveable {
        mutableStateOf("")
    }

    var taskPriority by rememberSaveable {
        mutableStateOf("Medium")
    }

    var selectedFilter by rememberSaveable {
        mutableStateOf("All")
    }

    val tasks = remember {
        mutableStateListOf(
            StudyTask(
                "Read Chapter 3 notes",
                "Due today",
                "High",
                false
            ),
            StudyTask(
                "Prepare SQL examples",
                "Due tomorrow",
                "Medium",
                false
            ),
            StudyTask(
                "Review ER diagram",
                "Completed",
                "Low",
                true
            ),
            StudyTask(
                "Share practice questions",
                "Due Friday",
                "Medium",
                false
            )
        )
    }


    val filteredTasks = tasks.filter {
        when (selectedFilter) {
            "Pending" -> !it.completed
            "Completed" -> it.completed
            else -> true
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            Text(
                text = "My Tasks",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            Text(
                text = "Keep track of your study goals and deadlines.",
                fontSize = 13.sp,
                color = Slate500
            )

            // Task summary

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                TaskSummaryCard(
                    title = "Total tasks",
                    count = tasks.size.toString(),
                    color = TaskBlue,
                    modifier = Modifier.weight(1f)
                )

                TaskSummaryCard(
                    title = "Completed",
                    count = tasks.count { it.completed }.toString(),
                    color = TaskGreen,
                    modifier = Modifier.weight(1f)
                )
            }

            // Add task button

            Button(
                onClick = {
                    showAddDialog = true
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TaskBlue
                ),
                shape = RoundedCornerShape(12.dp)
            ) {

                Icon(
                    Icons.Default.Add,
                    contentDescription = null
                )

                Spacer(Modifier.width(8.dp))

                Text("Add a task")
            }

            // Filter buttons

            Text(
                text = "Your tasks",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                listOf("All", "Pending", "Completed").forEach { filter ->

                    val isSelected = selectedFilter == filter

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                if (isSelected) TaskBlue else TaskBlueLight
                            )
                            .clickable {
                                selectedFilter = filter
                            }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = filter,
                            color = if (isSelected) {
                                Color.White
                            } else {
                                TaskBlue
                            },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // Task list

            if (filteredTasks.isEmpty()) {

                Text(
                    text = "No tasks found.",
                    color = Slate500,
                    modifier = Modifier.padding(20.dp)
                )

            } else {

                filteredTasks.forEach { task ->

                    TaskCard(
                        task = task,
                        onToggle = {

                            val index = tasks.indexOf(task)

                            if (index >= 0) {
                                tasks[index] = task.copy(
                                    completed = !task.completed
                                )
                            }
                        }
                    )
                }
            }
        }

        AppBottomBar(selected = "Tasks")
    }

    // Add task dialog

    if (showAddDialog) {

        AlertDialog(
            onDismissRequest = {
                showAddDialog = false
            },

            title = {
                Text("Create a new task")
            },

            text = {

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    OutlinedTextField(
                        value = taskTitle,
                        onValueChange = {
                            taskTitle = it
                        },
                        label = {
                            Text("Task title")
                        },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = taskDueDate,
                        onValueChange = {
                            taskDueDate = it
                        },
                        label = {
                            Text("Due date")
                        },
                        singleLine = true
                    )

                    Text(
                        text = "Priority",
                        fontWeight = FontWeight.SemiBold
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {

                        listOf("Low", "Medium", "High").forEach { priority ->

                            val selected = taskPriority == priority

                            TextButton(
                                onClick = {
                                    taskPriority = priority
                                }
                            ) {
                                Text(
                                    text = priority,
                                    color = if (selected) {
                                        TaskBlue
                                    } else {
                                        Slate500
                                    },
                                    fontWeight = if (selected) {
                                        FontWeight.Bold
                                    } else {
                                        FontWeight.Normal
                                    }
                                )
                            }
                        }
                    }
                }
            },

            confirmButton = {

                TextButton(
                    enabled = taskTitle.isNotBlank(),

                    onClick = {

                        tasks.add(
                            StudyTask(
                                title = taskTitle,
                                dueDate = taskDueDate.ifBlank { "No due date" },
                                priority = taskPriority,
                                completed = false
                            )
                        )

                        taskTitle = ""
                        taskDueDate = ""
                        taskPriority = "Medium"
                        showAddDialog = false
                    }
                ) {
                    Text("Add task")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showAddDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun TaskSummaryCard(
    title: String,
    count: String,
    color: Color,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(TaskBlueLight)
            .padding(16.dp)
    ) {

        Text(
            text = title,
            fontSize = 12.sp,
            color = Slate500
        )

        Text(
            text = count,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Composable
private fun TaskCard(
    task: StudyTask,
    onToggle: () -> Unit
) {

    val shape = RoundedCornerShape(14.dp)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color.White)
            .border(1.dp, Slate200, shape)
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = if (task.completed) {
                    Icons.Default.CheckCircle
                } else {
                    Icons.Default.RadioButtonUnchecked
                },
                contentDescription = "Toggle task completion",
                tint = if (task.completed) {
                    TaskGreen
                } else {
                    Slate500
                },
                modifier = Modifier
                    .size(24.dp)
                    .clickable {
                        onToggle()
                    }
            )

            Spacer(Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = task.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (task.completed) {
                        Slate500
                    } else {
                        Ink
                    }
                )

                Text(
                    text = task.dueDate,
                    fontSize = 12.sp,
                    color = Slate500
                )
            }

            Text(
                text = if (task.completed) "Done" else task.priority,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = if (task.completed) {
                    TaskGreen
                } else {
                    when (task.priority) {
                        "High" -> TaskRed
                        "Medium" -> TaskOrange
                        else -> TaskGreen
                    }
                }
            )
        }
    }
}

@Preview(name = "Tasks Screen", showSystemUi = true)
@Composable
fun TasksScreenPreview() {
    CircleTheme {
        TasksScreen()
    }
}