package com.example.moneymate.data.repository

import androidx.lifecycle.LiveData
import com.example.moneymate.data.local.Transaction
import com.example.moneymate.data.local.TransactionDao

class TransactionRepository(private val dao: TransactionDao) {

    val allTransactions: LiveData<List<Transaction>> = dao.getAllTransactions()
    val totalIncome: LiveData<Double> = dao.getTotalByType("income")
    val totalExpense: LiveData<Double> = dao.getTotalByType("expense")

    suspend fun insert(transaction: Transaction) = dao.insertTransaction(transaction)
    suspend fun delete(transaction: Transaction) = dao.deleteTransaction(transaction)
}
