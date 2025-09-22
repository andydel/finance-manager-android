package com.financemanager.data.repository

import com.financemanager.data.dao.*
import com.financemanager.data.entity.*
import kotlinx.coroutines.flow.Flow
import java.math.BigDecimal

class FinanceRepository(
    private val userDao: UserDao,
    private val currencyDao: CurrencyDao,
    private val accountDao: AccountDao,
    private val categoryDao: CategoryDao,
    private val transactionDao: TransactionDao
) {

    fun getCurrentUser(): Flow<User?> = userDao.getCurrentUser()

    suspend fun insertUser(user: User): Long = userDao.insertUser(user)

    suspend fun updateUser(user: User) = userDao.updateUser(user)

    fun getAllCurrencies(): Flow<List<Currency>> = currencyDao.getAllCurrencies()

    suspend fun getCurrencyByCode(code: String): Currency? = currencyDao.getCurrencyByCode(code)

    fun getAccountsByUser(userId: Long): Flow<List<Account>> = accountDao.getAccountsByUser(userId)

    fun getAccountsByUserAndType(userId: Long, type: AccountType): Flow<List<Account>> =
        accountDao.getAccountsByUserAndType(userId, type)

    suspend fun insertAccount(account: Account): Long = accountDao.insertAccount(account)

    suspend fun updateAccount(account: Account) = accountDao.updateAccount(account)

    suspend fun deleteAccount(account: Account) = accountDao.deleteAccount(account)

    fun getAllCategories(): Flow<List<Category>> = categoryDao.getAllCategories()

    suspend fun insertCategory(category: Category): Long = categoryDao.insertCategory(category)

    fun getTransactionsByAccount(accountId: Long): Flow<List<Transaction>> =
        transactionDao.getTransactionsByAccount(accountId)

    fun getTransactionsByAccounts(accountIds: List<Long>): Flow<List<Transaction>> =
        transactionDao.getTransactionsByAccounts(accountIds)

    suspend fun insertTransaction(transaction: Transaction): Long = transactionDao.insertTransaction(transaction)

    suspend fun updateTransaction(transaction: Transaction) = transactionDao.updateTransaction(transaction)

    suspend fun deleteTransaction(transaction: Transaction) = transactionDao.deleteTransaction(transaction)

    suspend fun getAccountBalance(accountId: Long): BigDecimal {
        val balance = transactionDao.getAccountBalance(accountId)
        return balance ?: BigDecimal.ZERO
    }

    suspend fun getCurrentAccountsBalance(userId: Long): BigDecimal {
        val accounts = accountDao.getAccountsByUserAndType(userId, AccountType.CURRENT)
        val accountIds = mutableListOf<Long>()
        accounts.collect { accountList ->
            accountIds.addAll(accountList.map { it.id })
        }

        if (accountIds.isEmpty()) return BigDecimal.ZERO

        val balance = transactionDao.getTotalBalanceForAccounts(accountIds)
        return balance ?: BigDecimal.ZERO
    }

    suspend fun getSavingsInvestmentsBalance(userId: Long): BigDecimal {
        val savingsAccounts = accountDao.getAccountsByUserAndType(userId, AccountType.SAVINGS)
        val investmentAccounts = accountDao.getAccountsByUserAndType(userId, AccountType.INVESTMENT)

        val accountIds = mutableListOf<Long>()
        savingsAccounts.collect { accountList ->
            accountIds.addAll(accountList.map { it.id })
        }
        investmentAccounts.collect { accountList ->
            accountIds.addAll(accountList.map { it.id })
        }

        if (accountIds.isEmpty()) return BigDecimal.ZERO

        val balance = transactionDao.getTotalBalanceForAccounts(accountIds)
        return balance ?: BigDecimal.ZERO
    }

    suspend fun getDebtBalance(userId: Long): BigDecimal {
        val accounts = accountDao.getAccountsByUserAndType(userId, AccountType.DEBT)
        val accountIds = mutableListOf<Long>()
        accounts.collect { accountList ->
            accountIds.addAll(accountList.map { it.id })
        }

        if (accountIds.isEmpty()) return BigDecimal.ZERO

        val balance = transactionDao.getTotalBalanceForAccounts(accountIds)
        return balance ?: BigDecimal.ZERO
    }
}