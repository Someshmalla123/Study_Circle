package com.example.circle

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ui.login.LoginScreen
import com.example.circle.ui.theme.CircleTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Replace your whole MainActivity.kt with this (keep YOUR package line if it differs).
// The sample Greeting / GreetingPreview functions are removed on purpose.

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // The app is light-themed, so keep status bar and nav bar icons dark.
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )

        setContent {
            CircleTheme {
                var isLoading by remember { mutableStateOf(false) }
                val scope = rememberCoroutineScope()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen(
                        modifier = Modifier.padding(innerPadding),
                        isLoading = isLoading,
                        onLoginClick = { _, _ ->
                            scope.launch {
                                isLoading = true
                                delay(1500)
                                isLoading = false
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun WelcomeMessage (name : String, group : String) {
    Text(text = "Welcome to $group!, $name!")
}

@Preview(showBackground = true)
@Composable
fun WelcomePreview () {
    CircleTheme {
        WelcomeMessage("Somesh", "Study Circle")

    }
}
