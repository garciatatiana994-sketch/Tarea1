package com.example.actividad01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.actividad01.ui.theme.Actividad01Theme // Import correcto

// 🔹 Enum para distinguir tipo de transacción
enum class TipoTransaccion {
    GASTO, INGRESO
}

// 🔹 Clase de datos para la transacción
data class Transaccion(
    val titulo: String,
    val fecha: String,
    val monto: Double,
    val tipo: TipoTransaccion
)

// 🔹 Colores personalizados
val RojoGasto = Color(0xFFD32F2F)      // Rojo para egresos
val VerdeIngreso = Color(0xFF388E3C)   // Verde para ingresos

// 🔹 Composable para mostrar una sola transacción
@Composable
fun ItemTransaccion(transaccion: Transaccion) {
    val colorTexto = when (transaccion.tipo) {
        TipoTransaccion.GASTO -> RojoGasto
        TipoTransaccion.INGRESO -> VerdeIngreso
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = transaccion.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    color = colorTexto
                )
                Text(
                    text = transaccion.fecha,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
            Text(
                text = "S/${"%.2f".format(transaccion.monto)}",
                style = MaterialTheme.typography.titleMedium,
                color = colorTexto
            )
        }
    }
}

// 🔹 Composable para mostrar lista completa
@Composable
fun ListaTransacciones(transacciones: List<Transaccion>) {
    LazyColumn {
        items(transacciones) { transaccion ->
            ItemTransaccion(transaccion)
        }
    }
}

// 🔹 Pantalla principal con datos de prueba
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val transacciones = listOf(
        Transaccion("Ingreso", "25/08/2025", 3000.0, TipoTransaccion.INGRESO),
        Transaccion("Mercado", "24/08/2025", 150.0, TipoTransaccion.GASTO),
        Transaccion("Transporte", "22/08/2025", 50.0, TipoTransaccion.GASTO),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Mis Transacciones")
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            ListaTransacciones(transacciones)
        }
    }
}

// 🔹 Actividad principal
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Actividad01Theme {
                MainScreen()
            }
        }
    }
}

// 🔹 Preview para Compose
@Preview(showBackground = true)
@Composable
fun PreviewMainScreen() {
    Actividad01Theme {
        MainScreen()
    }
}
