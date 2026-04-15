package com.example.moneymate

import android.app.Application
import com.example.moneymate.data.local.AppDatabase
import com.example.moneymate.data.repository.TransactionRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class MoneyMateApp : Application() {
    private val applicationScope = CoroutineScope(SupervisorJob())
    val database by lazy { AppDatabase.getDatabase(this, applicationScope) }
    val repository by lazy { TransactionRepository(database.transactionDao()) }
}
