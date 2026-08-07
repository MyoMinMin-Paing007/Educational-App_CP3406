package com.jcu.brainquest.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "questions")
data class QuizQuestion(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subject: String,
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val difficulty: String = "Easy",
    val explanation: String? = null
)
