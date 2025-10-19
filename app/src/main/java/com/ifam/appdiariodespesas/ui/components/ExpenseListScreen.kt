package com.ifam.appdiariodespesas.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ifam.appdiariodespesas.data.Expense
import com.ifam.appdiariodespesas.util.FormatUtils
import com.ifam.appdiariodespesas.vm.ExpenseViewModel

@Composable
fun ExpenseListScreen(vm: ExpenseViewModel, modifier: Modifier = Modifier) {
    val expenses by vm.filteredExpenses.collectAsState()
    val total by vm.total.collectAsState()
    val categories = listOf("Todas", "Comida", "Transporte", "Lazer", "Outros")

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {

        AddExpenseForm(vm = vm)
        Spacer(modifier = Modifier.height(16.dp))


        TotalHeader(total = total)
        Spacer(modifier = Modifier.height(16.dp))


        CategoryFilter(
            categories = categories,
            onCategorySelected = { category ->
                vm.filterByCategory(category)
            }
        )
        Spacer(modifier = Modifier.height(16.dp))


        LazyColumn {
            items(expenses, key = { it.id }) { expense ->
                ExpenseItem(
                    expense = expense,
                    onDelete = { vm.deleteExpense(expense) }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun TotalHeader(total: Double) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Total de Despesas", style = MaterialTheme.typography.titleMedium)
            Text(
                text = FormatUtils.formatCurrency(total),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun CategoryFilter(categories: List<String>, onCategorySelected: (String) -> Unit) {
    var selectedCategory by remember { mutableStateOf("Todas") }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        categories.forEach { category ->
            Button(
                onClick = {
                    selectedCategory = category
                    onCategorySelected(category)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedCategory == category) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                    contentColor = if (selectedCategory == category) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text(category)
            }
        }
    }
}

@Composable
fun ExpenseItem(expense: Expense, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = expense.description, fontWeight = FontWeight.Bold)
                Text(text = expense.category, style = MaterialTheme.typography.bodySmall)
                Text(text = FormatUtils.formatDate(expense.date), style = MaterialTheme.typography.bodySmall)
            }
            Text(
                text = FormatUtils.formatCurrency(expense.amount),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Excluir Despesa")
            }
        }
    }
}
