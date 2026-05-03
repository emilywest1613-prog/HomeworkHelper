package com.example.homeworkhelper

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val AppBlue = Color(0xFF2F80ED)

data class SpellingQuestion(
    val correct: String,
    val choices: List<String>
)

@Composable
fun SpellingPracticeScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit
) {
    val questions = listOf(
        SpellingQuestion("because", listOf("because", "becawse", "becos", "becuse")),
        SpellingQuestion("friend", listOf("freind", "friend", "frend", "freand")),
        SpellingQuestion("school", listOf("school", "skool", "scool", "schol"))
    )

    var currentIndex by remember { mutableStateOf(0) }
    var message by remember { mutableStateOf("Choose the correct spelling.") }
    var selectedAnswer by remember { mutableStateOf("") }

    val currentQuestion = questions[currentIndex]

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Spelling Practice",
            style = MaterialTheme.typography.headlineMedium,
            color = AppBlue
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Which word is spelled correctly?",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        currentQuestion.choices.forEach { choice ->
            Button(
                onClick = {
                    selectedAnswer = choice
                    message = if (choice == currentQuestion.correct) {
                        "Correct! Great job!"
                    } else {
                        "Try again!"
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppBlue,
                    contentColor = Color.White
                )
            ) {
                Text(choice)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(message)

        if (selectedAnswer.isNotBlank()) {
            Text("You selected: $selectedAnswer")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                currentIndex = (currentIndex + 1) % questions.size
                message = "Choose the correct spelling."
                selectedAnswer = ""
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppBlue,
                contentColor = Color.White
            )
        ) {
            Text("Next Word")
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