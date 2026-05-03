package com.example.homeworkhelper

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val AppBlue = Color(0xFF2F80ED)

@Composable
fun PracticeScreen(
    modifier: Modifier = Modifier,
    onSpellingClick: () -> Unit,
    onMathClick: () -> Unit
) {
    var message by remember { mutableStateOf("Choose a practice activity.") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.MenuBook,
            contentDescription = "Practice",
            modifier = Modifier.size(80.dp),
            tint = AppBlue
        )
        Text(
            text = "You got this!",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onSpellingClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppBlue,
                contentColor = Color.White
            )
        ) {
            Text("Spelling Practice")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onMathClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppBlue,
                contentColor = Color.White
            )
        ) {
            Text("Math Practice")
        }

        Spacer(modifier = Modifier.height(24.dp))

    }
}