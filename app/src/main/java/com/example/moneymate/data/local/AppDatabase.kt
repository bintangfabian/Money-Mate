package com.example.moneymate.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Transaction::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun transactionDao(): TransactionDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "moneymate_database"
                )
                    .addCallback(SeedCallback(scope))
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class SeedCallback(private val scope: CoroutineScope) : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch(Dispatchers.IO) {
                        val dao = database.transactionDao()
                        val now = System.currentTimeMillis()
                        dao.insertTransaction(
                            Transaction(
                                title = "Transportasi",
                                amount = 15000.0,
                                category = "Transportasi",
                                type = "expense",
                                date = now,
                                note = ""
                            )
                        )
                        dao.insertTransaction(
                            Transaction(
                                title = "Shopping",
                                amount = 176000.0,
                                category = "Shopping",
                                type = "expense",
                                date = now - 86_400_000,
                                note = ""
                            )
                        )
                        dao.insertTransaction(
                            Transaction(
                                title = "Uang Saku",
                                amount = 350000.0,
                                category = "Uang Saku",
                                type = "income",
                                date = now - 172_800_000,
                                note = ""
                            )
                        )
                    }
                }
            }
        }
    }
}
