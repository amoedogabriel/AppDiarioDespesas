package com.ifam.appdiariodespesas.data


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow


@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses_table ORDER BY date DESC")
    fun getAllExpenses(): Flow<List<Expense>>


    @Insert
    suspend fun insert(expense: Expense)


    @Delete
    suspend fun delete(expense: Expense)


    @Query("SELECT SUM(amount) FROM expenses_table")
    fun getTotalExpenses(): Flow<Double?>


    @Query("SELECT * FROM expenses_table WHERE category = :cat ORDER BY date DESC")
    fun getByCategory(cat: String): Flow<List<Expense>>
}