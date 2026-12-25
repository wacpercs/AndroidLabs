package com.example.lunchtray.ui

import androidx.lifecycle.ViewModel
import com.example.lunchtray.model.MenuItem
import com.example.lunchtray.model.OrderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.NumberFormat
import java.util.Locale

class OrderViewModel : ViewModel() {
    private val taxRate = 0.08
    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    fun updateEntree(entree: MenuItem.EntreeItem) {
        updateItem(entree, _uiState.value.entree) { state, item -> state.copy(entree = item) }
    }

    fun updateSideDish(sideDish: MenuItem.SideDishItem) {
        updateItem(sideDish, _uiState.value.sideDish) { state, item -> state.copy(sideDish = item) }
    }

    fun updateAccompaniment(accompaniment: MenuItem.AccompanimentItem) {
        updateItem(accompaniment, _uiState.value.accompaniment) { state, item ->
            state.copy(accompaniment = item)
        }
    }

    fun resetOrder() {
        _uiState.value = OrderUiState()
    }

    private fun <T : MenuItem> updateItem(
        newItem: T,
        previousItem: T?,
        updateState: (OrderUiState, T) -> OrderUiState
    ) {
        _uiState.update { currentState ->
            val previousPrice = previousItem?.price ?: 0.0
            val itemTotalPrice = currentState.itemTotalPrice - previousPrice + newItem.price
            val tax = itemTotalPrice * taxRate
            updateState(currentState, newItem).copy(
                itemTotalPrice = itemTotalPrice,
                orderTax = tax,
                orderTotalPrice = itemTotalPrice + tax
            )
        }
    }
}

fun Double.formatPrice(): String = NumberFormat.getCurrencyInstance(Locale.US).format(this)
