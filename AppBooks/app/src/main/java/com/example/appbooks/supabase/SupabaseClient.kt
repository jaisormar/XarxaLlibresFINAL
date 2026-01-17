package com.example.appbooks.supabase

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient {
    private const val SUPABASE_URL = "https://ajsifhshxujffythzbxu.supabase.co"
    private const val SUPABASE_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImFqc2lmaHNoeHVqZmZ5dGh6Ynh1Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3Njc4NTQ0MTQsImV4cCI6MjA4MzQzMDQxNH0.P0iWDcU8mS6bZ-eSzdOuVwR4VzoxkQnz9d96rry9cCA"

    val client = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_KEY
    ) {
        install(Postgrest)
    }
}