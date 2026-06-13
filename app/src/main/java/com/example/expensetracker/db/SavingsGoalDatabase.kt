package com.example.expensetracker.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.expensetracker.model.SavingsGoal

@Database(entities = [SavingsGoal::class], version = 1, exportSchema = false)
abstract class SavingsGoalDatabase : RoomDatabase() {

    abstract fun savingsGoalDao(): SavingsGoalDao

    companion object {
        @Volatile
        private var INSTANCE: SavingsGoalDatabase? = null

        fun getDatabase(context: Context): SavingsGoalDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SavingsGoalDatabase::class.java,
                    "savings_goal_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
