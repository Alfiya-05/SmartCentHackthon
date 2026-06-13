package com.example.expensetracker.model
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "savings_goals")
data class SavingsGoal(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,                 // e.g. "Trip to Goa"
    val targetAmount: Double,         // e.g. 5000.0
    val savedAmount: Double,          // e.g. 1500.0
    val deadline: String,             // e.g. "2025-07-31"
    val createdAt: Long = System.currentTimeMillis()  // Timestamp for when goal was added
)
