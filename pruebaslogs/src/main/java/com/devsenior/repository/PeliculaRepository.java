package com.devsenior.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.bson.Document;

import com.devsenior.exceptions.PeliculaYaCreada;
import com.devsenior.models.Pelicula;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

public class PeliculaRepository {
    private static final Logger log = LogManager .getLogger(PeliculaRepository.class);
    private final MongoClient mongoClient;
    private final MongoCollection<Document> coleccion; //variable que almacena la referencia a la base de datos
    public PeliculaRepository(){
        // Crear la conexión al servidor de MongoDB usando el esquema correcto "mongodb://"
        mongoClient = MongoClients.create("mongodb://localhost:27017");
        MongoDatabase db = mongoClient.getDatabase("peliculas");//se obtiene la base de datos
        coleccion = db.getCollection("peliculasTop");// se obtiene el archivo a almacenar los documentos JSON
        log.info("base de mondo db peliculas conectada");
    }

    public Optional<Pelicula> findByName(String nombre){
        Document doc = coleccion.find(new Document("nombre",nombre.toUpperCase())).first();
        if (doc == null) {
            return Optional.empty();
        }
        Pelicula p = new Pelicula(
            doc.getString("nombre"), 
            doc.getString("genero"), 
            doc.getString("autor"), 
            doc.getInteger("puntuacion", 0));
        return Optional.of(p);
    }

    public Pelicula savePelicula(Pelicula pelicula)throws PeliculaYaCreada{
        Optional<Pelicula> existente = findByName(pelicula.getNombre());
        if(existente.isPresent()){
            throw new PeliculaYaCreada("la pelicula "+pelicula.getNombre()+" ya estacreada");
        }
        Document doc = new Document("nombre", pelicula.getNombre().toUpperCase())
            .append("genero", pelicula.getGenero())
            .append("autor", pelicula.getAutor())
            .append("puntuacion", pelicula.getPuntuacion());
        coleccion.insertOne(doc);
        return pelicula;
    }

    public List<Pelicula> findAddPeliculas(){
        List<Pelicula> peliculas = new ArrayList<>();
        coleccion.find().forEach(doc ->{
            Pelicula p = new Pelicula(doc.getString("nombre"),
             doc.getString("genero"),
             doc.getString("autor"),
             doc.getInteger("puntuacion", 0)
            );
            peliculas.add(p);
        });
        return peliculas;
    }

    public List<Pelicula> findPeliculasTop(){
        List<Pelicula> peliculas = new ArrayList<>();
        coleccion.find().forEach(doc ->{
            Pelicula p = new Pelicula(doc.getString("nombre"),
             doc.getString("genero"),
             doc.getString("autor"),
             doc.getInteger("puntuacion", 0)
            );
            peliculas.add(p);
        });
        List<Pelicula> peliculastop = peliculas.stream()
            .filter(p -> p.getPuntuacion() >=4)
            .limit(5)
            .toList();

        return peliculastop;
    }

    public boolean deletePeliculaByName(String nombre){
        Optional<Pelicula> existente = findByName(nombre);
        if(existente.isPresent()){
            coleccion.deleteOne(new Document("nombre", nombre.toUpperCase()));
            return true;
        }
        return false;
    }
}
