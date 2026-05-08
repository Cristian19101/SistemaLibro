package com.crvivas;

import java.util.ArrayList;
import java.util.List;

import com.crvivas.Exception.LibroNoDispoinbleException;

public class BibliotecaService {

    private List<Libro> libros = new ArrayList<>();
    private List<Prestamo> prestados = new ArrayList<>();

    public void agregarLibro(Libro libro) {
        libros.add(libro);

    }

    public void imprimirLibros() {
        System.out.println("");
        System.out.println("===== LIBROS EN LA BIBLIOTECA =====");
        for (Libro li : libros) {
            if (li.isDisponible() == true) {
                System.out.println("-" + li.getTitulo() + " Disponible: " + li.isDisponible());
            }
        }
    }

    public Libro buscarLibro(int id) {
        for (Libro li : libros) {
            if (li.getId() == id) {
                System.out.println(li.toString());
                return li;
            }

        }

        return null;

    }

    public boolean eliminarLibro(int id) {
        try {
            return libros.removeIf(e -> e.getId() == id);

        } catch (Exception e) {
            System.out.println("error al eliminar el libro" + e.getMessage());
        }

        return false;
    }

    public void prestarLibro(int id) throws LibroNoDispoinbleException {

        for (Libro li : libros) {

            if (li.getId() == id) {

                if (li.isDisponible()) {
                    Prestamo p1 = new Prestamo(id);

                    li.setDisponible(false);
                    prestados.add(p1);

                    System.out.println("Libro prestado correctamente");
                    return;
                } else {
                    throw new LibroNoDispoinbleException(
                            "El libro ya se encuentra prestado");
                }
            }
        }

        throw new LibroNoDispoinbleException(
                "El libro no existe");
    }

    public void devolverLibro(int id) {

        for (Libro libro : libros) {

            if (libro.getId() == id) {

                libro.setDisponible(true);

                System.out.println("Libro devuelto con exito");
                return;
            }
        }

        System.out.println("Este libro no se encuentra en la biblioteca");
    }

}
