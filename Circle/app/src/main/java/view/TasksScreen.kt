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

}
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