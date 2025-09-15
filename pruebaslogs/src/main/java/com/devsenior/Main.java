package com.devsenior;

import java.util.Scanner;

import com.devsenior.controller.PeliculaController;
import com.devsenior.models.Pelicula;

public class Main {
    public static void main(String[] args) {
        PeliculaController controller = new PeliculaController();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        do {
            System.out.println("menu de peliculas");
            System.out.println("1. agregar pelicula");
            System.out.println("2. ver todas las peliculas");
            System.out.println("3. ver las peliculas top");
            System.out.println("4. eliminar pelicula");
            System.out.println("5. buscar pelicula");
            System.out.println("0. salir");
            System.out.println("================================0");
            System.out.println("digite la opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.println("===============================");
                    System.out.println("agregar pelicula");
                    System.out.println("===============================");
                    System.out.println("nombre pelicula: ");
                    String nombre = sc.nextLine().trim();
                    System.out.println("genero pelicula: ");
                    String genero = sc.nextLine().trim();
                    System.out.println("autor pelicula: ");
                    String autor = sc.nextLine().trim();
                    System.out.println("puntuacion pelicula: ");
                    int puntos = sc.nextInt();
                    if(nombre == null || genero == null || autor == null || puntos <0){
                        System.out.println("datos invalidos");
                        return;
                    }
                    Pelicula pelicula = new Pelicula(nombre, genero, autor, puntos);
                    controller.guardarPelicula(pelicula);
                    break;
                case 2:
                    System.out.println("==================================");
                    System.out.println("peliculas registradas");
                    controller.todasPeliculas();
                    break;
                case 3:
                    System.out.println("==================================");
                    System.out.println("peliculas top");
                    controller.peliculasTop();
                    break;
                case 4:
                    System.out.println("=====================================");
                    System.out.println("eliminar pelicula");
                    System.out.println("nombre pelicula a eliminar: ");
                    String nombreEliminar = sc.nextLine().trim();
                    if(nombreEliminar == null){
                        System.out.println("dato invalido");
                        return;
                    }
                    controller.eliminarPelicula(nombreEliminar);
                    break;
                case 5: 
                    System.out.println("=====================================");
                    System.out.println("buscar pelicula");
                    System.out.println("nombre pelicula a buscar: ");
                    String nameBuscar = sc.nextLine().trim();
                    if(nameBuscar == null){
                        System.out.println("dato invalido");
                        return;
                    }
                    controller.findByName(nameBuscar);
                    break;
                case 0:
                    System.out.println("=====================================");
                    System.out.println("gracias por usar el sistema de peliculas");
                    sc.close();
                    break;
                default:
                    System.out.println("============================================");
                    System.out.println("opcion invalidad");
                    break;
            }
        } while (opcion !=0);
    }
}