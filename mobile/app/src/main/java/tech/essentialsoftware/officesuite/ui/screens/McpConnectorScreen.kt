package tech.essentialsoftware.officesuite.ui.screens

import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun McpConnectorScreen() {
    var email by remember { mutableStateOf("") }
    var connectedAccount by remember { mutableStateOf<String?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Conector MCP",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Conecta tu cuenta para usar herramientas MCP desde Essential Office Suite.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                shape = MaterialTheme.shapes.extraLarge
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Cloud,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = connectedAccount?.let { "Cuenta conectada" } ?: "Conecta tu cuenta",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = connectedAccount ?: "Introduce el correo de tu cuenta para continuar.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    if (connectedAccount == null) {
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("Correo de la cuenta") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Button(
                            onClick = { connectedAccount = email.trim() },
                            enabled = Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
                        ) {
                            Icon(Icons.Rounded.Link, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Conectar cuenta")
                        }
                    } else {
                        Button(
                            onClick = {
                                connectedAccount = null
                                email = ""
                            }
                        ) {
                            Text("Desconectar")
                        }
                    }
                }
            }
        }
        item {
            Text(
                text = "Qué incluye",
                style = MaterialTheme.typography.titleLarge
            )
        }
        item {
            McpFeatureRow(
                icon = Icons.Rounded.AccountCircle,
                title = "Cuenta",
                description = "Autenticación con tu correo."
            )
        }
        item {
            McpFeatureRow(
                icon = Icons.Rounded.Security,
                title = "Sesiones seguras",
                description = "Controla el acceso desde tu cuenta."
            )
        }
        item {
            Text(
                text = "Vista previa de la interfaz. La conexión real requiere el servicio backend.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun McpFeatureRow(
    icon: ImageVector,
    title: String,
    description: String
) {
    Card {
        ListItem(
            headlineContent = { Text(title) },
            supportingContent = { Text(description) },
            leadingContent = { Icon(icon, contentDescription = null) }
        )
    }
}
