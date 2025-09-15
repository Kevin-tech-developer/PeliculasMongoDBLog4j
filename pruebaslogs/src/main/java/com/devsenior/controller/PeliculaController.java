package com.devsenior.controller;


import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.devsenior.exceptions.PeliculaNoExiste;
import com.devsenior.exceptions.PeliculaYaCreada;
import com.devsenior.models.Pelicula;
import com.devsenior.service.PeliculaService;
import com.devsenior.service.PeliculaServiceImpl;

public class PeliculaController {
    private PeliculaService service;
    private static final Logger log = LogManager.getLogger(PeliculaController.class);

    public PeliculaController(){
        this.service = new PeliculaServiceImpl();
    }

    public void findByName(String nombre){
        try {
            Pelicula pelicula = service.buscarByName(nombre);
            log.info("la pelicula se encontro exitosamente");
            System.out.println(pelicula);
        } catch (PeliculaNoExiste e) {
            log.error("error: "+e);
        }
    }

    public void guardarPelicula(Pelicula pelicula){
        try {
            Pelicula p = service.guardarPelicula(pelicula);
            System.out.println(p);
        } catch (PeliculaYaCreada e) {
            log.error("error: "+e);
        }
    }

    public void todasPeliculas(){
        List<Pelicula> peliculas = service.findAddPeliculas();
        for(Pelicula p: peliculas){
            System.out.println("- "+p);
        }
    }

    public void peliculasTop(){
        List<Pelicula> top = service.findPeliculasTop();
        for(Pelicula p: top){
            System.out.println("- "+p);
        }
    }

    public void eliminarPelicula(String nombre){
        try {
            service.deletePeliculaByName(nombre);
        } catch (PeliculaNoExiste e) {
            log.error("error: "+e);
        }
    }
}
