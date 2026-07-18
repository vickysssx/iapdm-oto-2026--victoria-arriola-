package com.iapdm.registroempleados.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.iapdm.registroempleados.model.Empleado

/**
 * Lista vertical de empleados registrados (LazyColumn).
 */
@Composable
fun ListaEmpleados(
    empleados: List<Empleado>,
    onEliminar: (Empleado) -> Unit,
    modifier: Modifier = Modifier
) {
    if (empleados.isEmpty()) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = "Todavía no hay empleados registrados.",
                style = MaterialTheme.typography.bodyLarge
            )
        }
        return
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(empleados, key = { it.id }) { empleado ->
            ItemEmpleado(empleado = empleado, onEliminar = onEliminar)
        }
    }
}
