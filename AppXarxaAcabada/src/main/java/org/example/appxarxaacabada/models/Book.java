package org.example.appxarxaacabada.models;

public class Book {

    private final String isbn;
    private final String title;
    private final int idAsignatura;
    private final String asignaturaNombre;
    private final int idCurso;
    private final String cursoNombre;
    private final String editorial;
    private final Integer anyoPublicacion;

    public Book(String isbn, String title, int idAsignatura, String asignaturaNombre,
                int idCurso, String cursoNombre, String editorial, Integer anyoPublicacion) {
        this.isbn = isbn;
        this.title = title;
        this.idAsignatura = idAsignatura;
        this.asignaturaNombre = asignaturaNombre;
        this.idCurso = idCurso;
        this.cursoNombre = cursoNombre;
        this.editorial = editorial != null ? editorial : "";
        this.anyoPublicacion = anyoPublicacion;
    }

    // Getters
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public int getIdAsignatura() { return idAsignatura; }
    public String getAsignaturaNombre() { return asignaturaNombre; }
    public int getIdCurso() { return idCurso; }
    public String getCursoNombre() { return cursoNombre; }
    public String getEditorial() { return editorial; }
    public Integer getAnyoPublicacion() { return anyoPublicacion; }

    @Override
    public String toString() {
        return title + " (" + asignaturaNombre + " - " + cursoNombre + ")";
    }
}