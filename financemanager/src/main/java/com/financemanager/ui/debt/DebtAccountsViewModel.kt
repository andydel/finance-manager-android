package com.financemanager.ui.debt

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.financemanager.data.database.FinanceDatabase
import com.financemanager.data.entity.Account
import com.financemanager.data.entity.AccountType
import com.financemanager.data.entity.User
import com.financemanager.data.repository.FinanceRepository
import kotlinx.coroutines.launch

class DebtAccountsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FinanceRepository

    private val _currentUser = MutableLiveData<User?>()

    val accounts: LiveData<List<Account>>

    init {
        val database = FinanceDatabase.getDatabase(application)
        repository = FinanceRepository(
            database.userDao(),
            database.currencyDao(),
            database.accountDao(),
            database.categoryDao(),
            database.transactionDao()
        )

        repository.getCurrentUser().asLiveData().observeForever { user ->
            _currentUser.value = user
        }

        accounts = MutableLiveData<List<Account>>().apply {
            viewModelScope.launch {
                _currentUser.observeForever { user ->
                    if (user != null) {
                        repository.getAccountsByUserAndType(user.id, AccountType.DEBT)
                            .asLiveData().observeForever { accountList ->
                                value = accountList
                            }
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