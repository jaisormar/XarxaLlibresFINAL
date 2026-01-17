package com.example.appbooks.supabase

import android.util.Log
import com.example.appbooks.data.LibroConRelaciones
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LibrosRepository {
    private val client = SupabaseClient.client

    suspend fun getLibrosDelAlumno(idAlumno: Long): Result<List<LibroConRelaciones>> = withContext(Dispatchers.IO) {
        try {
            Log.d("LibrosRepository", "Buscando libros para alumno con id: $idAlumno")

            val result = client.from("alumnos_libros")
                .select(
                    Columns.raw("""
                        *,
                        libros!inner(
                            id_libro,
                            isbn,
                            titulo,
                            editorial,
                            anyo_publicacion,
                            cursos(nombre),
                            asignaturas(nombre)
                        )
                    """.trimIndent())
                ) {
                    filter {
                        eq("id_alumno", idAlumno)
                        eq("estado", "ASIGNADO")
                    }
                }
                .decodeList<LibroConRelaciones>()

            Log.d("LibrosRepository", "Libros encontrados: ${result.size}")

            Result.success(result)
        } catch (e: Exception) {
            Log.e("LibrosRepository", "Error al cargar libros", e)
            Result.failure(e)
        }
    }
}