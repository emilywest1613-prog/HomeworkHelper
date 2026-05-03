package com.example.homeworkhelper

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val AppBlue = Color(0xFF2F80ED)

@Composable
fun HistoryScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "History",
            style = MaterialTheme.typography.headlineMedium,
            color = AppBlue
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = AppBlue.copy(alpha = 0.1f)
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                Text(
                    text = "Spelling Results",
                    style = MaterialTheme.typography.titleLarge,
                    color = AppBlue
                )

                Spacer(modifier = Modifier.height(10.dp))

                ScoreRow(label = "Last Test", score = 90)

                Spacer(modifier = Modifier.height(6.dp))

                Text("Words Correct: 9 out of 10")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = AppBlue.copy(alpha = 0.1f)
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                Text(
                    text = "Math Results",
                    style = MaterialTheme.typography.titleLarge,
                    color = AppBlue
                )

                Spacer(modifier = Modifier.height(10.dp))

                ScoreRow(label = "Last Quiz", score = 80)

                Spacer(modifier = Modifier.height(6.dp))

                Text("Problems Correct: 8 out of 10")
            }
        }
    }
}

@Composable
fun ScoreRow(label: String, score: Int) {

    val badgeColor = when {
        score >= 90 -> Color(0xFF4CAF50)
        score >= 80 -> Color(0xFFFFEB3B)
        score >= 70 -> Color(0xFFFF9800)
        else -> Color(0xFFF44336)
    }

    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(label)

        Box(
            modifier = Modifier
                .background(badgeColor, shape = CircleShape)
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Text(
                text = "$score%",
                color = Color.Black
            )
        }
    }
}