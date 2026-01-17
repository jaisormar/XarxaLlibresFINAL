package org.example.appxarxaacabada.supabase;

import org.example.appxarxaacabada.models.Asignatura;
import org.example.appxarxaacabada.models.Book;
import org.example.appxarxaacabada.models.Curso;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SupabaseClient {

    private static final String SUPABASE_URL = "https://ajsifhshxujffythzbxu.supabase.co";
    private static final String URL_LIBROS = SUPABASE_URL + "/rest/v1/libros";
    private static final String URL_CURSOS = SUPABASE_URL + "/rest/v1/cursos";
    private static final String URL_ASIGNATURAS = SUPABASE_URL + "/rest/v1/asignaturas";

    private static final String ANON_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImFqc2lmaHNoeHVqZmZ5dGh6Ynh1Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3Njc4NTQ0MTQsImV4cCI6MjA4MzQzMDQxNH0.P0iWDcU8mS6bZ-eSzdOuVwR4VzoxkQnz9d96rry9cCA";

    private final HttpClient client = HttpClient.newHttpClient();


    public boolean insertBook(Book book) {
        try {

            String tituloEscapado = book.getTitle().replace("\"", "\\\"");
            String editorialEscapada = book.getEditorial().replace("\"", "\\\"");

            String json = String.format(
                    "{\"isbn\":\"%s\",\"titulo\":\"%s\",\"id_curso\":%d,\"id_asignatura\":%d,\"editorial\":\"%s\",\"anyo_publicacion\":%s}",
                    book.getIsbn(),
                    tituloEscapado,
                    book.getIdCurso(),
                    book.getIdAsignatura(),
                    editorialEscapada,
                    book.getAnyoPublicacion() != null ? book.getAnyoPublicacion() : "null"
            );

            System.out.println("Insertando libro en: " + URL_LIBROS);
            System.out.println("JSON enviado: " + json);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_LIBROS))
                    .header("apikey", ANON_KEY)
                    .header("Authorization", "Bearer " + ANON_KEY)
                    .header("Content-Type", "application/json")
                    .header("Prefer", "return=representation")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Código HTTP: " + response.statusCode());
            System.out.println("Body: " + response.body());

            return response.statusCode() == 201;

        } catch (Exception e) {
            System.out.println("Error al insertar libro:");
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteBook(String isbn) {
        try {
            // Limpiar ISBN de espacios y saltos de línea
            String isbnLimpio = isbn.trim().replace("\n", "").replace("\r", "");

            // URL con filtro por ISBN (URL encode para caracteres especiales)
            String url = URL_LIBROS + "?isbn=eq." + java.net.URLEncoder.encode(isbnLimpio, "UTF-8");

            System.out.println("Eliminando libro: " + isbnLimpio);


            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("apikey", ANON_KEY)
                    .header("Authorization", "Bearer " + ANON_KEY)
                    .DELETE()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 204;

        } catch (Exception e) {
            System.out.println("Error al eliminar libro:");
            e.printStackTrace();
            return false;
        }
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        try {
            String url = URL_LIBROS + "?select=isbn,titulo,id_curso,id_asignatura,editorial,anyo_publicacion,cursos(nombre),asignaturas(nombre)";

            System.out.println("🔍 Obteniendo libros desde: " + url);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("apikey", ANON_KEY)
                    .header("Authorization", "Bearer " + ANON_KEY)
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                String body = response.body();
                books = parseLibros(body);
                System.out.println("Libros: " + books.size());
            } else {
                System.out.println("Error al obtener libros -> Código: " + response.statusCode());
            }
        } catch (Exception e) {
            System.out.println("Error al obtener libros:");
            e.printStackTrace();
        }
        return books;
    }

    public List<Curso> getCursos() {
        List<Curso> cursos = new ArrayList<>();
        try {
            System.out.println("Obteniendo cursos desde: " + URL_CURSOS);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_CURSOS + "?select=id_curso,nombre"))
                    .header("apikey", ANON_KEY)
                    .header("Authorization", "Bearer " + ANON_KEY)
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                String body = response.body();
                cursos = parseCursos(body);
                System.out.println("Cursos: " + cursos.size());
            } else {
                System.out.println("Error al obtener cursos -> Código: " + response.statusCode());
            }
        } catch (Exception e) {
            System.out.println("Error al obtener cursos:");
            e.printStackTrace();
        }
        return cursos;
    }

    public List<Asignatura> getAsignaturas() {
        List<Asignatura> asignaturas = new ArrayList<>();
        try {
            System.out.println("Obteniendo asignaturas desde: " + URL_ASIGNATURAS);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_ASIGNATURAS + "?select=id_asignatura,nombre"))
                    .header("apikey", ANON_KEY)
                    .header("Authorization", "Bearer " + ANON_KEY)
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                String body = response.body();
                asignaturas = parseAsignaturas(body);
                System.out.println("Asignaturas: " + asignaturas.size());
            } else {
                System.out.println("Error al obtener asignaturas -> Código: " + response.statusCode());

            }
        } catch (Exception e) {
            System.out.println("Error al obtener asignaturas:");
            e.printStackTrace();
        }
        return asignaturas;
    }

    private List<Book> parseLibros(String json) {
        List<Book> books = new ArrayList<>();

        // Patrón más flexible que incluye editorial y año
        Pattern pattern = Pattern.compile(
                "\"isbn\"\\s*:\\s*\"([^\"]+)\".*?" +
                        "\"titulo\"\\s*:\\s*\"([^\"]+)\".*?" +
                        "\"id_curso\"\\s*:\\s*(\\d+).*?" +
                        "\"id_asignatura\"\\s*:\\s*(\\d+).*?" +
                        "\"editorial\"\\s*:\\s*(?:\"([^\"]*)\"|null).*?" +
                        "\"anyo_publicacion\"\\s*:\\s*(\\d+|null).*?" +
                        "\"cursos\"\\s*:\\s*\\{\\s*\"nombre\"\\s*:\\s*\"([^\"]+)\"\\s*\\}.*?" +
                        "\"asignaturas\"\\s*:\\s*\\{\\s*\"nombre\"\\s*:\\s*\"([^\"]+)\"\\s*\\}",
                Pattern.DOTALL
        );

        Matcher matcher = pattern.matcher(json);

        while (matcher.find()) {
            String isbn = matcher.group(1).trim().replace("\n", "").replace("\r", "");
            String titulo = matcher.group(2).trim();
            int idCurso = Integer.parseInt(matcher.group(3));
            int idAsignatura = Integer.parseInt(matcher.group(4));
            String editorial = matcher.group(5) != null ? matcher.group(5).trim() : "";
            String anyoStr = matcher.group(6);
            Integer anyo = (anyoStr != null && !anyoStr.equals("null")) ? Integer.parseInt(anyoStr) : null;
            String cursoNombre = matcher.group(7).trim();
            String asignaturaNombre = matcher.group(8).trim();

            books.add(new Book(isbn, titulo, idAsignatura, asignaturaNombre, idCurso, cursoNombre, editorial, anyo));
        }

        return books;
    }

    private List<Curso> parseCursos(String json) {
        List<Curso> cursos = new ArrayList<>();

        // Patrón: "id_curso":1,"nombre":"1º DAM"
        Pattern pattern = Pattern.compile("\"id_curso\":(\\d+),\"nombre\":\"([^\"]+)\"");
        Matcher matcher = pattern.matcher(json);

        while (matcher.find()) {
            int id = Integer.parseInt(matcher.group(1));
            String nombre = matcher.group(2);
            cursos.add(new Curso(id, nombre));
        }

        return cursos;
    }

    private List<Asignatura> parseAsignaturas(String json) {
        List<Asignatura> asignaturas = new ArrayList<>();

        Pattern pattern = Pattern.compile("\"id_asignatura\":(\\d+),\"nombre\":\"([^\"]+)\"");
        Matcher matcher = pattern.matcher(json);

        while (matcher.find()) {
            int id = Integer.parseInt(matcher.group(1));
            String nombre = matcher.group(2);
            asignaturas.add(new Asignatura(id, nombre));
        }

        return asignaturas;
    }
}