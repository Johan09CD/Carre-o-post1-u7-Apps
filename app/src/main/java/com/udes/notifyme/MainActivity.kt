package com.udes.notifyme

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.udes.notifyme.ui.theme.NotifyMeTheme

class MainActivity : ComponentActivity() {

    private lateinit var permissionManager: PermissionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        permissionManager = PermissionManager(this)

        setContent {
            NotifyMeTheme {
                var permissionStatus by remember { mutableStateOf("Sin verificar") }
                var statusColor by remember { mutableStateOf(androidx.compose.ui.graphics.Color.Gray) }

                permissionManager.onPermissionGranted = {
                    permissionStatus = "✅ Permiso concedido — las notificaciones están activas"
                    statusColor = androidx.compose.ui.graphics.Color(0xFF2E7D32)
                }
                permissionManager.onPermissionDenied = {
                    permissionStatus = "❌ Permiso denegado — las notificaciones están desactivadas"
                    statusColor = androidx.compose.ui.graphics.Color(0xFFC62828)
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NotifyMeScreen(
                        modifier = Modifier.padding(innerPadding),
                        permissionStatus = permissionStatus,
                        statusColor = statusColor,
                        onRequestPermission = {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                permissionManager.requestNotificationPermission()
                            } else {
                                permissionStatus = "✅ No se requiere permiso en esta versión de Android"
                                statusColor = androidx.compose.ui.graphics.Color(0xFF2E7D32)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun NotifyMeScreen(
    modifier: Modifier = Modifier,
    permissionStatus: String,
    statusColor: androidx.compose.ui.graphics.Color,
    onRequestPermission: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🔔 NotifyMe",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Laboratorio de Notificaciones Push\nUnidad 7 — Aplicaciones Móviles",
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(40.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Estado del permiso",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = permissionStatus,
                    textAlign = TextAlign.Center,
                    color = statusColor,
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onRequestPermission,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(text = "Solicitar permiso de notificaciones", fontSize = 15.sp)
        }

        Spacer(modifier = Modifier.height(32.dp))

        HorizontalDivider()

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Canales configurados:",
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        ChannelItem(
            name = "Notificaciones Generales",
            description = "Avisos del curso y recordatorios",
            importance = "DEFAULT"
        )
        ChannelItem(
            name = "Alertas Urgentes",
            description = "Entregas próximas y fechas límite",
            importance = "HIGH"
        )
        ChannelItem(
            name = "Sincronización Silenciosa",
            description = "Actualizaciones en segundo plano",
            importance = "MIN"
        )
    }
}

@Composable
fun ChannelItem(name: String, description: String, importance: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = name, fontWeight = FontWeight.Medium, fontSize = 13.sp)
                Text(
                    text = description,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = importance,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}