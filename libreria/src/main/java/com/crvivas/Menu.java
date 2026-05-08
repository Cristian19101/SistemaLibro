package com.crvivas;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

import com.crvivas.Exception.LibroNoDispoinbleException;

public class Menu {

    BibliotecaService servicio = new BibliotecaService();
    Scanner sc = new Scanner(System.in);

    public void menu() {
        int opcion = 0;

        do {

            try {

                System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
                System.out.println("1. Agregar libro");
                System.out.println("2. Listar libros");
                System.out.println("3. Buscar libro");
                System.out.println("4. Eliminar libro");
                System.out.println("5. Prestar libro");
                System.out.println("6. Devolver libro");
                System.out.println("7. Salir");

                System.out.print("Seleccione una opcion: ");
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {

                    case 1:
                        agregarLibro();
                        break;

                    case 2:
                        listarLibros();
                        break;

                    case 3:
                        buscarLibro();
                        break;

                    case 4:
                        eliminarLibro();
                        break;

                    case 5:
                        prestarLibro();
                        break;

                    case 6:
                        devolverLibro();
                        break;

                    case 7:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opcion invalida");

                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());

            }

        } while (opcion != 7);
    }

    public void agregarLibro() {

        try {
            System.out.println("======Crear Libro========");
            System.out.print("ingrese el id del libro:");
            if (!sc.hasNextInt()) {
                throw new InputMismatchException("Error al crear el libro");
            }
            int idLibro = sc.nextInt();
            sc.nextLine();

            System.out.print("ingrese el titulo del libro: ");
            String tiuloLibro = sc.nextLine();
            if (tiuloLibro.matches(".*\\d.*")) {
                System.out.println("no se pueden ingresar numeros");
            }
            System.out.println("Ingrese el autor del Libro");
            String autroLibro = sc.nextLine();

            servicio.agregarLibro(new Libro(idLibro, tiuloLibro, autroLibro, true));

            System.out.println("LIBRO AGREGADO CORRECTAMENTE");

        } catch (InputMismatchException e) {
            System.out.println("ERROR AL CREAR EL LIBRO");
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Error al agregar el libro" + e.getMessage());
        }

    }

    public void listarLibros() {
        servicio.imprimirLibros();
    }

    public void buscarLibro() {

        System.out.print("INGRESE EL ID DEL LIBRO QUE DESEA BUSCAR: ");
        int buscaridLibro = sc.nextInt();
        servicio.buscarLibro(buscaridLibro);
        sc.nextLine();

    }

    public void eliminarLibro() {
        System.out.print("Ingrese el id del libro que desea eliminar: ");
        int idEliminar = sc.nextInt();
        servicio.eliminarLibro(idEliminar);

        sc.nextLine();

    }

    public void prestarLibro() throws LibroNoDispoinbleException {
        System.out.print("INGRESE EL ID DEL LIBRO QUE SE QUIERE LLEVAR: ");
        int idLibroPrestar = sc.nextInt();
        sc.nextLine();

        try {
            servicio.prestarLibro(idLibroPrestar);
        } catch (LibroNoDispoinbleException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    public void devolverLibro() {
        System.out.print("ingrese el id del libro que a a devolver: ");
        int devolverLibro = sc.nextInt();

        servicio.devolverLibro(devolverLibro);
    }

}
