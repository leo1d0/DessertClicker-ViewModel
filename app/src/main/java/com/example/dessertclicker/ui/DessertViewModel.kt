package com.example.dessertclicker.ui

import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel de Dessert Clicker.
 *
 * Contiene la lógica de la app (sumar ventas, ingresos y elegir el postre a mostrar)
 * que antes estaba en MainActivity. Expone el estado como StateFlow de solo lectura
 * (patrón de flujo unidireccional de datos: la UI solo observa y envía eventos).
 */
class DessertViewModel(
    private val desserts: List<Dessert> = Datasource.dessertList
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        DessertUiState(
            currentDessertPrice = desserts.first().price,
            currentDessertImageId = desserts.first().imageId
        )
    )
    val uiState: StateFlow<DessertUiState> = _uiState.asStateFlow()

    /** Se llama cada vez que el usuario toca el postre. */
    fun onDessertClicked() {
        _uiState.update { state ->
            val dessertsSold = state.dessertsSold + 1
            val nextIndex = determineDessertIndex(dessertsSold)
            state.copy(
                currentDessertIndex = nextIndex,
                revenue = state.revenue + state.currentDessertPrice,
                dessertsSold = dessertsSold,
                currentDessertImageId = desserts[nextIndex].imageId,
                currentDessertPrice = desserts[nextIndex].price
            )
        }
    }

    /**
     * Devuelve el índice del postre que corresponde según la cantidad vendida.
     * La lista está ordenada por startProductionAmount.
     */
    private fun determineDessertIndex(dessertsSold: Int): Int {
        var dessertIndex = 0
        for (index in desserts.indices) {
            if (dessertsSold >= desserts[index].startProductionAmount) {
                dessertIndex = index
            } else {
                break
            }
        }
        return dessertIndex
    }
}
