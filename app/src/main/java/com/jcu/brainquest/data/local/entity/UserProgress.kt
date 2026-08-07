package com.jcu.brainquest.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey val subjectName: String,
    val highScore: Int = 0,
    val quizzesCompleted: Int = 0,
    val totalPoints: Int = 0,
    val lastPlayedTimestamp: Long = System.currentTimeMillis()
)
