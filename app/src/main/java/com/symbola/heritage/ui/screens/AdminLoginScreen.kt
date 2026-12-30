package com.symbola.heritage.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockClock
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.symbola.heritage.data.auth.AdminAuthManager
import com.symbola.heritage.data.auth.AuthValidator
import com.symbola.heritage.ui.components.CulturalPatternBackdrop
import kotlinx.coroutines.delay

@Composable
fun AdminLoginScreen(
    isAdminConfigured: Boolean,
    failedAttempts: Int,
    lockedUntilMs: Long,
    onBack: () -> Unit,
    onSetupAdmin: (email: String, password: String, confirmPassword: String) -> String?,
    onAuthenticateAdmin: (email: String, password: String) -> String?
) {
    val focusManager = LocalFocusManager.current
    val goldAccent = Color(0xFFE5B959)
    val obsidianDark = Color(0xFF14110F)

    var adminEmail by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmVisible by remember { mutableStateOf(false) }

    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var confirmError by remember { mutableStateOf<String?>(null) }
    var formError by remember { mutableStateOf<String?>(null) }

    var lockoutSecondsLeft by remember(lockedUntilMs) {
        mutableIntStateOf(
            AdminAuthManager.remainingLockoutSeconds(lockedUntilMs, System.currentTimeMillis())
        )
    }

    LaunchedEffect(lockedUntilMs) {
        while (true) {
            val remaining = AdminAuthManager.remainingLockoutSeconds(
                lockedUntilMs,
                System.currentTimeMillis()
            )
            lockoutSecondsLeft = remaining
            if (remaining <= 0) break
            delay(500L)
        }
    }

    val isLocked = isAdminConfigured && lockoutSecondsLeft > 0

    val submit: () -> Unit = {
        focusManager.clearFocus()
        formError = null
        if (isLocked) {
            formError = "Too many failed attempts. Please wait ${lockoutSecondsLeft}s."
        } else {
            emailError = AdminAuthManager.validateAdminEmail(adminEmail)
            passwordError = if (isAdminConfigured) {
                AdminAuthManager.validateAdminPasswordFormat(password)
            } else {
                AdminAuthManager.validateStrongAdminPassword(password)
            }
            confirmError = if (!isAdminConfigured) {
                AuthValidator.validateConfirmPassword(password, confirmPassword)
            } else null

            if (emailError == null && passwordError == null && confirmError == null) {
                formError = if (isAdminConfigured) {
                    onAuthenticateAdmin(adminEmail, password)
                } else {
                    onSetupAdmin(adminEmail, password, confirmPassword)
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Authoritative Obsidian & Antique Gold header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(bottomStart = 36.dp, bottomEnd = 36.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF0E0C0A),
                                Color(0xFF1F1914),
                                Color(0xFF2B2218)
                            )
                        )
                    )
                    .statusBarsPadding()
            ) {
                CulturalPatternBackdrop(
                    modifier = Modifier.matchParentSize(),
                    lineColor = goldAccent.copy(alpha = 0.16f),
                    accentColor = Color.White.copy(alpha = 0.05f)
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier
                                .size(40.dp)
                                .background(Color.White.copy(alpha = 0.10f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back",
                                tint = Color(0xFFFAF4EA)
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = goldAccent.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, goldAccent.copy(alpha = 0.45f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Security,
                                    contentDescription = null,
                                    tint = goldAccent,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "RESTRICTED PORTAL",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = goldAccent,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.9.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Box(
                        modifier = Modifier
                            .size(84.dp)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        goldAccent.copy(alpha = 0.32f),
                                        goldAccent.copy(alpha = 0.08f)
                                    )
                                ),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AdminPanelSettings,
                            contentDescription = null,
                            tint = goldAccent,
                            modifier = Modifier.size(46.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Administrator Login",
                        style = MaterialTheme.typography.displaySmall.copy(fontSize = 28.sp),
                        color = Color(0xFFFAF4EA),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "SYMBOLA SECURE MANAGEMENT CONSOLE",
                        style = MaterialTheme.typography.labelSmall,
                        color = goldAccent,
                        letterSpacing = 1.3.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            // Centered secure authentication card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 22.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 460.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.2.dp, goldAccent.copy(alpha = 0.45f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 22.dp, vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (isAdminConfigured) "Verify Administrator Identity"
                            else "First-Time Admin Vault Setup",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isAdminConfigured)
                                "Enter your authorized admin email address and password to open the console."
                            else
                                "No default password is hardcoded. Configure your own strong administrator email and password now.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        // Lockout warning banner
                        AnimatedVisibility(visible = isLocked) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 14.dp),
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.errorContainer
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.LockClock,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                    Text(
                                        text = "Portal temporarily locked after ${AdminAuthManager.MAX_FAILED_ATTEMPTS} failed attempts. Retry in ${lockoutSecondsLeft}s.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onErrorContainer,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }

                        val fieldColors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = goldAccent,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                            focusedLabelColor = MaterialTheme.colorScheme.onSurface,
                            focusedLeadingIconColor = goldAccent,
                            unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        // Admin Email Address
                        OutlinedTextField(
                            value = adminEmail,
                            onValueChange = {
                                adminEmail = it
                                emailError = null
                                formError = null
                            },
                            enabled = !isLocked,
                            label = { Text("Admin Email Address") },
                            placeholder = { Text("admin@symbola.org") },
                            leadingIcon = { Icon(Icons.Rounded.Email, contentDescription = null) },
                            isError = emailError != null,
                            supportingText = emailError?.let { msg -> { Text(msg) } },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email,
                                imeAction = ImeAction.Next
                            ),
                            keyboardActions = KeyboardActions(
                                onNext = { focusManager.moveFocus(FocusDirection.Down) }
                            ),
                            shape = RoundedCornerShape(16.dp),
                            colors = fieldColors,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Admin Password
                        OutlinedTextField(
                            value = password,
                            onValueChange = {
                                password = it
                                passwordError = null
                                if (!isAdminConfigured && confirmPassword.isNotEmpty()) {
                                    confirmError = AuthValidator.validateConfirmPassword(it, confirmPassword)
                                }
                                formError = null
                            },
                            enabled = !isLocked,
                            label = { Text("Admin Password") },
                            placeholder = {
                                Text(
                                    if (isAdminConfigured) "Enter administrator password"
                                    else "8+ chars, upper, lower & number"
                                )
                            },
                            leadingIcon = { Icon(Icons.Rounded.Lock, contentDescription = null) },
                            trailingIcon = {
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(
                                        imageVector = if (passwordVisible)
                                            Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                        contentDescription = if (passwordVisible)
                                            "Hide password" else "Show password"
                                    )
                                }
                            },
                            visualTransformation = if (passwordVisible)
                                VisualTransformation.None else PasswordVisualTransformation(),
                            isError = passwordError != null,
                            supportingText = passwordError?.let { msg -> { Text(msg) } },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Password,
                                imeAction = if (isAdminConfigured) ImeAction.Done else ImeAction.Next
                            ),
                            keyboardActions = KeyboardActions(
                                onNext = { focusManager.moveFocus(FocusDirection.Down) },
                                onDone = { submit() }
                            ),
                            shape = RoundedCornerShape(16.dp),
                            colors = fieldColors,
                            modifier = Modifier.fillMaxWidth()
                        )

                        // Confirm Password only on first-time secure setup
                        if (!isAdminConfigured) {
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedTextField(
                                value = confirmPassword,
                                onValueChange = {
                                    confirmPassword = it
                                    confirmError = null
                                    formError = null
                                },
                                label = { Text("Confirm Admin Password") },
                                placeholder = { Text("Re-enter admin password") },
                                leadingIcon = {
                                    Icon(Icons.Rounded.VerifiedUser, contentDescription = null)
                                },
                                trailingIcon = {
                                    IconButton(onClick = { confirmVisible = !confirmVisible }) {
                                        Icon(
                                            imageVector = if (confirmVisible)
                                                Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                            contentDescription = if (confirmVisible)
                                                "Hide confirm password" else "Show confirm password"
                                        )
                                    }
                                },
                                visualTransformation = if (confirmVisible)
                                    VisualTransformation.None else PasswordVisualTransformation(),
                                isError = confirmError != null,
                                supportingText = confirmError?.let { msg -> { Text(msg) } },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Password,
                                    imeAction = ImeAction.Done
                                ),
                                keyboardActions = KeyboardActions(onDone = { submit() }),
                                shape = RoundedCornerShape(16.dp),
                                colors = fieldColors,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        if (!formError.isNullOrBlank() && !isLocked) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.errorContainer
                            ) {
                                Text(
                                    text = formError!!,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                                )
                            }
                        }

                        if (isAdminConfigured && failedAttempts in 1 until AdminAuthManager.MAX_FAILED_ATTEMPTS && !isLocked) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "${AdminAuthManager.MAX_FAILED_ATTEMPTS - failedAttempts} attempt(s) remaining before temporary lockout.",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.error,
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        Button(
                            onClick = submit,
                            enabled = !isLocked,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = obsidianDark,
                                contentColor = goldAccent,
                                disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                                disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AdminPanelSettings,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = when {
                                    isLocked -> "Locked (${lockoutSecondsLeft}s)"
                                    isAdminConfigured -> "Authenticate Admin"
                                    else -> "Create Secure Admin Vault"
                                },
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Security specification footer
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Security,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "Protected with ${AdminAuthManager.HASH_ITERATIONS}-iteration salted SHA-256 hashing, constant-time verification, and 5-attempt lockout.",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.navigationBarsPadding())
        }
    }
}
