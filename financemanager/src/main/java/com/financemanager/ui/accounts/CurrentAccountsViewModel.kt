package com.financemanager.ui.accounts

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.financemanager.data.database.FinanceDatabase
import com.financemanager.data.entity.Account
import com.financemanager.data.entity.AccountType
import com.financemanager.data.entity.Currency
import com.financemanager.data.entity.User
import com.financemanager.data.repository.FinanceRepository
import kotlinx.coroutines.launch

class CurrentAccountsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FinanceRepository

    private val _currentUser = MutableLiveData<User?>()

    val accounts: LiveData<List<Account>>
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

        accounts = MutableLiveData<List<Account>>().apply {
            currentUser.observeForever { user ->
                if (user != null) {
                    repository.getAccountsByUserAndType(user.id, AccountType.CURRENT)
                        .asLiveData().observeForever { accountList ->
                            value = accountList
                        }
                }
            }
        }
    }

    fun addAccount(account: Account) {
        viewModelScope.launch {
            repository.insertAccount(account)
        }
    }

    fun deleteAccount(account: Account) {
        viewModelScope.launch {
            repository.deleteAccount(account)
        }
    }
}