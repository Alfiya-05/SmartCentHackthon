package com.example.expensetracker.viewmodel

import androidx.lifecycle.*
import com.example.expensetracker.model.SavingsGoal
import com.example.expensetracker.repository.GoalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GoalViewModel @Inject constructor(
    private val repository: GoalRepository
) : ViewModel() {

    val allGoals: LiveData<List<SavingsGoal>> = repository.allGoals

    fun insertGoal(goal: SavingsGoal) = viewModelScope.launch {
        repository.insert(goal)
    }

    fun updateGoal(goal: SavingsGoal) = viewModelScope.launch {
        repository.update(goal)
    }

    fun deleteGoal(goal: SavingsGoal) = viewModelScope.launch {
        repository.delete(goal)
    }

    fun addToSavedAmount(goalId: Int, amount: Double) = viewModelScope.launch {
        repository.addToGoal(goalId, amount)
    }
}
