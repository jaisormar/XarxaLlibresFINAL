package org.example.appxarxaacabada.models;

public class Curso {
    private final int id;
    private final String nombre;

    public Curso(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() { return nombre; } // Para ComboBox
}
