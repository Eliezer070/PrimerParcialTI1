package com.eas.primerparcialti1

import androidx.activity.result.launch
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material.icons.filled.* // Or import specific icons like Icons.Filled.ArrowBack
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.eas.primerparcialti1.ui.theme.PrimerParcialTI1Theme

@Composable
fun RegistrationFormScreen(navController: NavController) {

    // 1. Estados para almacenar los valores de los campos del formulario
    var username by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    var termsAccepted by rememberSaveable { mutableStateOf(false) }

    // Estado para mostrar mensajes (ej. Snackbar)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        // -- USO DE COLUMN --
        // Column es el contenedor principal que organiza todo el formulario verticalmente.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp) // Espacio entre cada elemento
        ) {

            Text(
                text = "Crear una Cuenta",
                style = MaterialTheme.typography.headlineMedium
            )

            // Campo de texto para el nombre de usuario
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Nombre de usuario") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Campo de texto para el email
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Correo electrónico") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )

            // -- USO DE BOX --
            // Box permite superponer el campo de contraseña y el ícono de visibilidad.
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterEnd // Alinea el ícono a la derecha
            ) {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    // Oculta o muestra el texto según el estado de 'passwordVisible'
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation()
                )


            }

            // -- USO DE ROW --
            // Row alinea el Checkbox y el texto de "Acepto los términos" horizontalmente.
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = termsAccepted,
                    onCheckedChange = { termsAccepted = it }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Acepto los términos y condiciones")
            }

            // Espaciador para empujar el botón hacia abajo
            Spacer(modifier = Modifier.weight(1f))

            // Botón de registro
            Button(
                onClick = {
                    // Lógica de validación simple

                },
                modifier = Modifier.fillMaxWidth(),
                enabled = termsAccepted // El botón solo se activa si se aceptan los términos
            ) {
                Text("Registrarse", modifier = Modifier.padding(8.dp))
            }
        }
    }
}

// Preview para visualizar el diseño en Android Studio
@Preview(showBackground = true)
@Composable
fun RegistrationFormScreenPreview() {
    PrimerParcialTI1Theme {
        RegistrationFormScreen(navController = rememberNavController())
    }
}
