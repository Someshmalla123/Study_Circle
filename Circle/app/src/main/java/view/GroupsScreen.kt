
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
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.circle.ui.theme.Slate700

private val GroupsBlue = Color(0xFF3B82F6)
private val GroupsBlueLight = Color(0xFFEFF6FF)

private data class StudyGroup(
    val name: String,
    val members: Int,
    val upcomingSessions: Int,
    val subject: String
)

@Composable
fun GroupsScreen(
    modifier: Modifier = Modifier,
    onGroupClick: (String) -> Unit = {}
) {
    var searchText by rememberSaveable { mutableStateOf("") }
    var showJoinDialog by remember { mutableStateOf(false) }
    var showCreateDialog by remember { mutableStateOf(false) }
    var groupCode by rememberSaveable { mutableStateOf("") }
    var newGroupName by rememberSaveable { mutableStateOf("") }

    val groups = remember {
        listOf(
            StudyGroup("Database Study Team", 6, 2, "Database Management"),
            StudyGroup("Web Development", 4, 1, "Web Technologies"),
            StudyGroup("Exam Preparation", 8, 0, "General Revision")
        )
    }

    val filteredGroups = groups.filter {
        it.name.contains(searchText, ignoreCase = true) ||
                it.subject.contains(searchText, ignoreCase = true)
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "My Study Groups",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            Text(
                text = "Study together, share ideas and stay organised.",
                fontSize = 13.sp,
                color = Slate500
            )

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search your groups") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { showCreateDialog = true },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GroupsBlue
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Create group")
                }

                Button(
                    onClick = { showJoinDialog = true },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GroupsBlueLight,
                        contentColor = GroupsBlue
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Join group")
                }
            }

            Text(
                text = "Your groups (${filteredGroups.size})",
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = Slate700
            )

            if (filteredGroups.isEmpty()) {
                Text(
                    text = "No groups found.",
                    color = Slate500,
                    modifier = Modifier.padding(vertical = 20.dp)
                )
            } else {
                filteredGroups.forEach { group ->
                    GroupCard(
                        group = group,
                        onClick = { onGroupClick(group.name) }
                    )
                }
            }
        }

        AppBottomBar(selected = "Groups")
    }

    if (showJoinDialog) {
        AlertDialog(
            onDismissRequest = { showJoinDialog = false },
            title = { Text("Join a study group") },
            text = {
                OutlinedTextField(
                    value = groupCode,
                    onValueChange = { groupCode = it },
                    label = { Text("Enter group code") },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showJoinDialog = false
                        groupCode = ""
                    }
                ) {
                    Text("Join")
                }
            },
            dismissButton = {
                TextButton(onClick = { showJoinDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showCreateDialog) {
        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            title = { Text("Create a study group") },
            text = {
                OutlinedTextField(
                    value = newGroupName,
                    onValueChange = { newGroupName = it },
                    label = { Text("Group name") },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showCreateDialog = false
                        newGroupName = ""
                    },
                    enabled = newGroupName.isNotBlank()
                ) {
                    Text("Create")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun GroupCard(
    group: StudyGroup,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color.White)
            .border(1.dp, Slate200, shape)
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(GroupsBlueLight),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Groups,
                    contentDescription = null,
                    tint = GroupsBlue
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = group.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Ink
                )

                Text(
                    text = group.subject,
                    fontSize = 12.sp,
                    color = Slate500
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "${group.members} members",
                fontSize = 13.sp,
                color = Slate700
            )

            Text(
                text = "${group.upcomingSessions} upcoming sessions",
                fontSize = 13.sp,
                color = GroupsBlue
            )
        }
    }
}

@Preview(name = "Groups Screen", showSystemUi = true)
@Composable
fun GroupsScreenPreview() {
    CircleTheme {
        GroupsScreen()
    }
}