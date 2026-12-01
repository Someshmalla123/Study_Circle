package view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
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
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.circle.R
import kotlinx.coroutines.delay
import com.example.circle.ui.theme.*

//Static header and scaffold
@Composable
fun ProfileHeader(name: String, role: String, modifier: Modifier = Modifier) {
    val initials = remember(name) {
        name.split(" ").filter { it.isNotBlank() }.take(2)
            .joinToString("") { it.first().uppercase() }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        AnimatedAvatar(initials = initials)
        StatsCard(groupCount = 3)
        Text(
            "Account settings",
            modifier = Modifier.padding(top = 8.dp),
            fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Slate700
        )
        SettingsRow("Edit profile", Icons.Default.Edit) { /* TODO: navigate */ }
        SettingsRow("Notification preferences", Icons.Default.Notifications) { }
        SettingsRow("Privacy and security", Icons.Default.Lock) { }
        SettingsRow("Help and support", Icons.Default.Email) { }
        SettingsRow("About Study Circle", Icons.Default.Info) { }
        Spacer(Modifier.height(12.dp))
        Text(name, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text(role, fontSize = 14.sp, color = Slate500)
    }
}

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    var showLogoutDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StaggeredItem(0) {
            Text("Profile & Settings", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Ink)
        }
        StaggeredItem(1) {
            ProfileHeader(
                name = "Aayush Malla",
                role = "Computer Science Student",
                modifier = Modifier.padding(vertical = 12.dp)
            )
        }
        StaggeredItem(2) { StatsCard(groupCount = 3) }
        StaggeredItem(3) {
            Text(
                "Account settings",
                modifier = Modifier.padding(top = 8.dp),
                fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Slate700
            )
        }
        StaggeredItem(4) { SettingsRow("Edit profile", Icons.Default.Edit) { /* TODO */ } }
        StaggeredItem(5) { NotificationPreferencesRow() }
        StaggeredItem(6) { SettingsRow("Privacy and security", Icons.Default.Lock) { } }
        StaggeredItem(7) { SettingsRow("Help and support", Icons.Default.Email) { } }
        StaggeredItem(8) { SettingsRow("About Study Circle", Icons.Default.Info) { } }
        StaggeredItem(9) { LogoutButton { showLogoutDialog = true } }
        StaggeredItem(10) { LogoFooter() }
    }

    if (showLogoutDialog) {
        LogoutDialog(
            onConfirm = {
                showLogoutDialog = false
                // TODO: clear session and navigate to the login screen
            },
            onDismiss = { showLogoutDialog = false }
        )
    }
}

@Composable
private fun LogoutButton(onClick: () -> Unit) {
    val shape = RoundedCornerShape(14.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .bouncyClick(pressedScale = 0.97f, onClick = onClick)
            .clip(shape)
            .background(Red50)
            .border(1.dp, Red200, shape)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.AutoMirrored.Filled.ExitToApp, null, tint = Red600, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(12.dp))
        Text("Log out", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Red600)
    }
}

@Composable
private fun LogoutDialog(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(20.dp),
        title = { Text("Log out?", fontWeight = FontWeight.Bold, color = Ink) },
        text = { Text("You'll need to sign in again to see your study groups.", color = Slate500) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Log out", color = Red600, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel", color = Slate500) }
        }
    )
}

@Composable
private fun LogoFooter() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.study_circle_logo),
            contentDescription = "Study Circle logo",
            modifier = Modifier.height(64.dp),
            contentScale = ContentScale.Fit
        )
        Text("Version 1.0.0", fontSize = 12.sp, color = Slate500)
    }
}

fun Modifier.bouncyClick(
    pressedScale: Float = 0.96f,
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
        .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
}

@Composable
fun AnimatedAvatar(
    initials: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    // 1) Pop-in when the screen opens
    val popIn = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        popIn.animateTo(
            1f,
            spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow)
        )
    }

    // 2) Slowly rotating gradient ring
    val infinite = rememberInfiniteTransition(label = "avatarRing")
    val ringAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(5000, easing = LinearEasing)),
        label = "ringAngle"
    )

    Box(
        modifier = modifier
            .size(104.dp)
            .graphicsLayer { scaleX = popIn.value; scaleY = popIn.value }
            .bouncyClick(pressedScale = 0.92f, onClick = onClick), // 3) squish on tap
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier.fillMaxSize().graphicsLayer { rotationZ = ringAngle }
        ) {
            val stroke = 3.dp.toPx()
            drawCircle(
                brush = Brush.sweepGradient(listOf(Violet400, Indigo600, Navy900, Violet400)),
                radius = size.minDimension / 2 - stroke / 2,
                style = Stroke(width = stroke)
            )
        }
        Box(
            modifier = Modifier.size(90.dp).clip(CircleShape).background(Indigo100),
            contentAlignment = Alignment.Center
        ) {
            Text(initials, fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Indigo600)
        }
    }
}

@Composable
fun StatsCard(
    groupCount: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    // Start at 0, then animate up to the real value
    var target by remember { mutableIntStateOf(0) }
    LaunchedEffect(groupCount) { target = groupCount }
    val shown by animateIntAsState(
        targetValue = target,
        animationSpec = tween(1000, easing = FastOutSlowInEasing),
        label = "groupCount"
    )

    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .bouncyClick(onClick = onClick)
            .clip(shape)
            .background(Slate50)
            .border(1.dp, Slate200, shape)
            .padding(16.dp)
    ) {
        Text("Study groups", fontSize = 13.sp, color = Slate500)
        Text(
            text = "$shown ${if (shown == 1) "group" else "groups"}",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Ink
        )
    }
}
@Composable
fun SettingsRow(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(14.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .bouncyClick(onClick = onClick)
            .clip(shape)
            .background(Color.White)
            .border(1.dp, Slate200, shape)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBadge(icon)
        Spacer(Modifier.width(14.dp))
        Text(text = title, modifier = Modifier.weight(1f), fontSize = 16.sp, color = Ink)
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Slate500)
    }
}

@Composable
fun IconBadge(icon: ImageVector) {
    Box(
        modifier = Modifier.size(36.dp).clip(CircleShape).background(Indigo100),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = Indigo600, modifier = Modifier.size(18.dp))
    }
}

@Composable
fun NotificationPreferencesRow(modifier: Modifier = Modifier) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    var sessionReminders by rememberSaveable { mutableStateOf(true) }
    var groupMessages by rememberSaveable { mutableStateOf(true) }
    var deadlines by rememberSaveable { mutableStateOf(false) }

    val chevronRotation by animateFloatAsState(if (expanded) 90f else 0f, label = "chevron")
    val borderColor by animateColorAsState(if (expanded) Indigo600 else Slate200, label = "border")
    val shape = RoundedCornerShape(14.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color.White)
            .border(1.dp, borderColor, shape)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded }
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconBadge(Icons.Default.Notifications)
            Spacer(Modifier.width(14.dp))
            Text(
                text = "Notification preferences",
                modifier = Modifier.weight(1f),
                fontSize = 16.sp, color = Ink
            )
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = Slate500,
                modifier = Modifier.graphicsLayer { rotationZ = chevronRotation }
            )
        }

        AnimatedVisibility(
            visible = expanded,
            enter = fadeIn(tween(250)) + expandVertically(tween(300)),
            exit = fadeOut(tween(150)) + shrinkVertically(tween(250))
        ) {
            Column(Modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp)) {
                PreferenceSwitch("Session reminders", "30 minutes before a session", sessionReminders) { sessionReminders = it }
                PreferenceSwitch("Group messages", "New chats in your groups", groupMessages) { groupMessages = it }
                PreferenceSwitch("Deadline alerts", "Assignments and exam dates", deadlines) { deadlines = it }
            }
        }
    }
}

@Composable
private fun PreferenceSwitch(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 15.sp, color = Ink)
            Text(subtitle, fontSize = 12.sp, color = Slate500)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Indigo600,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Slate200,
                uncheckedBorderColor = Slate200
            )
        )
    }
}
@Composable
fun StaggeredItem(
    index: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(index * 70L)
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
private fun LogoutButton(onClick: () -> Unit) {
    val shape = RoundedCornerShape(14.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .bouncyClick(pressedScale = 0.97f, onClick = onClick)
            .clip(shape)
            .background(Red50)
            .border(1.dp, Red200, shape)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.AutoMirrored.Filled.ExitToApp, null, tint = Red600, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(12.dp))
        Text("Log out", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Red600)
    }
}

@Composable
private fun LogoutDialog(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(20.dp),
        title = { Text("Log out?", fontWeight = FontWeight.Bold, color = Ink) },
        text = { Text("You'll need to sign in again to see your study groups.", color = Slate500) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Log out", color = Red600, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel", color = Slate500) }
        }
    )
}

@Composable
private fun LogoFooter() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.study_circle_logo),
            contentDescription = "Study Circle logo",
            modifier = Modifier.height(64.dp),
            contentScale = ContentScale.Fit
        )
        Text("Version 1.0.0", fontSize = 12.sp, color = Slate500)
    }
}


