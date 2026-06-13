package com.example.expensetracker.ui.goals

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.expensetracker.model.SavingsGoal

@Composable
fun AddGoalScreen(
    onSave: (SavingsGoal) -> Unit,
    modifier: Modifier = Modifier
) {
    var title by remember { mutableStateOf("") }
    var target by remember { mutableStateOf("") }
    var deadline by remember { mutableStateOf("") }

    Column(modifier = modifier.fillMaxWidth()) {
        Text("Create a Savings Goal", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Goal Title") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Manual numeric filter instead of KeyboardOptions
        OutlinedTextField(
            value = target,
            onValueChange = {
                if (it.all { ch -> ch.isDigit() || ch == '.' }) {
                    target = it
                }
            },
            label = { Text("Target Amount") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = deadline,
            onValueChange = { deadline = it },
            label = { Text("Deadline (YYYY-MM-DD)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (title.isNotBlank() && target.isNotBlank() && deadline.isNotBlank()) {
                    onSave(
                        SavingsGoal(
                            title = title,
                            targetAmount = target.toDoubleOrNull() ?: 0.0,
                            savedAmount = 0.0,
                            deadline = deadline
                        )
                    )
                    title = ""
                    target = ""
                    deadline = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Goal")
        }
    }
}
