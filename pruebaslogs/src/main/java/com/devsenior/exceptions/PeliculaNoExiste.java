package com.devsenior.exceptions;

public class PeliculaNoExiste extends RuntimeException{
    public PeliculaNoExiste(String mensaje){
        super(mensaje);
    }
}
