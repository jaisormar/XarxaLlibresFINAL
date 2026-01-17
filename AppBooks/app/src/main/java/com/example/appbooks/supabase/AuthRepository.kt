package com.example.appbooks.supabase

import com.example.appbooks.data.Alumno
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AuthRepository {
    private val client = SupabaseClient.client

    suspend fun login(email: String, password: String): Result<Alumno> = withContext(Dispatchers.IO) {
        try {
            // Buscar alumno por email
            val alumnos = client.from("alumnos")
                .select(Columns.list("id_alumno", "nombre", "apellidos", "email", "password", "id_curso")) {
                    filter {
                        eq("email", email)
                    }
                }
                .decodeList<Alumno>()

            if (alumnos.isEmpty()) {
                return@withContext Result.failure(Exception("Usuario no encontrado"))
            }

            val alumno = alumnos.first()

            // Verificar contraseña (EN PRODUCCIÓN DEBERÍAS USAR HASH)
            if (alumno.password != password) {
                return@withContext Result.failure(Exception("Contraseña incorrecta"))
            }

            Result.success(alumno)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}