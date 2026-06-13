package com.example.expensetracker.repository

import androidx.lifecycle.LiveData
import com.example.expensetracker.model.SavingsGoal
import com.example.expensetracker.db.SavingsGoalDao
import javax.inject.Inject

class GoalRepository @Inject constructor(private val goalDao: SavingsGoalDao) {

    val allGoals: LiveData<List<SavingsGoal>> = goalDao.getAllGoals()

    suspend fun insert(goal: SavingsGoal) {
        goalDao.insertGoal(goal)
    }

    suspend fun update(goal: SavingsGoal) {
        goalDao.updateGoal(goal)
    }

    suspend fun delete(goal: SavingsGoal) {
        goalDao.deleteGoal(goal)
    }

    suspend fun addToGoal(goalId: Int, amount: Double) {
        goalDao.addToSavedAmount(goalId, amount)
    }
}
