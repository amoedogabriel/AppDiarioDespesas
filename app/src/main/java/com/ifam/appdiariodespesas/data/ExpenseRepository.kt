package com.ifam.appdiariodespesas.data


import kotlinx.coroutines.flow.Flow


class ExpenseRepository(private val dao: ExpenseDao) {
    fun getAll(): Flow<List<Expense>> = dao.getAllExpenses()
    fun getByCategory(cat: String): Flow<List<Expense>> = dao.getByCategory(cat)
    suspend fun insert(expense: Expense) = dao.insert(expense)
    suspend fun delete(expense: Expense) = dao.delete(expense)
    fun getTotal(): Flow<Double?> = dao.getTotalExpenses()
}