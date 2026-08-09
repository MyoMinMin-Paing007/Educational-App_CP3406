package com.jcu.brainquest.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jcu.brainquest.ui.viewmodels.StatsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(
    onNavigateBack: () -> Unit,
    viewModel: StatsViewModel = hiltViewModel()
) {
    val progressList by viewModel.allProgress.collectAsState()
    val badges by viewModel.allBadges.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Learning Stats") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Subject Progress", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            
            if (progressList.isEmpty()) {
                item { Text("Start a quiz to see your progress!") }
            } else {
                items(progressList) { progress ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(progress.subjectName, style = MaterialTheme.typography.titleMedium)
                            Text("High Score: ${progress.highScore}")
                            Text("Quizzes Finished: ${progress.quizzesCompleted}")
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text("My Badges", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }

            if (badges.isEmpty()) {
                item { Text("Complete challenges to earn badges!") }
            } else {
                items(badges) { badge ->
                    ListItem(
                        headlineContent = { Text(badge.name) },
                        supportingContent = { Text(badge.description) },
                        trailingContent = {
                            if (badge.isUnlocked) {
                                Icon(
                                    Icons.Default.Star,
                                    contentDescription = "Unlocked",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            } else {
                                Icon(
                                    Icons.Default.Lock,
                                    contentDescription = "Locked",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    )
                }
            }
        }
    }
}
