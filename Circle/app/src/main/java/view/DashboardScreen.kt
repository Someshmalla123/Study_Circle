package view

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.circle.ui.theme.Ink
import com.example.circle.ui.theme.Slate200
import com.example.circle.ui.theme.Slate50
import com.example.circle.ui.theme.Slate500
import com.example.circle.ui.theme.Slate700

private val HomeBlue = Color(0xFF3B82F6)
private val HomeBlueDark = Color(0xFF1D4ED8)
private val HomeBlueSoft = Color(0xFFEFF6FF)
private val HomeBlueBorder = Color(0xFFBFDBFE)

@Composable
fun HomeScreen(modifier: Modifier = Modifier, animate: Boolean = true) {

    var reviewDone by rememberSaveable { mutableStateOf(false) }
    var sqlDone by rememberSaveable { mutableStateOf(true) }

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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Reveal(0, animate) {
                Text("Home Dashboard", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Ink)
            }

            // Greeting
            Reveal(1, animate) { GreetingHeader(name = "Nirjala") }


            Reveal(2, animate) { OverviewCard(groups = 3, sessions = 2, animate = animate) }


            Reveal(3, animate) { SectionTitle("Upcoming session") }
            Reveal(4, animate) { SessionCard("Database revision", "Today • 4:00 PM • Library") }

            Reveal(5, animate) { SectionTitle("My tasks") }
            Reveal(6, animate) { TaskRow("Review normalisation notes", reviewDone) { reviewDone = it } }
            Reveal(7, animate) { TaskRow("Complete SQL practice", sqlDone) { sqlDone = it } }


            Reveal(8, animate) { CreateSessionButton { /* TODO: open the create-session screen */ } }
        }

        AppBottomBar(selected = "Home")
    }
}

@Composable
private fun Reveal(index: Int, animate: Boolean, content: @Composable () -> Unit) {
    if (animate) {
        StaggeredItem(index) { content() }
    } else {
        content()
    }
}

@Composable
private fun GreetingHeader(name: String) {
    Column {
        Text("Good morning, $name 👋", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text("Ready for a productive study day?", fontSize = 13.sp, color = Slate500)
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text,
        modifier = Modifier.padding(top = 8.dp),
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        color = Slate700
    )
}

@Composable
private fun OverviewCard(groups: Int, sessions: Int, animate: Boolean) {
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(HomeBlueSoft)
            .border(1.dp, HomeBlueBorder, shape)
            .padding(16.dp)
    ) {
        Text("Your study overview", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = HomeBlueDark)

        Row(
            modifier = Modifier.padding(top = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(40.dp)
        ) {
            StatItem(value = groups, label = "Groups", animate = animate)
            StatItem(value = sessions, label = "Sessions", animate = animate)
        }
    }
}

@Composable
private fun StatItem(value: Int, label: String, animate: Boolean) {
    var target by remember { mutableIntStateOf(if (animate) 0 else value) }
    LaunchedEffect(value) { target = value }

    val shown by animateIntAsState(
        targetValue = target,
        animationSpec = tween(1000, easing = FastOutSlowInEasing),
        label = "stat$label"
    )
    Text("$shown $label", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Ink)
}

@Composable
private fun SessionCard(title: String, details: String, onClick: () -> Unit = {}) {
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .bouncyClick(onClick = onClick)
            .clip(shape)
            .background(Slate50)
            .border(1.dp, Slate200, shape)
            .padding(16.dp)
    ) {
        Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text(details, modifier = Modifier.padding(top = 4.dp), fontSize = 13.sp, color = Slate500)
    }
}

@Composable
private fun TaskRow(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    val shape = RoundedCornerShape(12.dp)

    val textColor by animateColorAsState(if (checked) Slate500 else Ink, label = "taskText")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color.White)
            .border(1.dp, Slate200, shape)
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = null,
            colors = CheckboxDefaults.colors(
                checkedColor = HomeBlue,
                uncheckedColor = Slate500
            )
        )
        Text(
            title,
            modifier = Modifier.padding(start = 8.dp),
            fontSize = 15.sp,
            color = textColor,
            textDecoration = if (checked) TextDecoration.LineThrough else TextDecoration.None
        )
    }
}

@Composable
private fun CreateSessionButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp)
            .height(48.dp)
            .bouncyClick(pressedScale = 0.97f, onClick = onClick)
            .clip(RoundedCornerShape(12.dp))
            .background(HomeBlue),
        contentAlignment = Alignment.Center
    ) {
        Text("+ Create study session", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
    }
}

@Composable
fun AppBottomBar(
    selected: String,
    modifier: Modifier = Modifier,
    onSelect: (String) -> Unit = {}
) {
    Column(modifier = modifier.fillMaxWidth().background(Color.White)) {

        Box(Modifier.fillMaxWidth().height(1.dp).background(Slate200))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .height(56.dp)
        ) {

            listOf("Home", "Groups", "Calendar", "Profile").forEach { label ->
                val isSelected = label == selected
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .bouncyClick { onSelect(label) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        label,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) HomeBlue else Slate500
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 900)
@Composable
private fun HomeScreenPreview() {
    HomeScreen(animate = false)
}