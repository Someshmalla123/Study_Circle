package view

import android.util.Patterns
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.circle.R
import com.example.circle.ui.theme.CircleTheme
import com.example.circle.ui.theme.Violet600

@Composable
fun ForgotPasswordScreen(
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    isEmailSent: Boolean = false,
    errorMessage: String? = null,
    onSendClick: (email: String) -> Unit = {},
    onBackToLoginClick: () -> Unit = {}
) {
    var email by remember { mutableStateOf("") }
    var emailTouched by remember { mutableStateOf(false) }
    var submitted by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current
    val emailIssue = validateResetEmail(email)

    fun submit() {
        submitted = true
        focusManager.clearFocus()
        if (emailIssue == null) onSendClick(email.trim())
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 420.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ForgotPasswordHeader(
                title = if (isEmailSent) "Check your email" else "Forgot your password?",
                subtitle = if (isEmailSent)
                    "We sent a password reset link to\n${email.trim()}"
                else
                    "No worries. Enter your email and we'll send you a link to reset it."
            )

            Spacer(Modifier.height(28.dp))

            if (isEmailSent) {
                // Success state
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Violet600,
                    modifier = Modifier.size(64.dp)
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Didn't get it? Check your spam folder or resend the link.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                TextButton(onClick = { onSendClick(email.trim()) }, enabled = !isLoading) {
                    Text("Resend link", fontWeight = FontWeight.Medium)
                }
            } else {
                // Email form
                FormField(
                    label = "Email address",
                    placeholder = "name@school.edu",
                    value = email,
                    onValueChange = { email = it },
                    leadingIcon = Icons.Default.Email,
                    error = emailIssue.takeIf { emailTouched || submitted } ?: errorMessage,
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Done,
                    keyboardActions = KeyboardActions(onDone = { submit() }),
                    onFocusLost = { emailTouched = true }
                )

                Spacer(Modifier.height(24.dp))

                GradientButton(
                    text = "Send reset link",
                    isLoading = isLoading,
                    onClick = { submit() }
                )
            }

            Spacer(Modifier.height(8.dp))

            TextButton(onClick = onBackToLoginClick) {
                Text("Back to login", fontWeight = FontWeight.Medium)
            }
        }
    }
}

/** Logo + title + subtitle, animated in once (same style as the login header). */
@Composable
private fun ForgotPasswordHeader(title: String, subtitle: String) {
    val headerState = remember { MutableTransitionState(false).apply { targetState = true } }

    AnimatedVisibility(
        visibleState = headerState,
        enter = fadeIn(tween(700)) + slideInVertically(tween(700)) { it / 8 }
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(R.drawable.study_circle_logo),
                contentDescription = "Study Circle logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxWidth(0.33f)
            )
            Spacer(Modifier.height(20.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

private fun validateResetEmail(email: String): String? = when {
    email.isBlank() -> "Enter your email address"
    !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() ->
        "Enter a valid email, like name@school.edu"
    else -> null
}

@Preview(showBackground = true)
@Composable
private fun ForgotPasswordPreview() {
    CircleTheme { ForgotPasswordScreen() }
}

@Preview(showBackground = true)
@Composable
private fun ForgotPasswordSentPreview() {
    CircleTheme { ForgotPasswordScreen(isEmailSent = true) }
}