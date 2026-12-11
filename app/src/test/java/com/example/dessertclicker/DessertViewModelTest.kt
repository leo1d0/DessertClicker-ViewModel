package com.example.dessertclicker

import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.ui.DessertViewModel
import org.junit.Assert.assertEquals
import org.junit.Test

class DessertViewModelTest {

    private val desserts = Datasource.dessertList

    @Test
    fun estadoInicial_muestraPrimerPostreSinVentas() {
        val vm = DessertViewModel()
        val state = vm.uiState.value
        assertEquals(0, state.dessertsSold)
        assertEquals(0, state.revenue)
        assertEquals(desserts[0].imageId, state.currentDessertImageId)
        assertEquals(desserts[0].price, state.currentDessertPrice)
    }

    @Test
    fun unClic_sumaUnaVentaYElPrecioDelCupcake() {
        val vm = DessertViewModel()
        vm.onDessertClicked()
        val state = vm.uiState.value
        assertEquals(1, state.dessertsSold)
        assertEquals(5, state.revenue)
    }

    @Test
    fun cincoClics_cambiaADonut() {
        val vm = DessertViewModel()
        repeat(5) { vm.onDessertClicked() }
        val state = vm.uiState.value
        // 5 cupcakes x $5 = $25 y al llegar a 5 ventas aparece el donut
        assertEquals(25, state.revenue)
        assertEquals(1, state.currentDessertIndex)
        assertEquals(desserts[1].imageId, state.currentDessertImageId)
        assertEquals(desserts[1].price, state.currentDessertPrice)
    }

    @Test
    fun veinteClics_ingresosCorrectosYEclair() {
        val vm = DessertViewModel()
        repeat(20) { vm.onDessertClicked() }
        val state = vm.uiState.value
        // 5 x $5 + 15 x $10 = $175
        assertEquals(175, state.revenue)
        assertEquals(2, state.currentDessertIndex)
    }
}
