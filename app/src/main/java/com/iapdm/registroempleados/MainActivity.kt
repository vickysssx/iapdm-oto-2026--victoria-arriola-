package com.iapdm.registroempleados

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.iapdm.registroempleados.ui.components.FormularioEmpleado
import com.iapdm.registroempleados.ui.components.ListaEmpleados
import com.iapdm.registroempleados.ui.theme.RegistroEmpleadosTheme
import com.iapdm.registroempleados.viewmodel.EmpleadoViewModel

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "MainActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegistroEmpleadosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RegistroEmpleadosApp()
                }
            }
        }
    }

    // --- Ciclo de vida de la Activity: se registra un log en cada callback pedido ---

    override fun onStart() {
        super.onStart()
        Log.i(TAG, "onStart")
    }

    override fun onStop() {
        super.onStop()
        Log.i(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG, "onDestroy")
    }
}

/**
 * Pantalla principal: formulario de ingreso arriba y lista de empleados debajo.
 * El estado de la lista vive en el EmpleadoViewModel (mutableStateOf).
 */
@Composable
fun RegistroEmpleadosApp(viewModel: EmpleadoViewModel = viewModel()) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Registro de Empleados") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            FormularioEmpleado(
                onAgregar = { nombre, cargo, departamento, salario, fecha ->
                    viewModel.agregarEmpleado(nombre, cargo, departamento, salario, fecha)
                }
            )

            HorizontalDivider()

            ListaEmpleados(
                empleados = viewModel.empleados,
                onEliminar = { empleado -> viewModel.eliminarEmpleado(empleado) },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 4.dp)
            )
        }
    }
}
