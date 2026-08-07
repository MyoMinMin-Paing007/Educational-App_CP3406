package com.jcu.brainquest.di

import android.content.Context
import androidx.room.Room
import com.jcu.brainquest.data.local.BrainQuestDatabase
import com.jcu.brainquest.data.local.dao.BrainQuestDao
import com.jcu.brainquest.data.remote.ApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): BrainQuestDatabase {
        return Room.databaseBuilder(
            context,
            BrainQuestDatabase::class.java,
            "brainquest_db"
        ).build()
    }

    @Provides
    fun provideDao(db: BrainQuestDatabase): BrainQuestDao = db.dao()

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://numbersapi.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
}
