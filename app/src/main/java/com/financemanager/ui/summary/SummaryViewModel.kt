package com.financemanager.ui.summary

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.financemanager.data.database.FinanceDatabase
import com.financemanager.data.entity.User
import com.financemanager.data.repository.FinanceRepository
import kotlinx.coroutines.launch
import java.math.BigDecimal

class SummaryViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FinanceRepository

    private val _currentUser = MutableLiveData<User?>()
    private val _currentBalance = MutableLiveData<BigDecimal>()
    private val _savingsBalance = MutableLiveData<BigDecimal>()
    private val _debtBalance = MutableLiveData<BigDecimal>()
    private val _totalWealth = MutableLiveData<BigDecimal>()

    val currentBalance: LiveData<BigDecimal> = _currentBalance
    val savingsBalance: LiveData<BigDecimal> = _savingsBalance
    val debtBalance: LiveData<BigDecimal> = _debtBalance
    val totalWealth: LiveData<BigDecimal> = _totalWealth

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
            if (user != null) {
                loadBalances(user.id)
            }
        }
    }

    private fun loadBalances(userId: Long) {
        viewModelScope.launch {
            val current = repository.getCurrentAccountsBalance(userId)
            val savings = repository.getSavingsInvestmentsBalance(userId)
            val debt = repository.getDebtBalance(userId)

            _currentBalance.value = current
            _savingsBalance.value = savings
            _debtBalance.value = debt
            _totalWealth.value = current.add(savings).subtract(debt)
        }
    }
}