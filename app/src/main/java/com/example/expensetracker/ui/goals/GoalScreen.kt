package com.example.expensetracker.ui.goals

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.unit.dp
import com.example.expensetracker.viewmodel.GoalViewModel
import androidx.compose.runtime.livedata.observeAsState


@Composable
fun GoalScreen(viewModel: GoalViewModel = hiltViewModel()) {
    val goalList by viewModel.allGoals.observeAsState(emptyList())

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        AddGoalScreen(
            onSave = { viewModel.insertGoal(it) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Divider()

        GoalListScreen(goals = goalList)
    }
}
