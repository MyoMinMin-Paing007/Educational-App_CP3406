package com.jcu.brainquest.data.remote

import com.jcu.brainquest.data.local.entity.QuizQuestion
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("{month}/{day}/date?json")
    suspend fun getDateFact(
        @Path("month") month: Int,
        @Path("day") day: Int
    ): FactResponse

    @GET("questions/{subject}")
    suspend fun fetchQuestions(
        @Path("subject") subject: String
    ): List<QuizQuestion>
}

data class FactResponse(
    val text: String,
    val year: Int,
    val number: Int,
    val found: Boolean,
    val type: String
)
