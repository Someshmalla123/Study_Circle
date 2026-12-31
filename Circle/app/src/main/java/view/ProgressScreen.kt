package view


import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.circle.ui.theme.Ink
import com.example.circle.ui.theme.Slate200
import com.example.circle.ui.theme.Slate50
import com.example.circle.ui.theme.Slate500
import com.example.circle.ui.theme.Slate700

private val ProgressPurple = Color(0xFF8B5CF6)
private val ProgressPurpleDark = Color(0xFF7C3AED)
private val ProgressPurpleSoft = Color(0xFFF5F0FF)
private val ProgressPurpleBorder = Color(0xFFE9DDFD)
private val ProgressGreenSoft = Color(0xFFE8F8F3)

private data class MemberProgress(
    val name: String,
    val completed: Int,
    val total: Int
)

@Composable
fun ProgressScreen(
    modifier: Modifier = Modifier,
    animate: Boolean = true
) {

    val members = listOf(
        MemberProgress("Aayush", 4, 5),
        MemberProgress("Pratiksha", 3, 4),
        MemberProgress("Rohan", 2, 4),
        MemberProgress("Srijana", 3, 3)
    )

    val progress by animateFloatAsState(
        targetValue = if (animate) 0.68f else 0.68f,
        animationSpec = tween(
            durationMillis = 1200,
            easing = FastOutSlowInEasing
        ),
        label = "weeklyProgress"
    )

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

            // Screen title
            Text(
                text = "Progress Dashboard",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            // Group name
            Text(
                text = "Database Study Team",
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = Slate500
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Group progress heading
            Text(
                text = "Group progress",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            // Weekly progress card
            WeeklyProgressCard(progress = progress)

            Spacer(modifier = Modifier.height(4.dp))

            // Member activity heading
            Text(
                text = "Member activity",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            // Member progress list
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                members.forEach { member ->

                    MemberProgressRow(
                        member = member
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Motivational message
            MotivationalCard()

            Spacer(modifier = Modifier.height(8.dp))
        }

        // Existing application bottom navigation
        AppBottomBar(
            selected = "Groups"
        )
    }
}

@Composable
private fun WeeklyProgressCard(
    progress: Float
) {

    val shape = RoundedCornerShape(18.dp)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(ProgressPurpleSoft)
            .border(
                width = 1.dp,
                color = ProgressPurpleBorder,
                shape = shape
            )
            .padding(18.dp)
    ) {

        Text(
            text = "Weekly task completion",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Slate700
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Percentage
        Text(
            text = "68%",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = ProgressPurpleDark
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Progress bar background
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(CircleShape)
                .background(Color.White)
        ) {

            // Completed progress
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress.coerceIn(0f, 1f))
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(ProgressPurple)
            )
        }
    }
}

@Composable
private fun MemberProgressRow(
    member: MemberProgress
) {

    val shape = RoundedCornerShape(14.dp)

    val fraction = member.completed.toFloat() /
            member.total.toFloat()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Slate50)
            .border(
                width = 1.dp,
                color = Slate200,
                shape = shape
            )
            .padding(horizontal = 14.dp, vertical = 14.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = member.name,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = Ink
            )

            Text(
                text = "${member.completed} / ${member.total} tasks",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = Slate500
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Individual member progress bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape)
                .background(Slate200)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(ProgressPurple)
            )
        }
    }
}

@Composable
private fun MotivationalCard() {

    val shape = RoundedCornerShape(16.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(ProgressGreenSoft)
            .padding(
                horizontal = 16.dp,
                vertical = 20.dp
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = "Great work — keep it going!",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Slate700
        )
    }
}

@Preview(
    showBackground = true,
    widthDp = 412,
    heightDp = 900
)
@Composable
private fun ProgressScreenPreview() {

    ProgressScreen(
        animate = false
    )
}
