package com.example.dessertclicker.ui

import androidx.annotation.DrawableRes
import com.example.dessertclicker.data.Datasource

/**
 * Estado de la UI de Dessert Clicker.
 *
 * Contiene todos los datos que antes se manejaban con rememberSaveable dentro del
 * composable DessertClickerApp(). Al vivir dentro del ViewModel, este estado sobrevive
 * a los cambios de configuración (por ejemplo, rotar la pantalla).
 */
data class DessertUiState(
    val currentDessertIndex: Int = 0,
    val dessertsSold: Int = 0,
    val revenue: Int = 0,
    val currentDessertPrice: Int = Datasource.dessertList[0].price,
    @DrawableRes val currentDessertImageId: Int = Datasource.dessertList[0].imageId
)
