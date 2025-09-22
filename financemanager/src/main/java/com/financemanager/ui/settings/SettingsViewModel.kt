package com.financemanager.ui.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.financemanager.data.database.FinanceDatabase
import com.financemanager.data.entity.Currency
import com.financemanager.data.entity.User
import com.financemanager.data.repository.FinanceRepository
import kotlinx.coroutines.launch

class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FinanceRepository

    val currentUser: LiveData<User?>
    val currencies: LiveData<List<Currency>>

    init {
        val database = FinanceDatabase.getDatabase(application)
        repository = FinanceRepository(
            database.userDao(),
            database.currencyDao(),
            database.accountDao(),
            database.categoryDao(),
            database.transactionDao()
        )

        currentUser = repository.getCurrentUser().asLiveData()
        currencies = repository.getAllCurrencies().asLiveData()
    }

    fun updateUser(user: User) {
        viewModelScope.launch {
            repository.updateUser(user)
        }
    }

    fun createUser(user: User) {
        viewModelScope.launch {
            repository.insertUser(user)
        }
    }
}