package com.santi.LiteAlura.main;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {


        byte choice = -1;
        while (choice != 0) {
            System.out.println("""
                    ---------------
                    Selecciona la accion que deseas ejecutar de acuerdo a su numero:
                    1- buscar libro por titulo
                    2- listar libros registrados
                    3- listar autores registrados
                    4- listar autores vivos en un determinado año
                    5- listar libros por idioma
                    0- salir
                    """);

            try{
                choice = scanner.nextByte();
                switch (choice) {
                    case (1):
                        //buscarLibroPorTitulo()
                        break;
                    case (2):
                        //librosRegistrados()
                        break;
                    case (3):
                        //autoresRegistrados()
                        break;
                    case (4):
                        //autoresVivosEnDeterminadoTiempo
                        break;
                    case (5):
                        //librosPorIdioma()
                        break;
                    case (0):
                        System.out.println("Gracias por utilizar nuestros servicios!!");
                        break;
                    default:
                        System.out.println("Opcion no disponible");
                        break;
                }
            }catch(InputMismatchException e){
                    System.out.println("Entrada inválida, por favor ingresa un número.");
                    scanner.nextLine();
                }

            }
        }
    }
