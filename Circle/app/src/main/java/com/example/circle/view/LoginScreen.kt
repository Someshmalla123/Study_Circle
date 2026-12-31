package com.example.circle.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.circle.R
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay

private val Navy900 = Color(0xFF2D1B69)
private val Indigo600 = Color(0xFF4F46E5)
private val Violet400 = Color(0xFFA78BFA)

private val Ink = Color(0xFF0F172A)
private val Slate500 = Color(0xFF64748B)
private val Slate200 = Color(0xFFE2E8F0)
private val Slate50 = Color(0xFFF8FAFC)

private val Red600 = Color(0xFFDC2626)
private val Red50 = Color(0xFFFEF2F2)

@Composable
private fun WelcomeText(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome back", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Ink)
        Spacer(Modifier.height(6.dp))
        Text(
            text = "Log in to continue learning together",
            fontSize = 15.sp,
            color = Slate500,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun AuthBackdrop(modifier: Modifier = Modifier) {
    val infinite = rememberInfiniteTransition(label = "backdrop")
    val drift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "drift"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        val topBlob = Offset(w * (0.9f - 0.12f * drift), h * (0.06f + 0.04f * drift))
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Violet400.copy(alpha = 0.35f), Violet400.copy(alpha = 0f)),
                center = topBlob,
                radius = w * 0.65f
            ),
            radius = w * 0.65f,
            center = topBlob
        )

        val bottomBlob = Offset(w * (0.1f + 0.12f * drift), h * (0.94f - 0.04f * drift))
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Indigo600.copy(alpha = 0.22f), Indigo600.copy(alpha = 0f)),
                center = bottomBlob,
                radius = w * 0.7f
            ),
            radius = w * 0.7f,
            center = bottomBlob
        )
    }
}

@Composable
private fun LoginHeader(modifier: Modifier = Modifier) {
    // Pop-in with a bounce when the screen opens
    val popIn = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        popIn.animateTo(
            1f,
            spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
    }

    // Gentle floating up and down, forever
    val infinite = rememberInfiniteTransition(label = "logoFloat")
    val floatY by infinite.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatY"
    )

    val cardShape = RoundedCornerShape(24.dp)
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .graphicsLayer {
                    scaleX = popIn.value
                    scaleY = popIn.value
                    translationY = floatY.dp.toPx()
                }
                .shadow(
                    elevation = 12.dp,
                    shape = cardShape,
                    ambientColor = Indigo600.copy(alpha = 0.25f),
                    spotColor = Indigo600.copy(alpha = 0.35f)
                )
                .background(Color.White, cardShape)
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.study_circle_logo),
                contentDescription = "Study Circle logo",
                modifier = Modifier.height(88.dp),
                contentScale = ContentScale.Fit
            )
        }
        Spacer(Modifier.height(28.dp))
        WelcomeText()
    }
}

@Composable
private fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    error: String? = null,
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    enabled: Boolean = true
) {
    var passwordVisible by remember { mutableStateOf(false) }

    // The field grows slightly while you are typing in it
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.02f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "fieldScale"
    )

    // Remember the last error so its text doesn't vanish before the exit animation ends
    var lastError by remember { mutableStateOf("") }
    if (error != null) lastError = error

    Column(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer { scaleX = scale; scaleY = scale },
            enabled = enabled,
            label = { Text(label) },
            leadingIcon = { Icon(icon, contentDescription = null) },
            trailingIcon = if (isPassword) {
                {
                    Text(
                        text = if (passwordVisible) "Hide" else "Show",
                        modifier = Modifier
                            .clickable { passwordVisible = !passwordVisible }
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Indigo600
                    )
                }
            } else null,
            isError = error != null,
            visualTransformation = if (isPassword && !passwordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction),
            keyboardActions = keyboardActions,
            singleLine = true,
            interactionSource = interactionSource,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Ink,
                unfocusedTextColor = Ink,
                errorTextColor = Ink,
                disabledTextColor = Slate500,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Slate50,
                errorContainerColor = Red50,
                disabledContainerColor = Slate50,
                cursorColor = Indigo600,
                errorCursorColor = Red600,
                focusedBorderColor = Indigo600,
                unfocusedBorderColor = Slate200,
                errorBorderColor = Red600,
                disabledBorderColor = Slate200,
                focusedLeadingIconColor = Indigo600,
                unfocusedLeadingIconColor = Slate500,
                errorLeadingIconColor = Red600,
                disabledLeadingIconColor = Slate500,
                focusedLabelColor = Indigo600,
                unfocusedLabelColor = Slate500,
                errorLabelColor = Red600,
                disabledLabelColor = Slate500
            )
        )

        // Error message slides in and out
        AnimatedVisibility(
            visible = error != null,
            enter = fadeIn(tween(200)) + expandVertically(tween(250)),
            exit = fadeOut(tween(150)) + shrinkVertically(tween(200))
        ) {
            Text(
                text = lastError,
                modifier = Modifier.padding(start = 16.dp, top = 6.dp),
                fontSize = 12.sp,
                color = Red600
            )
        }
    }
}

private fun validateEmail(email: String): String? = when {
    email.isBlank() -> "Enter your email"
    !android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() ->
        "Enter a valid email address"
    else -> null
}

private fun validatePassword(password: String): String? = when {
    password.isEmpty() -> "Enter your password"
    password.length < 6 -> "Password must be at least 6 characters"
    else -> null
}

// Shakes left and right every time `trigger` goes up by 1
private fun Modifier.authShake(trigger: Int): Modifier = composed {
    val offsetX = remember { Animatable(0f) }
    LaunchedEffect(trigger) {
        if (trigger > 0) {
            for (target in listOf(-14f, 14f, -10f, 10f, -5f, 5f, 0f)) {
                offsetX.animateTo(target, tween(50))
            }
        }
    }
    this.graphicsLayer { translationX = offsetX.value.dp.toPx() }
}

private fun Modifier.authBounceClick(
    pressedScale: Float = 0.96f,
    enabled: Boolean = true,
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
        label = "authBounceScale"
    )
    this
        .graphicsLayer { scaleX = scale; scaleY = scale }
        .clickable(
            interactionSource = interactionSource,
            indication = null,
            enabled = enabled,
            onClick = onClick
        )
}

@Composable
private fun LoginButton(
    text: String,
    isLoading: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    val buttonAlpha by animateFloatAsState(
        targetValue = if (isLoading) 0.85f else 1f,
        label = "buttonAlpha"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .authBounceClick(pressedScale = 0.96f, enabled = !isLoading, onClick = onClick)
            .graphicsLayer { alpha = buttonAlpha }
            .shadow(
                elevation = 10.dp,
                shape = shape,
                ambientColor = Indigo600.copy(alpha = 0.3f),
                spotColor = Indigo600.copy(alpha = 0.4f)
            )
            .background(Brush.horizontalGradient(listOf(Indigo600, Navy900)), shape),
        contentAlignment = Alignment.Center
    ) {
        // Text fades into a spinner while loading
        Crossfade(targetState = isLoading, label = "buttonContent") { loading ->
            if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = Color.White,
                    strokeWidth = 2.5.dp
                )
            } else {
                Text(text, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}
@Composable
private fun AuthStaggeredItem(
    index: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay((index * 70).milliseconds) // change 70 to make the entrance faster or slower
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
private fun ForgotPasswordLink(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Text(
            text = "Forgot password?",
            modifier = Modifier.authBounceClick(pressedScale = 0.92f, onClick = onClick),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Indigo600
        )
    }
}

@Composable
private fun SignUpRow(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("New to Study Circle? ", fontSize = 14.sp, color = Slate500)
        Text(
            text = "Create account",
            modifier = Modifier.authBounceClick(pressedScale = 0.92f, onClick = onClick),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Indigo600
        )
    }
}

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    onLoginClick: (String, String) -> Unit = { _, _ -> },
    onForgotPasswordClick: () -> Unit = {},
    onSignUpClick: () -> Unit = {}
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") } // not saved on purpose
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var shakeTrigger by remember { mutableIntStateOf(0) }
    val focusManager = LocalFocusManager.current

    fun submit() {
        emailError = validateEmail(email)
        passwordError = validatePassword(password)
        if (emailError == null && passwordError == null) {
            focusManager.clearFocus()
            onLoginClick(email.trim(), password)
        } else {
            shakeTrigger++
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        AuthBackdrop()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AuthStaggeredItem(0) { LoginHeader() }

            AuthStaggeredItem(1) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .authShake(shakeTrigger),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    AuthTextField(
                        value = email,
                        onValueChange = { email = it; emailError = null },
                        label = "Email",
                        icon = Icons.Default.Email,
                        error = emailError,
                        keyboardType = KeyboardType.Email,
                        enabled = !isLoading
                    )
                    AuthTextField(
                        value = password,
                        onValueChange = { password = it; passwordError = null },
                        label = "Password",
                        icon = Icons.Default.Lock,
                        error = passwordError,
                        isPassword = true,
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done,
                        keyboardActions = KeyboardActions(onDone = { submit() }),
                        enabled = !isLoading
                    )
                }
            }

            AuthStaggeredItem(2) { ForgotPasswordLink(onClick = onForgotPasswordClick) }

            AuthStaggeredItem(3) {
                LoginButton(text = "Log in", isLoading = isLoading, onClick = { submit() })
            }

            AuthStaggeredItem(4) { SignUpRow(onClick = onSignUpClick) }
        }
    }
}

@Preview(showBackground = true, heightDp = 800)
@Composable
private fun LoginScreenPreview() {
    LoginScreen()
}

@Composable
private fun PulsingCheck(modifier: Modifier = Modifier) {
    val popIn = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        popIn.animateTo(
            1f,
            spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
    }

    // A soft ring that keeps expanding outward and fading
    val infinite = rememberInfiniteTransition(label = "pulse")
    val pulse by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1800, easing = LinearEasing)),
        label = "pulseProgress"
    )

    Box(
        modifier = modifier
            .size(120.dp)
            .graphicsLayer { scaleX = popIn.value; scaleY = popIn.value },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val inner = 36.dp.toPx()
            val outer = size.minDimension / 2
            drawCircle(
                color = Violet400.copy(alpha = 0.4f * (1f - pulse)),
                radius = inner + (outer - inner) * pulse
            )
        }
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(listOf(Indigo600, Navy900))),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Check,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(36.dp)
            )
        }
    }
}

@Composable
fun LoggedOutScreen(
    modifier: Modifier = Modifier,
    onLoginAgain: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        AuthBackdrop()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AuthStaggeredItem(0) { PulsingCheck() }
            Spacer(Modifier.height(28.dp))
            AuthStaggeredItem(1) {
                Text(
                    text = "You've been logged out",
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Ink,
                    textAlign = TextAlign.Center
                )
            }
            Spacer(Modifier.height(8.dp))
            AuthStaggeredItem(2) {
                Text(
                    text = "See you soon! Your study groups will be here when you're back.",
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 15.sp,
                    color = Slate500,
                    textAlign = TextAlign.Center
                )
            }
            Spacer(Modifier.height(32.dp))
            AuthStaggeredItem(3) {
                LoginButton(text = "Log in again", isLoading = false, onClick = onLoginAgain)
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 800)
@Composable
private fun LoggedOutScreenPreview() {
    LoggedOutScreen()
}