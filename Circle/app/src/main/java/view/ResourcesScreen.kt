package view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import com.example.circle.ui.theme.Slate50
import com.example.circle.ui.theme.Slate500
import com.example.circle.ui.theme.Slate700

private val ResourcePurple = Color(0xFF8B5CF6)
private val ResourcePurpleSoft = Color(0xFFF5F0FF)
private val ResourcePurpleBorder = Color(0xFFE9DDFD)

private val ResourceBlueSoft = Color(0xFFEFF6FF)
private val ResourceBlue = Color(0xFF3B82F6)

private val ResourceGreenSoft = Color(0xFFE8F8F3)
private val ResourceGreen = Color(0xFF059669)

private data class StudyResource(
    val title: String,
    val type: String,
    val owner: String,
    val details: String
)

@Composable
fun ResourcesScreen(
    modifier: Modifier = Modifier
) {

    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    val resources = listOf(
        StudyResource(
            title = "Database Normalisation.pdf",
            type = "PDF",
            owner = "Aayush",
            details = "2.4 MB"
        ),
        StudyResource(
            title = "SQL Practice Website",
            type = "LINK",
            owner = "Rohan",
            details = "Link"
        ),
        StudyResource(
            title = "Week 5 Revision Notes",
            type = "DOC",
            owner = "Pratiksha",
            details = "1.1 MB"
        ),
        StudyResource(
            title = "ER Diagram Tutorial",
            type = "LINK",
            owner = "Srijana",
            details = "Link"
        )
    )

    val filteredResources = resources.filter {
        it.title.contains(searchQuery, ignoreCase = true) ||
                it.owner.contains(searchQuery, ignoreCase = true) ||
                it.type.contains(searchQuery, ignoreCase = true)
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
                .padding(
                    horizontal = 20.dp,
                    vertical = 24.dp
                ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {


            Text(
                text = "Study Resources",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )


            Text(
                text = "Database Study Team",
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = Slate500
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = "Shared resources",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )


            ResourceSearchField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                }
            )


            ShareResourceButton()

            Spacer(modifier = Modifier.height(2.dp))


            Text(
                text = "Recently added",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            // Resource list
            if (filteredResources.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 32.dp),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "No resources found.",
                        fontSize = 14.sp,
                        color = Slate500
                    )
                }

            } else {

                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    filteredResources.forEach { resource ->

                        ResourceItem(
                            resource = resource
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        AppBottomBar(
            selected = "Groups"
        )
    }
}

@Composable
private fun ResourceSearchField(
    value: String,
    onValueChange: (String) -> Unit
) {

    val shape = RoundedCornerShape(14.dp)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(shape)
            .background(Slate50)
            .border(
                width = 1.dp,
                color = Slate200,
                shape = shape
            )
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "⌕",
            fontSize = 25.sp,
            color = Slate500
        )

        Spacer(modifier = Modifier.width(10.dp))

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f),
            singleLine = true,
            textStyle = androidx.compose.ui.text.TextStyle(
                fontSize = 14.sp,
                color = Ink
            ),
            decorationBox = { innerTextField ->

                Box {

                    if (value.isEmpty()) {

                        Text(
                            text = "Search notes and links",
                            fontSize = 14.sp,
                            color = Slate500
                        )
                    }

                    innerTextField()
                }
            }
        )
    }
}

@Composable
private fun ShareResourceButton() {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(ResourcePurple)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = "+ Share a resource",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

@Composable
private fun ResourceItem(
    resource: StudyResource
) {

    val shape = RoundedCornerShape(14.dp)

    val badgeColor = when (resource.type) {
        "PDF" -> ResourceBlueSoft
        "DOC" -> ResourceGreenSoft
        else -> ResourcePurpleSoft
    }

    val badgeTextColor = when (resource.type) {
        "PDF" -> ResourceBlue
        "DOC" -> ResourceGreen
        else -> ResourcePurple
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color.White)
            .border(
                width = 1.dp,
                color = Slate200,
                shape = shape
            )
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Resource type icon
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(badgeColor),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = when (resource.type) {
                    "PDF" -> "P"
                    "DOC" -> "D"
                    else -> "L"
                },
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = badgeTextColor
            )
        }

        Spacer(modifier = Modifier.width(12.dp))


        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = resource.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Ink
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "${resource.owner} • ${resource.details}",
                fontSize = 12.sp,
                color = Slate500
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // File type badge
        Box(
            modifier = Modifier
                .clip(CircleShape)
                .background(badgeColor)
                .padding(
                    horizontal = 9.dp,
                    vertical = 5.dp
                ),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = resource.type,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = badgeTextColor
            )
        }
    }
}

@Preview(
    showBackground = true,
    widthDp = 412,
    heightDp = 900
)
@Composable
private fun ResourcesScreenPreview() {

    CircleTheme {
        ResourcesScreen()
    }
}

