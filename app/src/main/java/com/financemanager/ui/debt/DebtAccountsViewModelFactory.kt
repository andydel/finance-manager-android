package com.financemanager.ui.debt

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class DebtAccountsViewModelFactory(private val application: Application) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DebtAccountsViewModel::class.java)) {
            return DebtAccountsViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}