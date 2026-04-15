package com.example.moneymate.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.moneymate.MoneyMateApp
import com.example.moneymate.data.local.Transaction
import com.example.moneymate.data.repository.TransactionRepository
import kotlinx.coroutines.launch

class TransactionViewModel(app: Application) : AndroidViewModel(app) {

    private val repository: TransactionRepository =
        (app as MoneyMateApp).repository

    val allTransactions: LiveData<List<Transaction>> = repository.allTransactions
    val totalIncome: LiveData<Double> = repository.totalIncome
    val totalExpense: LiveData<Double> = repository.totalExpense

    val totalBalance: MediatorLiveData<Double> = MediatorLiveData<Double>().apply {
        value = 0.0
        addSource(totalIncome) { recompute() }
        addSource(totalExpense) { recompute() }
    }

    private fun recompute() {
        val income = totalIncome.value ?: 0.0
        val expense = totalExpense.value ?: 0.0
        totalBalance.value = income - expense
    }

    fun insert(transaction: Transaction) = viewModelScope.launch {
        repository.insert(transaction)
    }

    fun delete(transaction: Transaction) = viewModelScope.launch {
        repository.delete(transaction)
    }
}
