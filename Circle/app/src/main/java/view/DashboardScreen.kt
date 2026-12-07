package view

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.circle.ui.theme.Ink
import com.example.circle.ui.theme.Slate500

private val HomeBlueDark = Color(0xFF1D4ED8)
private val HomeBlueSoft = Color(0xFFEFF6FF)
private val HomeBlueBorder = Color(0xFFBFDBFE)

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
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
            // Title
            StaggeredItem(0) {
                Text("Home Dashboard", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Ink)
            }
            // Greeting
            StaggeredItem(1) { GreetingHeader(name = "Aayush") }
            // NEW (Step 2): blue overview card
            StaggeredItem(2) { OverviewCard(groups = 3, sessions = 2) }
        }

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
private fun OverviewCard(groups: Int, sessions: Int) {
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
            StatItem(value = groups, label = "Groups")
            StatItem(value = sessions, label = "Sessions")
        }
    }
}

@Composable
private fun StatItem(value: Int, label: String) {
    var target by remember { mutableIntStateOf(0) }
    LaunchedEffect(value) { target = value }
    val shown by animateIntAsState(
        targetValue = target,
        animationSpec = tween(1000, easing = FastOutSlowInEasing),
        label = "stat$label"
    )
    Text("$shown $label", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Ink)
}

@Preview(showBackground = true, heightDp = 900)
@Composable
private fun HomeScreenPreview() {
    HomeScreen()
}