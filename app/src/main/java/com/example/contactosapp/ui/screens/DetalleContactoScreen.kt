package com.example.contactosapp.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleContactoScreen(
    nombre: String,
    telefono: String,
    fotoRes: Int,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    // ── Launcher para solicitar el permiso CALL_PHONE ────────────────────────
    // Se registra aquí (nivel Composable) para poder lanzarlo desde los botones.
    val permissoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (concedido) {
            // Permiso concedido: ejecutar la llamada directa
            ejecutarLlamadaDirecta(context, telefono)
        } else {
            // Permiso rechazado: informar al usuario
            Toast.makeText(
                context,
                "Se necesita el permiso de llamada para usar esta función.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de contacto") },
                navigationIcon = {
                    // Botón de regreso usando popBackStack()
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            // ── Avatar grande ────────────────────────────────────────────────
            AvatarCircular(
                fotoRes = fotoRes,
                nombre = nombre,
                size = 120
            )

            // ── Nombre del contacto ──────────────────────────────────────────
            Text(
                text = nombre,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground
            )

            // ── Card con número de teléfono ──────────────────────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Teléfono",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = telefono,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ── Botón: Abrir marcador (ACTION_DIAL) ──────────────────────────
            // No requiere ningún permiso del usuario.
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:$telefono")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Abrir marcador",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // ── Botón: Llamar directo (ACTION_CALL) ──────────────────────────
            // Requiere el permiso CALL_PHONE. Si no está concedido, lo solicita.
            Button(
                onClick = {
                    val permisoActual = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.CALL_PHONE
                    )
                    if (permisoActual == PackageManager.PERMISSION_GRANTED) {
                        // Ya tenemos permiso → llamar directamente
                        ejecutarLlamadaDirecta(context, telefono)
                    } else {
                        // No tenemos permiso → solicitarlo al sistema
                        permissoLauncher.launch(Manifest.permission.CALL_PHONE)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Llamar directo",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // ── Botón: Compartir contacto (ACTION_SEND) ──────────────────────
            // Abre el chooser del sistema para compartir texto plano.
            // No requiere ningún permiso del usuario.
            Button(
                onClick = {
                    compartirContacto(context, nombre, telefono)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Compartir contacto",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // ── Botón: Regresar ──────────────────────────────────────────────
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Regresar",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

/**
 * Lanza el Intent ACTION_CALL para realizar una llamada directa.
 * Esta función solo debe invocarse si el permiso CALL_PHONE ya está concedido.
 */
private fun ejecutarLlamadaDirecta(context: android.content.Context, telefono: String) {
    val intent = Intent(Intent.ACTION_CALL).apply {
        data = Uri.parse("tel:$telefono")
    }
    context.startActivity(intent)
}

/**
 * Crea y lanza un Intent ACTION_SEND para compartir los datos del contacto
 * como texto plano. El chooser del sistema permite elegir la app destino
 * (WhatsApp, Gmail, SMS, etc.). No requiere permisos.
 *
 * @param context   Contexto de la Activity/Composable.
 * @param nombre    Nombre del contacto a compartir.
 * @param telefono  Teléfono del contacto a compartir.
 */
private fun compartirContacto(
    context: android.content.Context,
    nombre: String,
    telefono: String
) {
    // 1. Crear Intent implícito de tipo texto plano
    val intent = Intent(Intent.ACTION_SEND).apply {
        // 2. Indicar que el contenido es texto sin formato
        type = "text/plain"
        // 3. Texto principal que recibirá la app destino
        putExtra(
            Intent.EXTRA_TEXT,
            "Nombre: $nombre\nTeléfono: $telefono"
        )
        // 4. Asunto (útil para Gmail, correo, etc.)
        putExtra(
            Intent.EXTRA_SUBJECT,
            "Información de contacto"
        )
    }

    // 5. Crear el chooser con un título personalizado para el diálogo del sistema
    val chooser = Intent.createChooser(intent, "Compartir contacto vía")

    // 6. Lanzar el chooser
    context.startActivity(chooser)
}
