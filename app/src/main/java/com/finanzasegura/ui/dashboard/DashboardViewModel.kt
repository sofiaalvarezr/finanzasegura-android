package com.finanzasegura.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finanzasegura.data.repository.Transaction
import com.finanzasegura.data.repository.TransactionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DashboardUiState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val transactions: List<Transaction> = emptyList(),
    val errorMessage: String? = null
)

class DashboardViewModel(
    private val repository: TransactionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    fun onBiometricVerified() {
        _uiState.update { it.copy(isAuthenticated = true, errorMessage = null) }
        loadTransactions(forceRefresh = true)
    }

    fun loadTransactions(forceRefresh: Boolean = false) {
        if (!_uiState.value.isAuthenticated) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            repository.getTransactions(forceRefresh)
                .onSuccess { list ->
                    _uiState.update {
                        it.copy(isLoading = false, transactions = list)
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.localizedMessage ?: "Error al cargar datos"
                        )
                    }
                }
        }
    }
}
