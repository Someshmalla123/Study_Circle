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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Schedule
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.circle.ui.theme.CircleTheme
import com.example.circle.ui.theme.Ink
import com.example.circle.ui.theme.Slate200
import com.example.circle.ui.theme.Slate500
import com.example.circle.ui.theme.Slate700

private val CalendarBlue = Color(0xFF3B82F6)
private val CalendarBlueLight = Color(0xFFEFF6FF)
private val CalendarBlueBorder = Color(0xFFBFDBFE)

private data class CalendarSession(
    val day: Int,
    val title: String,
    val time: String,
    val location: String
)

@Composable
fun CalendarScreen(
    modifier: Modifier = Modifier
) {
    var selectedDay by rememberSaveable {
        mutableStateOf(18)
    }

    var showAddDialog by remember {
        mutableStateOf(false)
    }

    var sessionTitle by rememberSaveable {
        mutableStateOf("")
    }

    var sessionTime by rememberSaveable {
        mutableStateOf("")
    }

    var sessionLocation by rememberSaveable {
        mutableStateOf("")
    }

    val sessions = remember {
        mutableStateListOf(
            CalendarSession(
                18,
                "Algorithms group revision",
                "2:00 PM",
                "Room 204"
            ),
            CalendarSession(
                18,
                "Project discussion",
                "5:00 PM",
                "Online"
            ),
            CalendarSession(
                20,
                "Database revision",
                "4:00 PM",
                "Library"
            )
        )
    }

