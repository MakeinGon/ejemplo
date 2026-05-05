package com.example.demo.application;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class LibroService {

    private final List<String> libros = new ArrayList<>();

    public LibroService() {
        libros.add("Alicia en el pais de las maravillas");
        libros.add("Los Perros");
    }

    public List<String> listarLibros() {
        return libros;
    }

    public void agregarLibros(String name) {
        libros.add(name);

    }

    public void eliminarLibro(String name) {
        libros.remove(name);
    }

    public int totalLibros() {
        return libros.size();
    }

}
