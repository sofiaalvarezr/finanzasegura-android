package com.finanzasegura.data.repository

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class Transaction(
    val id: String,
    val description: String,
    val amount: Double,
    val timestamp: Long
)

interface EncryptedTransactionDao {
    suspend fun getRecentTransactions(limit: Int): List<Transaction>
    suspend fun insertTransactions(items: List<Transaction>)
}

interface RemoteFinanceApi {
    suspend fun fetchLatestTransactions(): List<Transaction>
}


class TransactionRepository(
    private val localDao: EncryptedTransactionDao,
    private val remoteApi: RemoteFinanceApi,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {

    suspend fun getTransactions(forceRefresh: Boolean = false): Result<List<Transaction>> =
        withContext(ioDispatcher) {
            try {
                if (forceRefresh) {
                    val remoteData = remoteApi.fetchLatestTransactions()
                    localDao.insertTransactions(remoteData)
                }
                val cachedData = localDao.getRecentTransactions(limit = 50)
                Result.success(cachedData)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
}
