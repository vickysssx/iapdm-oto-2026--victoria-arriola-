package com.iapdm.registroempleados.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.iapdm.registroempleados.model.Empleado

/**
 * Representa un dato individual (cargo, departamento, salario o fecha)
 * dentro del LazyRow del item.
 */
private data class DatoEmpleado(val etiqueta: String, val valor: String)

/**
 * Tarjeta que representa a un único empleado dentro del LazyColumn.
 *
 * Estructura pedida por la consigna:
 *  1) Nombre completo destacado arriba.
 *  2) LazyRow debajo con el resto de los datos.
 *  3) Botón "Eliminar" abajo.
 */
@Composable
fun ItemEmpleado(
    empleado: Empleado,
    onEliminar: (Empleado) -> Unit,
    modifier: Modifier = Modifier
) {
    val datos = listOf(
        DatoEmpleado("Cargo", empleado.cargo),
        DatoEmpleado("Departamento", empleado.departamento),
        DatoEmpleado("Salario", empleado.salario),
        DatoEmpleado("Contratación", empleado.fechaContratacion)
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {

            // 1) Nombre completo destacado.
            Text(
                text = empleado.nombreCompleto,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Column(modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)) {
                // 2) LazyRow con el resto de los datos, cada uno en su propia "chip".
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(datos) { dato ->
                        Column(
                            modifier = Modifier
                                .background(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = dato.etiqueta,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = dato.valor,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }

            // 3) Botón de eliminación.
            OutlinedButton(
                onClick = { onEliminar(empleado) },
                modifier = Modifier.align(Alignment.End),
                colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Eliminar")
            }
        }
    }
}
