package com.example.a216559_rimaniza_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a216559_rimaniza_project1.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    private val moodViewModel: MoodViewModel by viewModels() //create viewmodel kt paling atas supaya 6 screen boleh guna viewmodel yg sama

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme(darkTheme = moodViewModel.isDarkMode) {
                MyMoodNavigation(moodViewModel)
            }
        }
    }
}

@Composable
fun MyMoodNavigation(viewModel: MoodViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: "home"

    Scaffold( //nav bar
        bottomBar = {
            if (currentRoute != "login" && currentRoute != "signup") {
                Lab3BottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        if (route == "add_entry") {
                            viewModel.resetForm()
                        }
                        navController.navigate(route) {
                            popUpTo("home") { inclusive = (route == "home") }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavHost(
                navController = navController,
                startDestination = "login"
            ) {
                composable("login") {
                    LoginScreen(
                        viewModel = viewModel,
                        onLoginSuccess = {
                            navController.navigate("home") {
                                popUpTo("login") { inclusive = true }
                            }
                        },
                        onNavigateToSignUp = {
                            navController.navigate("signup")
                        }
                    )
                }

                composable("signup") {
                    SignUpScreen(
                        viewModel = viewModel,
                        onSignUpSuccess = {
                            navController.navigate("login") {
                                popUpTo("signup") { inclusive = true }
                            }
                        },
                        onBackToLogin = {
                            navController.popBackStack()
                        }
                    )
                }

                composable("home") {
                    HomeScreen(
                        viewModel = viewModel,
                        onNavigate = { route ->
                            navController.navigate(route)
                        }
                    )
                }

                composable("add_entry") {
                    AddEntryScreen(
                        viewModel = viewModel,
                        onSave = {
                            viewModel.saveEntry()
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                            }
                        },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable("stats") {
                    StatsScreen(
                        viewModel = viewModel,
                        onNavigate = { route -> navController.navigate(route) }
                    )
                }

                composable("calendar") {
                    CalendarScreen(
                        viewModel = viewModel,
                        onNavigate = { route -> navController.navigate(route) }
                    )
                }

                composable("entry_details") {
                    EntryDetailsScreen(
                        viewModel = viewModel,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable("more") {
                    MoreScreen(
                        viewModel = viewModel,
                        onNavigate = { route ->
                            if (route == "login") {
                                navController.navigate("login") {
                                    popUpTo("home") { inclusive = true }
                                }
                            } else {
                                navController.navigate(route)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun Lab3TopBar(
    title: String,
    onPrevMonth: () -> Unit = {},
    onNextMonth: () -> Unit = {},
    showMonthNav: Boolean = true,
    onDiamondClick: () -> Unit = {}
) {
    val bg = MaterialTheme.colorScheme.background
    val purple = MaterialTheme.colorScheme.primary
    val lightPurple = MaterialTheme.colorScheme.primaryContainer
    val textColor = MaterialTheme.colorScheme.onSurface

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(bg)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(lightPurple)
                .clickable { onDiamondClick() },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.diamond),
                contentDescription = "Diamond",
                modifier = Modifier.size(28.dp)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showMonthNav) {
                IconButton(onClick = onPrevMonth) {
                    Text(
                        text = "‹",
                        fontSize = 30.sp,
                        color = purple,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = textColor
            )

            if (showMonthNav) {
                IconButton(onClick = onNextMonth) {
                    Text(
                        text = "›",
                        fontSize = 30.sp,
                        color = purple,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceContainerHigh),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.magnifier),
                contentDescription = "Search",
                modifier = Modifier.size(34.dp)
            )
        }
    }
}

@Composable
fun Lab3BottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    val purple = MaterialTheme.colorScheme.primary
    val greyText = MaterialTheme.colorScheme.onSurfaceVariant

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavImageItem(
            imageRes = R.drawable.entries,
            label = "Entries",
            color = if (currentRoute == "home") purple else greyText
        ) {
            onNavigate("home")
        }

        NavImageItem(
            imageRes = R.drawable.stats,
            label = "Stats",
            color = if (currentRoute == "stats") purple else greyText
        ) {
            onNavigate("stats")
        }

        NavImageItem(
            imageRes = R.drawable.calander,
            label = "Calendar",
            color = if (currentRoute == "calendar") purple else greyText
        ) {
            onNavigate("calendar")
        }

        NavItem(
            emoji = "⋯",
            label = "More",
            color = if (currentRoute == "more") purple else greyText
        ) {
            onNavigate("more")
        }

        // PLUS button
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(purple)
                .clickable { onNavigate("add_entry") },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "+",
                fontSize = 30.sp,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
fun NavItem(
    emoji: String,
    label: String,
    color: Color,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = emoji,
            fontSize = 22.sp
        )

        Text(
            text = label,
            fontSize = 11.sp,
            color = color
        )
    }
}

@Composable
fun NavImageItem(
    imageRes: Int,
    label: String,
    color: Color,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = label,
            modifier = Modifier.size(26.dp)
        )

        Text(
            text = label,
            fontSize = 11.sp,
            color = color
        )
    }
}
