package com.financemanager.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import android.content.Context
import com.financemanager.data.dao.*
import com.financemanager.data.entity.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        User::class,
        Currency::class,
        Account::class,
        Category::class,
        Transaction::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FinanceDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun currencyDao(): CurrencyDao
    abstract fun accountDao(): AccountDao
    abstract fun categoryDao(): CategoryDao
    abstract fun transactionDao(): TransactionDao

    companion object {
        @Volatile
        private var INSTANCE: FinanceDatabase? = null

        fun getDatabase(context: Context): FinanceDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FinanceDatabase::class.java,
                    "finance_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateDatabase(database)
                    }
                }
            }
        }

        private suspend fun populateDatabase(database: FinanceDatabase) {
            val currencyDao = database.currencyDao()
            val categoryDao = database.categoryDao()

            val currencies = listOf(
                Currency("USD", "US Dollar", "$"),
                Currency("EUR", "Euro", "€"),
                Currency("GBP", "British Pound", "£"),
                Currency("JPY", "Japanese Yen", "¥"),
                Currency("CAD", "Canadian Dollar", "C$"),
                Currency("AUD", "Australian Dollar", "A$"),
                Currency("CHF", "Swiss Franc", "CHF"),
                Currency("CNY", "Chinese Yuan", "¥"),
                Currency("INR", "Indian Rupee", "₹")
            )
            currencyDao.insertCurrencies(currencies)

            val defaultCategories = listOf(
                Category(name = "Food & Dining", color = "#FF5722", isDefault = true),
                Category(name = "Transportation", color = "#795548", isDefault = true),
                Category(name = "Shopping", color = "#E91E63", isDefault = true),
                Category(name = "Entertainment", color = "#9C27B0", isDefault = true),
                Category(name = "Bills & Utilities", color = "#2196F3", isDefault = true),
                Category(name = "Healthcare", color = "#4CAF50", isDefault = true),
                Category(name = "Education", color = "#FF9800", isDefault = true),
                Category(name = "Travel", color = "#00BCD4", isDefault = true),
                Category(name = "Income", color = "#8BC34A", isDefault = true),
                Category(name = "Investment", color = "#3F51B5", isDefault = true),
                Category(name = "Other", color = "#607D8B", isDefault = true)
            )
            categoryDao.insertCategories(defaultCategories)
        }
    }
}