package com.devsenior.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.devsenior.exceptions.PeliculaNoExiste;
import com.devsenior.exceptions.PeliculaYaCreada;
import com.devsenior.models.Pelicula;
import com.devsenior.repository.PeliculaRepository;

public class PeliculaServiceImpl implements PeliculaService{
    private static final Logger log = LogManager.getLogger(PeliculaServiceImpl.class);
    private PeliculaRepository repository;

    public PeliculaServiceImpl(){
        this.repository = new PeliculaRepository();
    }

    public Pelicula buscarByName(String nombre) throws PeliculaNoExiste{
        return repository.findByName(nombre)
            .orElseThrow(()-> new PeliculaNoExiste("la pelicula no existe"));
    }

    public Pelicula guardarPelicula(Pelicula pelicula) throws PeliculaYaCreada{
        Pelicula pelicula2 = repository.savePelicula(pelicula);
        log.info("la pelicula ya se agrego correctamente");
        return pelicula2;
    }

    public List<Pelicula> findAddPeliculas(){
        var peliculas = new ArrayList<>(repository.findAddPeliculas());
        if(peliculas.isEmpty()){
            log.info("no hay peliculas registradas");
        }
        return peliculas;
    }

    public List<Pelicula> findPeliculasTop(){
        var peliculas = repository.findPeliculasTop();
        if(peliculas.isEmpty()){
            log.info("no hay peliculas en el top");
        }
        return peliculas;
    }

    public boolean deletePeliculaByName(String nombre){
        if(repository.deletePeliculaByName(nombre)){
            log.info("la pelicula se elimino correctamente");
            return true;
        }
        throw new PeliculaNoExiste("la pelicula no existe");
    }




}
