package com.jcu.brainquest.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jcu.brainquest.ui.viewmodels.QuizViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    onNavigateBack: () -> Unit,
    viewModel: QuizViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Science Quest") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (uiState.isFinished) {
                Text("Quest Completed!", style = MaterialTheme.typography.displayMedium)
                Text("Your Score: ${uiState.score}", fontSize = 24.sp)
                Spacer(modifier = Modifier.height(32.dp))
                Button(onClick = onNavigateBack) {
                    Text("Go Home")
                }
            } else if (uiState.questions.isNotEmpty()) {
                val currentQuestion = uiState.questions[uiState.currentQuestionIndex]
                
                LinearProgressIndicator(
                    progress = (uiState.currentQuestionIndex + 1).toFloat() / uiState.questions.size,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .semantics { 
                            contentDescription = "Question ${uiState.currentQuestionIndex + 1} of ${uiState.questions.size}"
                        }
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                Text(
                    text = "Question ${uiState.currentQuestionIndex + 1} of ${uiState.questions.size}",
                    style = MaterialTheme.typography.labelLarge
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = currentQuestion.questionText,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                currentQuestion.options.forEachIndexed { index, option ->
                    val isSelected = uiState.selectedOption == index
                    val isCorrect = index == currentQuestion.correctAnswerIndex

                    Button(
                        onClick = { viewModel.selectOption(index) },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        enabled = uiState.selectedOption == null,
                        colors = when {
                            isSelected && isCorrect -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                            isSelected && !isCorrect -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                            else -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant, contentColor = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(option, fontSize = 18.sp)
                            if (uiState.selectedOption != null && index == currentQuestion.correctAnswerIndex) {
                                Icon(Icons.Default.Check, contentDescription = "Correct answer")
                            } else if (isSelected && !isCorrect) {
                                Icon(Icons.Default.Close, contentDescription = "Incorrect")
                            }
                        }
                    }
                }
                
                uiState.feedbackMessage?.let {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(it, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { viewModel.nextQuestion() }) {
                        Text("Continue")
                    }
                }
            } else {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(16.dp))
                Text("Loading questions…")
            }
        }
    }
}
