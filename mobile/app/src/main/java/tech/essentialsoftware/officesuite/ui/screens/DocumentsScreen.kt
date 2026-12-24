package tech.essentialsoftware.officesuite.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class OfficeDocument(
    val title: String,
    val category: String,
    val modified: String
)

@Composable
fun DocumentsScreen() {
    var documents by remember {
        mutableStateOf(
            listOf(
                OfficeDocument("Propuesta comercial.docx", "Documento", "Editado ayer"),
                OfficeDocument("Presupuesto 2026.xlsx", "Hoja de cálculo", "Editado el lunes"),
                OfficeDocument("Reunión trimestral.pptx", "Presentación", "Editado el viernes")
            )
        )
    }
    var showDialog by remember { mutableStateOf(false) }
    var newTitle by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 24.dp, end = 24.dp, top = 24.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Documentos",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "Todos tus archivos de office en un solo lugar.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            items(documents) { document ->
                Card {
                    ListItem(
                        headlineContent = { Text(document.title) },
                        supportingContent = { Text("${document.category} · ${document.modified}") },
                        leadingContent = {
                            Icon(Icons.Rounded.Description, contentDescription = null)
                        }
                    )
                }
            }
        }
        FloatingActionButton(
            onClick = { showDialog = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
        ) {
            Icon(Icons.Rounded.Add, contentDescription = "Nuevo documento")
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Nuevo documento") },
            text = {
                OutlinedTextField(
                    value = newTitle,
                    onValueChange = { newTitle = it },
                    label = { Text("Nombre") },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (newTitle.isNotBlank()) {
                            documents = documents + OfficeDocument(
                                title = newTitle.trim(),
                                category = "Documento",
                                modified = "Ahora"
                            )
                            newTitle = ""
                            showDialog = false
                        }
                    },
                    enabled = newTitle.isNotBlank()
                ) {
                    Text("Crear")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}
