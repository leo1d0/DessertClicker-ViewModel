# Dessert Clicker – Práctica: ViewModel

**Asignatura:** Aplicaciones Móviles Nativas – ULEAM (Paralelo A)
**Estudiante:** Leonardo David Ortiz Satizabal

Solución de la práctica [Agrega un ViewModel a Dessert Clicker](https://developer.android.com/codelabs/basic-android-kotlin-compose-practice-viewmodel),
partiendo del código inicial de Google (rama `main` del repositorio oficial), después del codelab
[Etapas del ciclo de vida de una actividad](https://developer.android.com/codelabs/basic-android-kotlin-compose-activity-lifecycle).

## Cambios realizados
- `ui/DessertUiState.kt`: data class con todo el estado de la pantalla (ventas, ingresos, postre actual).
- `ui/DessertViewModel.kt`: ViewModel con la lógica (`onDessertClicked`, elección del postre) y `StateFlow` de solo lectura.
- `MainActivity.kt`: se eliminó `rememberSaveable` y `determineDessertToShow`; la UI usa `viewModel()` y `collectAsState()`.
- Dependencia `androidx.lifecycle:lifecycle-viewmodel-compose`.
- Pruebas unitarias en `app/src/test/.../DessertViewModelTest.kt`.

El estado ahora sobrevive a la rotación de pantalla porque vive en el ViewModel.
