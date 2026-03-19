package org.example.trabajoloa.models;

public class Libro {
    private String titulo;
    private int paginas;
    private double precio;

    public Libro(String titulo, int paginas, double precio) {
        this.titulo = titulo;
        this.paginas = paginas;
        this.precio = precio;
    }
    // Getters y Setters
    public String getTitulo() { return titulo; }
    public int getPaginas() { return paginas; }
    public double getPrecio() { return precio; }
}
