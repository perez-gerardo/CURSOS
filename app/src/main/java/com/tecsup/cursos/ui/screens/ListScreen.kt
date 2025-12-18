package com.tecsup.cursos.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tecsup.cursos.data.local.Curso
import com.tecsup.cursos.ui.CursoViewModel

@Composable
fun ListScreen(
    viewModel: CursoViewModel,
    navController: NavController
) {
    val cursos by viewModel.cursos.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    var cursoToDelete by remember { mutableStateOf<Curso?>(null) }

    if (cursoToDelete != null) {
        AlertDialog(
            onDismissRequest = { cursoToDelete = null },
            title = { Text("Eliminar Curso") },
            text = { Text("¿Estás seguro que deseas eliminar el curso ${cursoToDelete?.nombreCurso}?") },
            confirmButton = {
                TextButton(onClick = {
                    cursoToDelete?.let { viewModel.deleteCurso(it) }
                    cursoToDelete = null
                }) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(onClick = { cursoToDelete = null }) {
                    Text("Cancelar")
                }
            }
        )
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("form/0") }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Curso")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChanged(it) },
                label = { Text("Buscar por nombre o docente") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(cursos) { curso ->
                    CursoItem(
                        curso = curso,
                        onEdit = { navController.navigate("form/${curso.idCurso}") },
                        onDelete = { cursoToDelete = curso }
                    )
                }
            }
        }
    }
}

@Composable
fun CursoItem(
    curso: Curso,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = curso.nombreCurso, style = MaterialTheme.typography.titleMedium)
                Text(text = "Docente: ${curso.docente?: "N/A"}", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Ciclo: ${curso.ciclo ?: "N/A"} - Créditos: ${curso.creditos}", style = MaterialTheme.typography.bodySmall)
                Text(text = "Código: ${curso.codigoCurso}", style = MaterialTheme.typography.labelSmall)
            }
            IconButton(onClick = onEdit) {
                Icon(Icons.Default.Edit, contentDescription = "Editar")
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}
