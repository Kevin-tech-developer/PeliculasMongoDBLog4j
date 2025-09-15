package com.devsenior.models;

public class Pelicula {
    private String nombre;
    private String genero;
    private String autor;
    private int puntuacion;

    public Pelicula(String nombre, String genero, String autor, int puntuacion) {
        this.nombre = nombre;
        this.genero = genero;
        this.autor = autor;
        this.puntuacion = puntuacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    @Override
    public String toString() {
        return "Pelicula [nombre=" + nombre + ", genero=" + genero + ", autor=" + autor + ", puntuacion=" + puntuacion
                + "]";
    }

    

    
}
