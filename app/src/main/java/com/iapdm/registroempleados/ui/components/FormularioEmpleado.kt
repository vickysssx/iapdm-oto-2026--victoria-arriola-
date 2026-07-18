package com.iapdm.registroempleados.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Formulario para el ingreso de un nuevo empleado.
 *
 * @param onAgregar callback que se dispara al presionar "Agregar", con los datos ya validados.
 */
@Composable
fun FormularioEmpleado(
    onAgregar: (
        nombreCompleto: String,
        cargo: String,
        departamento: String,
        salario: String,
        fechaContratacion: String
    ) -> Unit,
    modifier: Modifier = Modifier
) {
    var nombreCompleto by remember { mutableStateOf("") }
    var cargo by remember { mutableStateOf("") }
    var departamento by remember { mutableStateOf("") }
    var salario by remember { mutableStateOf("") }
    var fechaContratacion by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = "Registrar empleado", style = MaterialTheme.typography.titleMedium)

            OutlinedTextField(
                value = nombreCompleto,
                onValueChange = { nombreCompleto = it },
                label = { Text("Nombre completo") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = cargo,
                onValueChange = { cargo = it },
                label = { Text("Cargo") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = departamento,
                onValueChange = { departamento = it },
                label = { Text("Departamento") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = salario,
                onValueChange = { salario = it },
                label = { Text("Salario") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = fechaContratacion,
                onValueChange = { fechaContratacion = it },
                label = { Text("Fecha de contratación (dd/mm/aaaa)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            error?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)
            }

            Button(
                onClick = {
                    if (nombreCompleto.isBlank() || cargo.isBlank() || departamento.isBlank() ||
                        salario.isBlank() || fechaContratacion.isBlank()
                    ) {
                        error = "Completá todos los campos antes de agregar."
                        return@Button
                    }
                    error = null
                    onAgregar(nombreCompleto, cargo, departamento, salario, fechaContratacion)

                    // Limpiar el formulario luego de agregar.
                    nombreCompleto = ""
                    cargo = ""
                    departamento = ""
                    salario = ""
                    fechaContratacion = ""
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Agregar")
            }
        }
    }
}
