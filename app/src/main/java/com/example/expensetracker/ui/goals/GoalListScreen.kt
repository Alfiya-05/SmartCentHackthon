package com.example.expensetracker.ui.goals

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.expensetracker.model.SavingsGoal

@Composable
fun GoalListScreen(goals: List<SavingsGoal>) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(goals) { goal ->
            GoalCard(goal = goal)
        }
    }
}

@Composable
fun GoalCard(goal: SavingsGoal) {
    val progress = (goal.savedAmount / goal.targetAmount).coerceIn(0.0, 1.0)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(goal.title, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Saved ₹${goal.savedAmount} of ₹${goal.targetAmount}")
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = progress.toFloat(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text("Deadline: ${goal.deadline}", style = MaterialTheme.typography.bodySmall)
        }
    }
}
