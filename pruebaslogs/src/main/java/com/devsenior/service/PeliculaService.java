package com.devsenior.service;

import java.util.List;

import com.devsenior.exceptions.PeliculaYaCreada;
import com.devsenior.models.Pelicula;

public interface PeliculaService {
    Pelicula buscarByName(String nombre);
    Pelicula guardarPelicula(Pelicula pelicula) throws PeliculaYaCreada;
    List<Pelicula> findAddPeliculas();
    List<Pelicula> findPeliculasTop();
    boolean deletePeliculaByName(String name);

}
