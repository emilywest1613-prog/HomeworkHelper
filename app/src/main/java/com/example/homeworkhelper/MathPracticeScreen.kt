package com.example.homeworkhelper

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val AppBlue = Color(0xFF2F80ED)

data class MathQuestion(
    val question: String,
    val correctAnswer: String
)

@Composable
fun MathPracticeScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit
) {
    val questions = listOf(
        MathQuestion("8 + 7 = ?", "15"),
        MathQuestion("6 x 4 = ?", "24"),
        MathQuestion("9 + 5 = ?", "14"),
        MathQuestion("7 x 3 = ?", "21"),
        MathQuestion("12 - 5 = ?", "7")
    )

    var currentIndex by remember { mutableStateOf(0) }
    var answer by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Type your answer.") }

    val currentQuestion = questions[currentIndex]

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Math Practice",
            style = MaterialTheme.typography.headlineMedium,
            color = AppBlue
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("Solve:")

        Text(
            text = currentQuestion.question,
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = answer,
            onValueChange = { answer = it },
            label = { Text("Type your answer") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                message = if (answer.trim() == currentQuestion.correctAnswer) {
                    "Correct! Great job!"
                } else {
                    "Try again!"
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppBlue,
                contentColor = Color.White
            )
        ) {
            Text("Check Answer")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(message)

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                currentIndex = (currentIndex + 1) % questions.size
                answer = ""
                message = "Type your answer."
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppBlue,
                contentColor = Color.White
            )
        ) {
            Text("Next Problem")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Practice")
        }
    }
}