package org.example.trabajoloa.models;

import java.util.List;

public class Autor {
    private String nombreCompleto;
    private int edad;
    private String nacionalidad;
    private List<Libro> libros;

    public Autor(String nombreCompleto, int edad, String nacionalidad, List<Libro> libros) {
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
        this.libros = libros;
    }
    // Getters y Setters
    public String getNombreCompleto() { return nombreCompleto; }
    public List<Libro> getLibros() { return libros; }
}
