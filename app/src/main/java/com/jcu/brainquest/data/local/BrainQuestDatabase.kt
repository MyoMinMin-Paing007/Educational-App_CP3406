package com.jcu.brainquest.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.jcu.brainquest.data.local.dao.BrainQuestDao
import com.jcu.brainquest.data.local.entity.Badge
import com.jcu.brainquest.data.local.entity.QuizQuestion
import com.jcu.brainquest.data.local.entity.UserProgress

@Database(entities = [UserProgress::class, QuizQuestion::class, Badge::class], version = 1)
@TypeConverters(Converters::class)
abstract class BrainQuestDatabase : RoomDatabase() {
    abstract fun dao(): BrainQuestDao
}
