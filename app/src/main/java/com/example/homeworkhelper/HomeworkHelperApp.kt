package com.example.homeworkhelper

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color

private val AppBlue = Color(0xFF2F80ED)

@Composable
fun HomeworkHelperApp(
    currentScreen: String,
    onScreenChange: (String) -> Unit
) {
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentScreen == "home",
                    onClick = { onScreenChange("home") },
                    label = { Text("Home") },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = AppBlue,
                        selectedTextColor = AppBlue,
                        indicatorColor = AppBlue.copy(alpha = 0.2f)
                    )
                )

                NavigationBarItem(
                    selected = currentScreen == "practice" ||
                            currentScreen == "spellingPractice" ||
                            currentScreen == "mathPractice",
                    onClick = { onScreenChange("practice") },
                    label = { Text("Practice") },
                    icon = { Icon(Icons.Default.Edit, contentDescription = "Practice") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = AppBlue,
                        selectedTextColor = AppBlue,
                        indicatorColor = AppBlue.copy(alpha = 0.2f)
                    )
                )

                NavigationBarItem(
                    selected = currentScreen == "history",
                    onClick = { onScreenChange("history") },
                    label = { Text("History") },
                    icon = { Icon(Icons.Default.History, contentDescription = "History") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = AppBlue,
                        selectedTextColor = AppBlue,
                        indicatorColor = AppBlue.copy(alpha = 0.2f)
                    )
                )

                NavigationBarItem(
                    selected = currentScreen == "profile",
                    onClick = { onScreenChange("profile") },
                    label = { Text("Profile") },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = AppBlue,
                        selectedTextColor = AppBlue,
                        indicatorColor = AppBlue.copy(alpha = 0.2f)
                    )
                )
            }
        }
    ) { paddingValues ->
        when (currentScreen) {
            "home" -> HomeScreen(
                modifier = Modifier.padding(paddingValues),
                onSpellingClick = { onScreenChange("spellingPractice") },
                onMathClick = { onScreenChange("mathPractice") },
                onHistoryClick = { onScreenChange("history") }
            )

            "practice" -> PracticeScreen(
                modifier = Modifier.padding(paddingValues),
                onSpellingClick = { onScreenChange("spellingPractice") },
                onMathClick = { onScreenChange("mathPractice") }
            )

            "history" -> HistoryScreen(
                modifier = Modifier.padding(paddingValues)
            )

            "profile" -> ProfileScreen(
                modifier = Modifier.padding(paddingValues)
            )
            "spellingPractice" -> SpellingPracticeScreen(
                modifier = Modifier.padding(paddingValues),
                onBackClick = { onScreenChange("practice") }
            )

            "mathPractice" -> MathPracticeScreen(
                modifier = Modifier.padding(paddingValues),
                onBackClick = { onScreenChange("practice") }
            )
        }
    }
}