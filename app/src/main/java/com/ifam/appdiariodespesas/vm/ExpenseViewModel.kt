package com.ifam.appdiariodespesas.vm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ifam.appdiariodespesas.data.Expense
import com.ifam.appdiariodespesas.data.ExpenseDatabase
import com.ifam.appdiariodespesas.data.ExpenseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {
    private val repo: ExpenseRepository
    private val _expenses = MutableStateFlow<List<Expense>>(emptyList())
    val expenses: StateFlow<List<Expense>> = _expenses.asStateFlow()

    private val _total = MutableStateFlow(0.0)
    val total: StateFlow<Double> = _total.asStateFlow()

    private val _filteredExpenses = MutableStateFlow<List<Expense>>(emptyList())
    val filteredExpenses: StateFlow<List<Expense>> = _filteredExpenses.asStateFlow()

    init {
        val db = ExpenseDatabase.getDatabase(application)
        repo = ExpenseRepository(db.expenseDao())

        viewModelScope.launch {
            repo.getAll().collect { list ->
                _expenses.value = list
                _filteredExpenses.value = list
            }
        }

        viewModelScope.launch {
            repo.getTotal().collect { t ->
                _total.value = t ?: 0.0
            }
        }
    }

    fun addExpense(description: String, amount: Double, category: String, dateMillis: Long) {
        viewModelScope.launch {
            repo.insert(Expense(description = description, amount = amount, category = category, date = dateMillis))
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            repo.delete(expense)
        }
    }

    fun filterByCategory(category: String) {
        viewModelScope.launch {
            if (category == "Todas") {
                _filteredExpenses.value = _expenses.value
            } else {
                repo.getByCategory(category).collect { list ->
                    _filteredExpenses.value = list
                }
            }
        }
    }
}
