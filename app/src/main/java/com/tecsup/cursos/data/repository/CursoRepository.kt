package com.tecsup.cursos.data.repository

import com.tecsup.cursos.data.local.Curso
import com.tecsup.cursos.data.local.CursoDao
import kotlinx.coroutines.flow.Flow

class CursoRepository(private val cursoDao: CursoDao) {

    fun getAllCursos(): Flow<List<Curso>> = cursoDao.getAllCursos()

    fun searchCursos(query: String): Flow<List<Curso>> = cursoDao.searchCursos(query)

    suspend fun getCursoByCodigo(codigo: String): Curso? = cursoDao.getCursoByCodigo(codigo)

    suspend fun insertCurso(curso: Curso) = cursoDao.insertCurso(curso)

    suspend fun updateCurso(curso: Curso) = cursoDao.updateCurso(curso)

    suspend fun deleteCurso(curso: Curso) = cursoDao.deleteCurso(curso)
}
