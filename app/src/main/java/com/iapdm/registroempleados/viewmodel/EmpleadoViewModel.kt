package com.iapdm.registroempleados.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.iapdm.registroempleados.model.Empleado

/**
 * ViewModel encargado de manejar el estado de la lista de empleados.
 *
 * La lista se expone como un "state" observable (mutableStateOf) para que
 * Jetpack Compose recomponga automáticamente la UI cada vez que cambie.
 */
class EmpleadoViewModel : ViewModel() {

    // Estado observable: cada vez que se reasigna "empleados", Compose recompone la UI.
    var empleados by mutableStateOf<List<Empleado>>(emptyList())
        private set

    // Contador simple para generar IDs únicos.
    private var siguienteId = 1

    fun agregarEmpleado(
        nombreCompleto: String,
        cargo: String,
        departamento: String,
        salario: String,
        fechaContratacion: String
    ) {
        val nuevoEmpleado = Empleado(
            id = siguienteId++,
            nombreCompleto = nombreCompleto,
            cargo = cargo,
            departamento = departamento,
            salario = salario,
            fechaContratacion = fechaContratacion
        )
        // Se crea una nueva lista (inmutable) para que Compose detecte el cambio de estado.
        empleados = empleados + nuevoEmpleado
    }

    fun eliminarEmpleado(empleado: Empleado) {
        empleados = empleados.filter { it.id != empleado.id }
    }
}
