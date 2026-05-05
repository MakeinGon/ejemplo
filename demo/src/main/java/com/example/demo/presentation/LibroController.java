package com.example.demo.presentation;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.application.LibroService;

@RestController
@RequestMapping("/libro")
public class LibroController {

    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    @GetMapping
    public List<String> listar() {
        return service.listarLibros();
    }

    @PostMapping
    public String agregar(@RequestParam String name) {
        service.agregarLibros(name);
        return "Libro agregado";
    }

    @DeleteMapping
    public String eliminar(@RequestParam String name) {
        service.eliminarLibro(name);
        return "Libro eliminado";
    }

    @GetMapping("/total")
    public int total() {
        return service.totalLibros();
    }

}
