package com.example.appbooks.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Modelo básico de Alumno
@Serializable
data class Alumno(
    @SerialName("id_alumno")
    val idAlumno: Long,
    val nombre: String,
    val apellidos: String,
    val email: String,
    val password: String,
    @SerialName("id_curso")
    val idCurso: Long? = null
)

// Modelo básico de Libro
@Serializable
data class Libro(
    @SerialName("id_libro")
    val idLibro: Long,
    val isbn: String,
    val titulo: String,
    val editorial: String? = null,
    @SerialName("anyo_publicacion")
    val anyoPublicacion: Int? = null,
    @SerialName("id_curso")
    val idCurso: Long? = null,
    @SerialName("id_asignatura")
    val idAsignatura: Long? = null
)

// Modelo de Curso
@Serializable
data class Curso(
    @SerialName("id_curso")
    val idCurso: Long? = null,
    val nombre: String
)

// Modelo de Asignatura
@Serializable
data class Asignatura(
    @SerialName("id_asignatura")
    val idAsignatura: Long? = null,
    val nombre: String
)

// Modelo de relación alumnos_libros con libro anidado
@Serializable
data class LibroConRelaciones(
    @SerialName("id_alumno")
    val idAlumno: Long,
    @SerialName("id_libro")
    val idLibro: Long,
    val estado: String,
    @SerialName("fecha_asignacion")
    val fechaAsignacion: String? = null,
    @SerialName("fecha_devolucion")
    val fechaDevolucion: String? = null,
    val libros: LibroDetalle
)

@Serializable
data class LibroDetalle(
    @SerialName("id_libro")
    val idLibro: Long,
    val isbn: String,
    val titulo: String,
    val editorial: String? = null,
    @SerialName("anyo_publicacion")
    val anyoPublicacion: Int? = null,
    val cursos: Curso? = null,
    val asignaturas: Asignatura? = null
)

// Datos mock para testing (opcional)
val listaMockLibros = listOf(
    LibroConRelaciones(
        idAlumno = 1,
        idLibro = 1,
        estado = "ASIGNADO",
        fechaAsignacion = "2024-09-01",
        fechaDevolucion = null,
        libros = LibroDetalle(
            idLibro = 1,
            isbn = "978-84-001",
            titulo = "Acceso a Datos",
            editorial = "Anaya",
            anyoPublicacion = 2023,
            cursos = Curso(1, "2º DAM"),
            asignaturas = Asignatura(1, "Informática")
        )
    ),
    LibroConRelaciones(
        idAlumno = 1,
        idLibro = 2,
        estado = "ASIGNADO",
        fechaAsignacion = "2024-09-01",
        fechaDevolucion = null,
        libros = LibroDetalle(
            idLibro = 2,
            isbn = "978-84-002",
            titulo = "Desarrollo de Interfaces",
            editorial = "McGraw Hill",
            anyoPublicacion = 2023,
            cursos = Curso(1, "2º DAM"),
            asignaturas = Asignatura(2, "Diseño")
        )
    )
)