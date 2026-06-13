package com.example.expensetracker.db
import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.expensetracker.model.SavingsGoal


@Dao
interface SavingsGoalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGoal(goal: SavingsGoal)

    @Update
    suspend fun updateGoal(goal: SavingsGoal)

    @Delete
    suspend fun deleteGoal(goal: SavingsGoal)

    @Query("SELECT * FROM savings_goals ORDER BY deadline ASC")
    fun getAllGoals(): LiveData<List<SavingsGoal>>

    @Query("SELECT * FROM savings_goals WHERE id = :goalId LIMIT 1")
    suspend fun getGoalById(goalId: Int): SavingsGoal?

    @Query("UPDATE savings_goals SET savedAmount = savedAmount + :amount WHERE id = :goalId")
    suspend fun addToSavedAmount(goalId: Int, amount: Double)

    @Query("DELETE FROM savings_goals")
    suspend fun deleteAllGoals()
}