package com.tecsup.cursos.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(tableName = "curso")
data class Curso(
    @PrimaryKey(autoGenerate = true)
    val idCurso: Int = 0,

    @ColumnInfo(name = "nombre_curso")
    val nombreCurso: String,

    val creditos: Int,
    val docente: String?,

    @ColumnInfo(name = "horas_semanales")
    val horasSemanales: Int?,
    
    val ciclo: String?,
    
    @ColumnInfo(name = "codigo_curso")
    val codigoCurso: String
)
