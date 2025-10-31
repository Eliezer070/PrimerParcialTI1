package com.eas.primerparcialti1

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.eas.primerparcialti1.ui.theme.PrimerParcialTI1Theme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navController: NavController, itemId: String?) {
        // Scaffold proporciona una estructura básica de Material Design (app bar, contenido, etc.)
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Detalle del Ítem") },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Volver atrás"
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            // Column permite apilar los elementos verticalmente.
            // Se le añade un padding que viene del Scaffold para que el contenido no quede debajo de la TopAppBar.
            // El verticalScroll permite que la pantalla sea scrollable si el contenido es muy largo.
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()), // Permite el scroll vertical
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // IMAGEN DEL ÍTEM
                Image(
                    painter = painterResource(id = R.drawable.perfil), // Usa tu imagen
                    contentDescription = "Imagen del ítem",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .clip(RoundedCornerShape(12.dp)), // Bordes redondeados para la imagen
                    contentScale = ContentScale.Crop // Escala la imagen para que llene el espacio sin deformarse
                )

                Spacer(modifier = Modifier.height(24.dp)) // Espacio vertical

                // TÍTULO DEL ÍTEM
                Text(
                    text = "Título Increíble del Producto",
                    style = MaterialTheme.typography.headlineLarge,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp)) // Espacio vertical

                // DESCRIPCIÓN DEL ÍTEM
                Text(
                    text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
                            "Sed non risus. Suspendisse lectus tortor, dignissim sit amet, " +
                            "adipiscing nec, ultricies sed, dolor. Cras elementum ultrices diam. " ,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Justify // Justifica el texto para un look más limpio
                )

                Spacer(modifier = Modifier.height(32.dp))

                // BOTÓN DE ACCIÓN
                Button(
                    onClick = { /* Acción, por ejemplo, añadir al carrito */ },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Añadir al Carrito", modifier = Modifier.padding(8.dp))
                }

                Text(text = "Pantalla de Detalles")
                Text(text = "ID del item: $itemId")
                Button(onClick = {
                    // Regresa a la pantalla anterior
                    navController.popBackStack()
                }) {
                    Text("Volver")
                }
            }
        }
}

@Preview(showBackground = true)
@Composable
fun ItemDetailScreenPreview() {
    PrimerParcialTI1Theme {
        // Para la preview, usamos un NavController de mentira con rememberNavController()
        DetailScreen(navController = rememberNavController(), "Hola")
    }
}
