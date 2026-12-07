package view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.circle.ui.theme.Ink
import com.example.circle.ui.theme.Slate500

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
            StaggeredItem(0) {
                Text("Home Dashboard", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Ink)
            }
            StaggeredItem(1) { GreetingHeader(name = "Nirjala") }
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

@Preview(showBackground = true, heightDp = 900)
@Composable
private fun HomeScreenPreview() {
    HomeScreen()
}