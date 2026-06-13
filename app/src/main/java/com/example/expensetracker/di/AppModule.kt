package com.example.expensetracker.di


import android.content.Context
import com.example.expensetracker.db.SavingsGoalDao
import com.example.expensetracker.db.SavingsGoalDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import dagger.hilt.android.qualifiers.ApplicationContext

@Module
@InstallIn (SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SavingsGoalDatabase {
        return SavingsGoalDatabase.getDatabase(context)
    }

    @Provides
    fun provideDao(db: SavingsGoalDatabase): SavingsGoalDao {
        return db.savingsGoalDao()
    }
}