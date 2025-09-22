package com.financemanager.data.dao

import androidx.room.*
import com.financemanager.data.entity.Account
import com.financemanager.data.entity.AccountType
import kotlinx.coroutines.flow.Flow

@Dao
interface AccountDao {

    @Query("SELECT * FROM accounts WHERE userId = :userId ORDER BY name")
    fun getAccountsByUser(userId: Long): Flow<List<Account>>

    @Query("SELECT * FROM accounts WHERE userId = :userId AND type = :type ORDER BY name")
    fun getAccountsByUserAndType(userId: Long, type: AccountType): Flow<List<Account>>

    @Query("SELECT * FROM accounts WHERE id = :id")
    suspend fun getAccountById(id: Long): Account?

    @Insert
    suspend fun insertAccount(account: Account): Long

    @Update
    suspend fun updateAccount(account: Account)

    @Delete
    suspend fun deleteAccount(account: Account)

    @Query("DELETE FROM accounts WHERE userId = :userId")
    suspend fun deleteAccountsByUser(userId: Long)
}