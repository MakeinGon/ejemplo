package com.example.demo.presentation;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.application.AlumnoService;
import com.example.demo.domain.Alumno;

@RestController
@RequestMapping("/alumno")
public class AlumnoController {

    private final AlumnoService service;

    public AlumnoController(AlumnoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Alumno> listar() {
        return service.listarAlumnos();
    }

    @PostMapping
    public String agregar(@RequestParam String nombre, @RequestParam double nota) {
        service.agregarAlumno(nombre, nota);
        return "Alumno agregado";
    }

    public String eliminar(@RequestParam String nombre) {
        service.eliminarAlumno(nombre);
        return "Alumno Eliminado";
    }

    @GetMapping("/promedio")
    public double promedio(){
        return service.promedioNotas();
    }

}
