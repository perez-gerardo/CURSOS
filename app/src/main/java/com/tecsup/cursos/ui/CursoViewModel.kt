package com.tecsup.cursos.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.tecsup.cursos.data.local.AppDatabase
import com.tecsup.cursos.data.local.Curso
import com.tecsup.cursos.data.repository.CursoRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class CursoViewModel(private val repository: CursoRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val cursos: StateFlow<List<Curso>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isBlank()) {
                repository.getAllCursos()
            } else {
                repository.searchCursos(query)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun saveCurso(
        curso: Curso,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            if (curso.nombreCurso.isBlank()) {
                onError("El nombre del curso es obligatorio")
                return@launch
            }
            if (curso.creditos < 1) {
                onError("Créditos debe ser al menos 1")
                return@launch
            }
            if (curso.codigoCurso.length != 6) {
                onError("El código debe tener 6 caracteres")
                return@launch
            }



            val existing = repository.getCursoByCodigo(curso.codigoCurso)
            if (existing != null && existing.idCurso != curso.idCurso) {
                onError("El código del curso ya existe")
                return@launch
            }

            if (curso.idCurso == 0) {
                repository.insertCurso(curso)
            } else {
                repository.updateCurso(curso)
            }
            onSuccess()
        }
    }

    fun deleteCurso(curso: Curso) {
        viewModelScope.launch {
            repository.deleteCurso(curso)
        }
    }

    fun getCursoById(id: Int): Curso? {
        return cursos.value.find { it.idCurso == id }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val context = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as android.app.Application).applicationContext
                val database = AppDatabase.getDatabase(context)
                val repository = CursoRepository(database.cursoDao())
                CursoViewModel(repository)
            }
        }
    }
}
