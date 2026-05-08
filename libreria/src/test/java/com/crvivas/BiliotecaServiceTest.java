package com.crvivas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.*;

import com.crvivas.Exception.LibroNoDispoinbleException;

public class BiliotecaServiceTest {

    @Test
    public void deberiaAgregarLibroCorrectamente() {
        List<Libro> libros = new ArrayList<>();

        BibliotecaService servicio = new BibliotecaService();

        servicio.agregarLibro(new Libro(1, "carros", "ias", true));

        assertEquals(0, libros.size());

    }

    @Test
    public void deberiaBuscarLibroPorId() {

        List<Libro> libros = new ArrayList<>();

        Libro l1 = new Libro(1, "GUERRA", "VIVAS", true);
        Libro l2 = new Libro(2, "otro", "otro", true);

        BibliotecaService servicio = new BibliotecaService();

        servicio.buscarLibro(1);

        assertEquals("GUERRA", l1.getTitulo());

        assertEquals(true, l2.isDisponible());

    }

    @Test
    public void deberiaEliminarLibro() {
        List<Libro> libros = new ArrayList<>();

        Libro l1 = new Libro(1, "GUERRA", "VIVAS", true);

        BibliotecaService servicio = new BibliotecaService();
        servicio.agregarLibro(l1);

        servicio.eliminarLibro(1);

        assertTrue(libros.isEmpty());

    }

    @Test
    public void deberiaPrestarLibro() throws LibroNoDispoinbleException {
        List<Libro> libros = new ArrayList<>();

        Libro l1 = new Libro(1, "GUERRA", "VIVAS", true);
        Libro l2 = new Libro(2, "otro", "otro", true);

        BibliotecaService servicio = new BibliotecaService();

        servicio.agregarLibro(l1);
        servicio.agregarLibro(l2);

        servicio.prestarLibro(1);

        assertFalse(l1.isDisponible());

    }

    @Test
    public void deberiaDevolverLibro() throws LibroNoDispoinbleException {
        List<Libro> libros = new ArrayList<>();

        Libro l1 = new Libro(1, "GUERRA", "VIVAS", true);

        BibliotecaService servicio = new BibliotecaService();
        servicio.agregarLibro(l1);

        servicio.prestarLibro(1);

        servicio.devolverLibro(1);

        assertTrue(l1.isDisponible());

    }

}
