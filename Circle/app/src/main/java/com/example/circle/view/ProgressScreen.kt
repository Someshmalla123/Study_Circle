package com.example.circle.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay

// Neutrals (same as the Profile page)
private val Ink = Color(0xFF0F172A)
private val Slate700 = Color(0xFF334155)
private val Slate500 = Color(0xFF64748B)
private val Slate200 = Color(0xFFE2E8F0)
private val Slate50 = Color(0xFFF8FAFC)

// Cyan accent used in the Figma prototype
private val Cyan500 = Color(0xFF06B6D4)
private val Cyan700 = Color(0xFF0E7490)
private val Cyan200 = Color(0xFFA5F3FC)
private val Cyan100 = Color(0xFFCFFAFE)
private val Cyan50 = Color(0xFFECFEFF)

private data class MemberProgress(
    val name: String,
    val done: Int,
    val total: Int
) {
    val fraction: Float get() = if (total == 0) 0f else done.toFloat() / total
    val remaining: Int get() = total - done
}

// Hardcoded for now. Later this should come from a ViewModel.
private val sampleMembers = listOf(
    MemberProgress("Aayush", done = 4, total = 5),
    MemberProgress("Somesh", done = 3, total = 4),
    MemberProgress("Srija", done = 2, total = 4),
    MemberProgress("Srijana", done = 3, total = 3)
)

@Composable
private fun ScreenHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(modifier) {
        Text(title, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text(subtitle, fontSize = 14.sp, color = Slate500)
    }
}

@Composable
private fun SectionLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        color = Slate700
    )
}

@Composable
private fun AnimatedProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    barHeight: Dp = 8.dp,
    trackColor: Color = Slate200,
    fillColor: Color = Cyan500,
    delayMillis: Int = 0
) {
    // Start at 0, then animate to the real value so the bar "fills" when it appears
    var target by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(progress) { target = progress.coerceIn(0f, 1f) }
    val animated by animateFloatAsState(
        targetValue = target,
        animationSpec = tween(
            durationMillis = 900,
            delayMillis = delayMillis,
            easing = FastOutSlowInEasing
        ),
        label = "progressFill"
    )

    val shape = RoundedCornerShape(50)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(barHeight)
            .clip(shape)
            .background(trackColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(animated)
                .clip(shape)
                .background(fillColor)
        )
    }
}

@Composable
private fun GroupProgressCard(
    title: String,
    progress: Float,
    modifier: Modifier = Modifier
) {
    // Count-up number: 0% → real value
    val percent = (progress * 100).roundToInt()
    var target by remember { mutableIntStateOf(0) }
    LaunchedEffect(percent) { target = percent }
    val shownPercent by animateIntAsState(
        targetValue = target,
        animationSpec = tween(1000, easing = FastOutSlowInEasing),
        label = "percentCount"
    )

    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Cyan50)
            .border(1.dp, Cyan200, shape)
            .padding(20.dp)
    ) {
        Text(title, fontSize = 15.sp, color = Cyan700)
        Spacer(Modifier.height(8.dp))
        Text("$shownPercent%", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = Ink)
        Spacer(Modifier.height(12.dp))
        AnimatedProgressBar(
            progress = progress,
            barHeight = 10.dp,
            trackColor = Cyan100,
            fillColor = Cyan500
        )
    }
}

private fun Modifier.bouncyClick(
    pressedScale: Float = 0.97f,
    onClick: () -> Unit
): Modifier = composed {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) pressedScale else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "bouncyClickScale"
    )
    this
        .graphicsLayer { scaleX = scale; scaleY = scale }
        .clickable(
            interactionSource = interactionSource,
            indication = null,
            onClick = onClick
        )
}

@Composable
private fun MemberCard(
    member: MemberProgress,
    index: Int,
    modifier: Modifier = Modifier
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val borderColor by animateColorAsState(
        targetValue = if (expanded) Cyan500 else Slate200,
        label = "memberBorder"
    )
    val shape = RoundedCornerShape(14.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .bouncyClick { expanded = !expanded }
            .clip(shape)
            .background(Slate50)
            .border(1.dp, borderColor, shape)
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = member.name,
                modifier = Modifier.weight(1f),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )
            Text("${member.done}/${member.total} tasks", fontSize = 14.sp, color = Slate500)
        }
        Spacer(Modifier.height(10.dp))
        // Each bar starts a little later than the one before it
        AnimatedProgressBar(
            progress = member.fraction,
            delayMillis = 200 + index * 120
        )

        AnimatedVisibility(
            visible = expanded,
            enter = fadeIn(tween(200)) + expandVertically(tween(300)),
            exit = fadeOut(tween(150)) + shrinkVertically(tween(250))
        ) {
            val left = member.remaining
            Text(
                text = when (left) {
                    0 -> "All tasks completed"
                    1 -> "1 task left this week"
                    else -> "$left tasks left this week"
                },
                modifier = Modifier.padding(top = 12.dp),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = Cyan700
            )
        }
    }
}


private fun encouragement(progress: Float): String = when {
    progress >= 1f -> "All done — amazing teamwork!"
    progress >= 0.5f -> "Great work — keep it going!"
    else -> "Good start — let's pick up the pace!"
}

@Composable
private fun EncouragementBanner(message: String, modifier: Modifier = Modifier) {
    // Waits for the bars to fill, then pops in with a little bounce

    val pop = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(1000.milliseconds)
        pop.animateTo(
            1f,
            spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
    }

    val shape = RoundedCornerShape(14.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer {
                val s = 0.85f + 0.15f * pop.value
                scaleX = s
                scaleY = s
                alpha = pop.value.coerceIn(0f, 1f)
            }
            .clip(shape)
            .background(Cyan50)
            .padding(vertical = 18.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(message, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Cyan700)
    }
}


@Composable
private fun StaggeredItem(
    index: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay((index * 10).milliseconds) // change 70 to make the entrance faster or slower
        progress.animateTo(1f, tween(450, easing = FastOutSlowInEasing))
    }
    Box(
        modifier = modifier.graphicsLayer {
            alpha = progress.value
            translationY = (1f - progress.value) * 40.dp.toPx()
        }
    ) { content() }
}




@Composable
fun ProgressScreen(modifier: Modifier = Modifier) {
    val weeklyCompletion = 0.68f // matches the Figma prototype

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StaggeredItem(0) {
            ScreenHeader(title = "Progress Dashboard", subtitle = "Database Study Team")
        }
        StaggeredItem(1) { SectionLabel("Group progress") }
        StaggeredItem(2) {
            GroupProgressCard(title = "Weekly task completion", progress = weeklyCompletion)
        }
        StaggeredItem(3) {
            SectionLabel("Member activity", Modifier.padding(top = 8.dp))
        }
        sampleMembers.forEachIndexed { index, member ->
            StaggeredItem(4 + index) { MemberCard(member = member, index = index) }
        }
        StaggeredItem(4 + sampleMembers.size) {
            EncouragementBanner(
                message = encouragement(weeklyCompletion),
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}


@Preview(showBackground = true, heightDp = 900)
@Composable
private fun ProgressScreenPreview() {
    ProgressScreen()
}