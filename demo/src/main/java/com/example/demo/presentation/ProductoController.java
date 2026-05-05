package com.example.demo.presentation;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.application.ProductoService;

@RestController
@RequestMapping("/productos")

public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public List<String> listar() {
        return service.listar();
    }

    @PostMapping
    public String agregar(@RequestParam String nombre) {
        service.agregar(nombre);
        return "Produco agregado";
    }

    @DeleteMapping
    public String eliminar(String nombre) {
        service.eliminar(nombre);
        return "producto eliminado";
    }

    @GetMapping("/total")
    public int total() {
        return service.total();
    }

    @GetMapping("/nnnnn")
    public String hola() {
        return "index";
    }

}
