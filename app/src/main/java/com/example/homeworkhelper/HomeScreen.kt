package com.example.homeworkhelper

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip

private val AppBlue = Color(0xFF2F80ED)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onSpellingClick: () -> Unit,
    onMathClick: () -> Unit,
    onHistoryClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Homework Helper",
            style = MaterialTheme.typography.headlineMedium,
            color = AppBlue
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Face,
                contentDescription = "Student",
                modifier = Modifier.size(28.dp),
                tint = AppBlue
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Hi Stella!",
                style = MaterialTheme.typography.bodyLarge
            )
        }
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 8.dp),
            color = AppBlue
        )

        Text(
            text = "Today's Homework",
            style = MaterialTheme.typography.titleMedium
        )

        HomeworkRow("Spelling", "10 Words", onSpellingClick)
        HomeworkRow("Math", "10 Problems", onMathClick)

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 8.dp),
            color = AppBlue
        )

        Text(
            text = "Recent Activity",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            ResultCard(
                title = "Spelling Test",
                score = "90%",
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            ResultCard(
                title = "Math Quiz",
                score = "80%",
                modifier = Modifier.weight(1f)
            )
        }

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 8.dp),
            color = AppBlue
        )

        Text(
            text = "Today's Progress",
            style = MaterialTheme.typography.titleMedium
        )

        ProgressRow("Spelling", 0.70f, "70%")
        ProgressRow("Math", 0.25f, "25%")

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 14.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = Icons.Default.Star, contentDescription = "Star", tint = Color(0xFFFFC107), modifier = Modifier.size(28.dp))

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Keep up the good work!",
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Composable
fun HomeworkRow(
    subject: String,
    amount: String,
    onStartClick: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.width(140.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(subject)

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    amount,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = onStartClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppBlue,
                    contentColor = Color.White
                ),
                modifier = Modifier.width(95.dp)
            ) {
                Text("Start")
            }
        }
    }
}

@Composable
fun ResultCard(
    title: String,
    score: String,
    modifier: Modifier = Modifier
) {
    val scoreNumber = score.removeSuffix("%").toIntOrNull() ?: 0

    val badgeColor = when {
        scoreNumber >= 90 -> Color(0xFF4CAF50)
        scoreNumber >= 80 -> Color(0xFFFFEB3B)
        scoreNumber >= 70 -> Color(0xFFFF9800)
        else -> Color(0xFFF44336)
    }

    Card(
        modifier = modifier.padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(6.dp))

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = badgeColor,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = score,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Black,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun ProgressRow(label: String, progress: Float, percent: String) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label)
            Text(percent)
        }

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50)),
            color = AppBlue,
            trackColor = AppBlue.copy(alpha = 0.2f)
        )
    }
}