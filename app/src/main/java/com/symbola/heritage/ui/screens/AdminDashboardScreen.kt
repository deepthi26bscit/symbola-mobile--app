package com.symbola.heritage.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LockReset
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.symbola.heritage.data.auth.AdminAuthManager
import com.symbola.heritage.data.auth.AuthValidator
import com.symbola.heritage.data.model.Region
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.ui.components.SectionHeader
import com.symbola.heritage.ui.theme.SuccessGreen
import com.symbola.heritage.viewmodel.SymbolaUiState

@Composable
fun AdminDashboardScreen(
    uiState: SymbolaUiState,
    onBack: () -> Unit,
    onChangeAdminPassword: (currentPassword: String, newPassword: String, confirmPassword: String) -> String?,
    onSignOutAdmin: () -> Unit
) {
    val goldAccent = Color(0xFFE5B959)
    val unescoCount = remember { HeritageRepository.allItems.count { it.unescoOrStatus != null } }
    var showChangePasswordDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .navigationBarsPadding()
    ) {
        // Obsidian Admin Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFF0E0C0A), Color(0xFF282017))
                    )
                )
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = Color(0xFFFAF4EA)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Column {
                        Text(
                            text = "Admin Console",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color(0xFFFAF4EA)
                        )
                        Text(
                            text = uiState.adminEmail.ifBlank { "Authorized Administrator" },
                            style = MaterialTheme.typography.labelSmall,
                            color = goldAccent
                        )
                    }
                }
                TextButton(onClick = onSignOutAdmin) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Logout,
                        contentDescription = null,
                        tint = goldAccent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Sign Out", color = goldAccent, fontWeight = FontWeight.Bold)
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Heritage Catalog Overview
            item {
                SectionHeader(
                    title = "Heritage Catalog Status",
                    subtitle = "Live offline content inventory"
                )
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AdminMetricCard("Total Entries", "${HeritageRepository.allItems.size}", Modifier.weight(1f))
                    AdminMetricCard("Symbols", "${HeritageRepository.symbols.size}", Modifier.weight(1f))
                    AdminMetricCard("Traditions", "${HeritageRepository.traditions.size}", Modifier.weight(1f))
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AdminMetricCard("Living Crafts", "${HeritageRepository.livingHeritage.size}", Modifier.weight(1f))
                    AdminMetricCard("UNESCO Listed", "$unescoCount", Modifier.weight(1f))
                    AdminMetricCard("Regions", "${Region.entries.size}", Modifier.weight(1f))
                }
            }

            // Registered User Profile Overview (no sensitive hashes/salts displayed)
            item {
                SectionHeader(
                    title = "Registered Explorer Summary",
                    subtitle = "Non-sensitive local profile status"
                )
            }
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Person,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = uiState.userDisplayName.ifBlank { "No registered explorer yet" },
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = buildString {
                                    if (uiState.userEmail.isNotBlank()) append(uiState.userEmail)
                                    else append("Credentials stored privately on device")
                                    if (uiState.userMobile.isNotBlank()) append(" • ${uiState.userMobile}")
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Security Posture Checklist
            item {
                SectionHeader(
                    title = "Security Controls",
                    subtitle = "Active administrator protections"
                )
            }
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, goldAccent.copy(alpha = 0.45f))
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        SecurityCheckRow("No hardcoded plaintext admin password")
                        SecurityCheckRow("${AdminAuthManager.HASH_ITERATIONS}-iteration salted SHA-256 hashing")
                        SecurityCheckRow("Constant-time hash verification (MessageDigest.isEqual)")
                        SecurityCheckRow("Brute-force lockout (${AdminAuthManager.MAX_FAILED_ATTEMPTS} attempts → 30s cooldown)")
                        SecurityCheckRow("Isolated from regular user progress resets")
                    }
                }
            }

            // Credential Management Actions
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { showChangePasswordDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF14110F),
                            contentColor = goldAccent
                        )
                    ) {
                        Icon(Icons.Rounded.LockReset, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Rotate Admin Password", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = onSignOutAdmin,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.Rounded.AdminPanelSettings, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("End Admin Session")
                    }
                }
            }
        }
    }

    if (showChangePasswordDialog) {
        ChangeAdminPasswordDialog(
            onDismiss = { showChangePasswordDialog = false },
            onSubmit = onChangeAdminPassword
        )
    }
}

@Composable
private fun AdminMetricCard(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SecurityCheckRow(label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = Icons.Rounded.Security,
            contentDescription = null,
            tint = SuccessGreen,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun ChangeAdminPasswordDialog(
    onDismiss: () -> Unit,
    onSubmit: (currentPassword: String, newPassword: String, confirmPassword: String) -> String?
) {
    var currentPwd by remember { mutableStateOf("") }
    var newPwd by remember { mutableStateOf("") }
    var confirmPwd by remember { mutableStateOf("") }
    var showPasswords by remember { mutableStateOf(false) }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    var success by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (success) "Password Rotated" else "Change Admin Password")
        },
        text = {
            if (success) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen)
                    Text("Your administrator password has been securely updated with a fresh random salt.")
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    val transform = if (showPasswords)
                        VisualTransformation.None else PasswordVisualTransformation()
                    OutlinedTextField(
                        value = currentPwd,
                        onValueChange = { currentPwd = it; errorMsg = null },
                        label = { Text("Current Password") },
                        singleLine = true,
                        visualTransformation = transform,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newPwd,
                        onValueChange = { newPwd = it; errorMsg = null },
                        label = { Text("New Strong Password") },
                        singleLine = true,
                        visualTransformation = transform,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            IconButton(onClick = { showPasswords = !showPasswords }) {
                                Icon(
                                    imageVector = if (showPasswords)
                                        Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = if (showPasswords) "Hide passwords" else "Show passwords"
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = confirmPwd,
                        onValueChange = { confirmPwd = it; errorMsg = null },
                        label = { Text("Confirm New Password") },
                        singleLine = true,
                        visualTransformation = transform,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (!errorMsg.isNullOrBlank()) {
                        Text(
                            text = errorMsg!!,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        },
        confirmButton = {
            if (success) {
                Button(onClick = onDismiss) { Text("Done") }
            } else {
                Button(
                    onClick = {
                        val strongErr = AdminAuthManager.validateStrongAdminPassword(newPwd)
                        val matchErr = AuthValidator.validateConfirmPassword(newPwd, confirmPwd)
                        when {
                            currentPwd.isEmpty() -> errorMsg = "Enter your current password."
                            strongErr != null -> errorMsg = strongErr
                            matchErr != null -> errorMsg = matchErr
                            else -> {
                                val err = onSubmit(currentPwd, newPwd, confirmPwd)
                                if (err == null) success = true else errorMsg = err
                            }
                        }
                    }
                ) {
                    Text("Update")
                }
            }
        },
        dismissButton = {
            if (!success) {
                TextButton(onClick = onDismiss) { Text("Cancel") }
            }
        }
    )
}
