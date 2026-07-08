package com.example.calculadora

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState) // <--- Corregido aquí
        setContent {
            // Quitamos el "CalculadoraTheme" genérico para evitar errores de importación
            // Usamos el tema por defecto del sistema directamente
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculadoraScreen()
                }
            }
        }
    }
}

@Composable
fun CalculadoraScreen() {
    var num1 by remember { mutableStateOf("") }
    var num2 by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("Resultado: ") }

    val context = LocalContext.current

    fun realizarOperacion(tipo: String) {
        val n1 = num1.toDoubleOrNull()
        val n2 = num2.toDoubleOrNull()

        if (n1 == null || n2 == null) {
            Toast.makeText(context, "Por favor, ingresa números válidos", Toast.LENGTH_SHORT).show()
            return
        }

        resultado = when (tipo) {
            "suma" -> "Resultado: ${n1 + n2}"
            "resta" -> "Resultado: ${n1 - n2}"
            "multiplicacion" -> "Resultado: ${n1 * n2}"
            "division" -> {
                if (n2 == 0.0) {
                    Toast.makeText(context, "No se puede dividir entre cero", Toast.LENGTH_SHORT).show()
                    "Error"
                } else {
                    "Resultado: ${n1 / n2}"
                }
            }
            else -> "Resultado: "
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Operaciones Básicas",
            fontSize = 24.sp,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        OutlinedTextField(
            value = num1,
            onValueChange = { num1 = it },
            label = { Text("Número 1") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = num2,
            onValueChange = { num2 = it },
            label = { Text("Número 2") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { realizarOperacion("suma") }) {
                Text("Sumar")
            }
            Button(onClick = { realizarOperacion("resta") }) {
                Text("Restar")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { realizarOperacion("multiplicacion") }) {
                Text("Multiplicar")
            }
            Button(onClick = { realizarOperacion("division") }) {
                Text("Dividir")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = resultado,
            fontSize = 22.sp,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}