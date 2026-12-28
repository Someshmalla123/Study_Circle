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

    val weekdays = listOf(
        "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"
    )

    val calendarDays = (1..30).toList()

    val selectedSessions = sessions.filter {
        it.day == selectedDay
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
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // Screen heading

            Text(
                text = "Calendar",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            Text(
                text = "Manage your study sessions and schedule.",
                fontSize = 13.sp,
                color = Slate500
            )

            // Calendar container

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color.White)
                    .border(
                        1.dp,
                        Slate200,
                        RoundedCornerShape(18.dp)
                    )
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {

                // Month heading

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Column {
                        Text(
                            text = "November 2026",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = Ink
                        )

                        Text(
                            text = "Your monthly schedule",
                            fontSize = 12.sp,
                            color = Slate500
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(CalendarBlueLight),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarMonth,
                            contentDescription = "Calendar",
                            tint = CalendarBlue
                        )
                    }
                }

                // Weekday headings

                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    weekdays.forEach { day ->
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = day,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Slate500
                            )
                        }
                    }
                }

                // Calendar date grid
                // November 2026 starts on Sunday.

                val allDays = listOf(0) + calendarDays

                allDays.chunked(7).forEach { week ->

                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        week.forEach { day ->

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(3.dp)
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (day == selectedDay) {
                                            CalendarBlue
                                        } else {
                                            Color.Transparent
                                        }
                                    )
                                    .clickable(enabled = day != 0) {
                                        selectedDay = day
                                    },
                                contentAlignment = Alignment.Center
                            ) {

                                if (day != 0) {

                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {

                                        Text(
                                            text = day.toString(),
                                            fontSize = 13.sp,
                                            fontWeight = if (day == selectedDay) {
                                                FontWeight.Bold
                                            } else {
                                                FontWeight.Normal
                                            },
                                            color = if (day == selectedDay) {
                                                Color.White
                                            } else {
                                                Ink
                                            }
                                        )

                                        if (sessions.any { it.day == day }) {
                                            Box(
                                                modifier = Modifier
                                                    .padding(top = 2.dp)
                                                    .size(4.dp)
                                                    .clip(RoundedCornerShape(50))
                                                    .background(
                                                        if (day == selectedDay) {
                                                            Color.White
                                                        } else {
                                                            CalendarBlue
                                                        }
                                                    )
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Fill empty cells in the final week.

                        repeat(7 - week.size) {
                            Spacer(
                                modifier = Modifier
                                    .weight(1f)
                                    .size(38.dp)
                            )
                        }
                    }
                }
            }

            // Selected date heading

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {
                    Text(
                        text = "November $selectedDay",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Ink
                    )

                    Text(
                        text = "Scheduled study sessions",
                        fontSize = 12.sp,
                        color = Slate500
                    )
                }

                Button(
                    onClick = {
                        showAddDialog = true
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CalendarBlue
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        modifier = Modifier.size(17.dp)
                    )

                    Spacer(Modifier.width(4.dp))

                    Text(
                        text = "Add session",
                        fontSize = 12.sp
                    )
                }
            }

            // Sessions list

            if (selectedSessions.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(CalendarBlueLight)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No sessions scheduled for this day.",
                        fontSize = 13.sp,
                        color = Slate500
                    )
                }

            } else {

                selectedSessions.forEach { session ->

                    CalendarSessionCard(session)
                }
            }

            Spacer(Modifier.height(8.dp))
        }

        AppBottomBar(selected = "Calendar")
    }

    // Add session dialog

    if (showAddDialog) {

        AlertDialog(
            onDismissRequest = {
                showAddDialog = false
            },

            title = {
                Text("Add study session")
            },

            text = {

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    OutlinedTextField(
                        value = sessionTitle,
                        onValueChange = {
                            sessionTitle = it
                        },
                        label = {
                            Text("Session title")
                        },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = sessionTime,
                        onValueChange = {
                            sessionTime = it
                        },
                        label = {
                            Text("Time (e.g. 3:00 PM)")
                        },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = sessionLocation,
                        onValueChange = {
                            sessionLocation = it
                        },
                        label = {
                            Text("Location")
                        },
                        singleLine = true
                    )
                }
            },

            confirmButton = {

                TextButton(
                    enabled = sessionTitle.isNotBlank() &&
                            sessionTime.isNotBlank(),

                    onClick = {

                        sessions.add(
                            CalendarSession(
                                day = selectedDay,
                                title = sessionTitle,
                                time = sessionTime,
                                location = if (sessionLocation.isBlank()) {
                                    "Not specified"
                                } else {
                                    sessionLocation
                                }
                            )
                        )

                        sessionTitle = ""
                        sessionTime = ""
                        sessionLocation = ""
                        showAddDialog = false
                    }
                ) {
                    Text("Add")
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
private fun CalendarSessionCard(
    session: CalendarSession
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .border(
                1.dp,
                CalendarBlueBorder,
                RoundedCornerShape(14.dp)
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CalendarBlueLight),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Schedule,
                    contentDescription = "Session",
                    tint = CalendarBlue
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = session.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Ink
                )

                Text(
                    text = "November ${session.day}, 2026",
                    fontSize = 12.sp,
                    color = Slate500
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            Text(
                text = session.time,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = CalendarBlue
            )

            Text(
                text = session.location,
                fontSize = 12.sp,
                color = Slate700
            )
        }
    }
}

@Preview(name = "Calendar Screen", showSystemUi = true)
@Composable
fun CalendarScreenPreview() {
    CircleTheme {
        CalendarScreen()
    }
}
