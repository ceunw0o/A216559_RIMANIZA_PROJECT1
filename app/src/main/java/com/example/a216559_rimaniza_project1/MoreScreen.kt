package com.example.a216559_rimaniza_project1

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


//MoreScreen: Display user profile based on Sign Up and interactive settings
@Composable
fun MoreScreen(
    viewModel: MoodViewModel,
    onNavigate: (String) -> Unit
) {
    val context = LocalContext.current
    val bg = MaterialTheme.colorScheme.background
    val white = MaterialTheme.colorScheme.surface
    val purple = MaterialTheme.colorScheme.primary
    val lightPurple = MaterialTheme.colorScheme.primaryContainer
    val textColor = MaterialTheme.colorScheme.onSurface
    val greyText = MaterialTheme.colorScheme.onSurfaceVariant

    var dummyReminderSwitch by remember { mutableStateOf(true) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    val userName = viewModel.registeredUser?.name ?: viewModel.currentUserName
    val userEmail = viewModel.registeredUser?.email ?: "No email registered"
    val userPhone = viewModel.registeredUser?.phone ?: "Not provided"
    val userGender = viewModel.registeredUser?.gender ?: "Not specified"

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Logout", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to logout?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        viewModel.logout()
                        onNavigate("login")
                    }
                ) {
                    Text("Yes", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showLogoutDialog = false }
                ) {
                    Text("Cancel", color = textColor)
                }
            },
            shape = RoundedCornerShape(16.dp)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
    ) {
        Lab3TopBar(
            title = "More",
            showMonthNav = false
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
        ) {
            item {
                Text(
                    text = "More Options",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = purple
                )

                Spacer(modifier = Modifier.height(16.dp))
            }

            // ===== PROFILE HEADER CARD =====
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            Toast.makeText(context, "Logged in as: $userName ($userEmail)", Toast.LENGTH_SHORT).show()
                        },
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(lightPurple),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "👤",
                                fontSize = 32.sp
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {
                            Text(
                                text = userName.uppercase(),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = textColor
                            )

                            Spacer(modifier = Modifier.height(3.dp))

                            Text(
                                text = userEmail,
                                style = MaterialTheme.typography.bodyMedium,
                                color = greyText
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Surface(
                                shape = RoundedCornerShape(50.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerHigh
                            ) {
                                Text(
                                    text = "Daylio Member • Project 1",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = purple,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
            }

            // ===== GENERAL SETTINGS CARD =====
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "GENERAL",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = greyText
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        MoreOptionRow(
                            icon = "🔔",
                            title = "Daily Reminders",
                            subtitle = "Daily at 8:00 PM",
                            onClick = {
                                Toast.makeText(context, "Daily Reminders toggled", Toast.LENGTH_SHORT).show()
                            },
                            trailing = {
                                Switch(
                                    checked = dummyReminderSwitch,
                                    onCheckedChange = {
                                        dummyReminderSwitch = it
                                        Toast.makeText(context, "Reminders: ${if (it) "ON" else "OFF"}", Toast.LENGTH_SHORT).show()
                                    }
                                )
                            }
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        MoreOptionRow(
                            icon = "🌙",
                            title = "Dark Mode",
                            subtitle = "Switch between light & dark theme",
                            onClick = {
                                viewModel.isDarkMode = !viewModel.isDarkMode
                                Toast.makeText(context, "Dark Mode: ${if (viewModel.isDarkMode) "ON" else "OFF"}", Toast.LENGTH_SHORT).show()
                            },
                            trailing = {
                                Switch(
                                    checked = viewModel.isDarkMode,
                                    onCheckedChange = {
                                        viewModel.isDarkMode = it
                                        Toast.makeText(context, "Dark Mode: ${if (it) "ON" else "OFF"}", Toast.LENGTH_SHORT).show()
                                    }
                                )
                            }
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        MoreOptionRow(
                            icon = "🌐",
                            title = "Language",
                            subtitle = "English (US)",
                            onClick = {
                                Toast.makeText(context, "Language is set to English (US)", Toast.LENGTH_SHORT).show()
                            },
                            trailing = { Text(text = "›", fontSize = 22.sp, color = greyText) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
            }

            // ===== DATA & BACKUP CARD =====
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "DATA & GOALS",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = greyText
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        MoreOptionRow(
                            icon = "☁️",
                            title = "Export & Backup",
                            subtitle = "Google Drive Auto Backup",
                            onClick = {
                                Toast.makeText(context, "Google Drive Backup synced successfully!", Toast.LENGTH_SHORT).show()
                            },
                            trailing = { Text(text = "›", fontSize = 22.sp, color = greyText) }
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        MoreOptionRow(
                            icon = "🎯",
                            title = "Goals & Habits",
                            subtitle = "3 Active Goals",
                            onClick = {
                                Toast.makeText(context, "Goals & Habits: 3 active goals in progress", Toast.LENGTH_SHORT).show()
                            },
                            trailing = { Text(text = "›", fontSize = 22.sp, color = greyText) }
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        MoreOptionRow(
                            icon = "📊",
                            title = "Export Entries (CSV / PDF)",
                            subtitle = "Download monthly summary",
                            onClick = {
                                Toast.makeText(context, "Monthly report exported successfully!", Toast.LENGTH_SHORT).show()
                            },
                            trailing = { Text(text = "›", fontSize = 22.sp, color = greyText) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
            }

            // ===== ACCOUNT & STUDENT INFO CARD =====
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "ACCOUNT & STUDENT INFO",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = greyText
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        MoreOptionRow(
                            icon = "👤",
                            title = "Registered Name",
                            subtitle = userName,
                            onClick = {
                                Toast.makeText(context, "Name: $userName", Toast.LENGTH_SHORT).show()
                            },
                            trailing = null
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        MoreOptionRow(
                            icon = "📧",
                            title = "Registered Email",
                            subtitle = userEmail,
                            onClick = {
                                Toast.makeText(context, "Email: $userEmail", Toast.LENGTH_SHORT).show()
                            },
                            trailing = null
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        MoreOptionRow(
                            icon = "📞",
                            title = "Phone Number",
                            subtitle = userPhone,
                            onClick = {
                                Toast.makeText(context, "Phone: $userPhone", Toast.LENGTH_SHORT).show()
                            },
                            trailing = null
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        MoreOptionRow(
                            icon = "🚻",
                            title = "Gender",
                            subtitle = userGender,
                            onClick = {
                                Toast.makeText(context, "Gender: $userGender", Toast.LENGTH_SHORT).show()
                            },
                            trailing = null
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        MoreOptionRow(
                            icon = "✨",
                            title = "App Version",
                            subtitle = "mymood v1.0.0 (Daylio Edition)",
                            onClick = {
                                Toast.makeText(context, "MyMood App v1.0.0 - Project 1 SDG 3", Toast.LENGTH_SHORT).show()
                            },
                            trailing = null
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                Button(
                    onClick = { showLogoutDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.onErrorContainer
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "Logout",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun MoreOptionRow(
    icon: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit = {},
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = icon,
                    fontSize = 18.sp
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (trailing != null) {
            Spacer(modifier = Modifier.width(10.dp))
            trailing()
        }
    }
}
