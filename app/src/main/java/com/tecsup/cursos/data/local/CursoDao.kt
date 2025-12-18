package com.tecsup.cursos.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CursoDao {
    @Query("SELECT * FROM curso ORDER BY nombre_curso ASC")
    fun getAllCursos(): Flow<List<Curso>>

    @Query("SELECT * FROM curso WHERE nombre_curso LIKE '%' || :query || '%' OR docente LIKE '%' || :query || '%'")
    fun searchCursos(query: String): Flow<List<Curso>>

    @Query("SELECT * FROM curso WHERE codigo_curso = :codigo LIMIT 1")
    suspend fun getCursoByCodigo(codigo: String): Curso?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCurso(curso: Curso)

    @Update
    suspend fun updateCurso(curso: Curso)

    @Delete
    suspend fun deleteCurso(curso: Curso)
}
