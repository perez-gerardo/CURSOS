package com.tecsup.cursos.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tecsup.cursos.data.local.Curso
import com.tecsup.cursos.ui.CursoViewModel
import com.tecsup.cursos.ui.components.DropdownField
import com.tecsup.cursos.ui.components.SimpleOutlinedTextField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(
    viewModel: CursoViewModel,
    navController: NavController,
    cursoId: Int
) {
    val context = LocalContext.current
    var nombre by remember { mutableStateOf("") }
    var creditos by remember { mutableStateOf("") }
    var docente by remember { mutableStateOf("") }
    var horas by remember { mutableStateOf("") }
    var ciclo by remember { mutableStateOf("") }
    var codigo by remember { mutableStateOf("") }

    val ciclos = listOf("I", "II", "III", "IV", "V", "VI")

    LaunchedEffect(cursoId) {
        if (cursoId != 0) {
            val curso = viewModel.getCursoById(cursoId)
            if (curso != null) {
                nombre = curso.nombreCurso
                creditos = curso.creditos.toString()
                docente = curso.docente ?: ""
                horas = curso.horasSemanales?.toString() ?: ""
                ciclo = curso.ciclo ?: ""
                codigo = curso.codigoCurso
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (cursoId == 0) "Nuevo Curso" else "Editar Curso") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            SimpleOutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = "Nombre del Curso"
            )
            SimpleOutlinedTextField(
                value = codigo,
                onValueChange = { if (it.length <= 6) codigo = it },
                label = "Código (6 caracteres)",
                isError = codigo.length != 6 && codigo.isNotEmpty(),
                errorMessage = "Debe tener 6 caracteres"
            )
            SimpleOutlinedTextField(
                value = creditos,
                onValueChange = { if (it.all { char -> char.isDigit() }) creditos = it },
                label = "Créditos",
                keyboardType = KeyboardType.Number
            )
            SimpleOutlinedTextField(
                value = docente,
                onValueChange = { docente = it },
                label = "Docente"
            )
            SimpleOutlinedTextField(
                value = horas,
                onValueChange = { if (it.all { char -> char.isDigit() }) horas = it },
                label = "Horas Semanales",
                keyboardType = KeyboardType.Number
            )
            DropdownField(
                value = ciclo,
                onValueChange = { ciclo = it },
                label = "Ciclo",
                options = ciclos
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val curso = Curso(
                        idCurso = cursoId,
                        nombreCurso = nombre,
                        creditos = creditos.toIntOrNull() ?: 0,
                        docente = docente,
                        horasSemanales = horas.toIntOrNull(),
                        ciclo = ciclo,
                        codigoCurso = codigo
                    )
                    viewModel.saveCurso(
                        curso = curso,
                        onSuccess = {
                            Toast.makeText(context, "Curso guardado correctamente", Toast.LENGTH_SHORT).show()
                            navController.popBackStack()
                        },
                        onError = { error ->
                            Toast.makeText(context, error, Toast.LENGTH_LONG).show()
                        }
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
        }
    }
}
