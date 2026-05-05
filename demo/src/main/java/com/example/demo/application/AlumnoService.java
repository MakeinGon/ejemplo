package com.example.demo.application;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.domain.Alumno;

@Service
public class AlumnoService {

    private final List<Alumno> alumnos = new ArrayList<>();

    public AlumnoService() {
        alumnos.add(new Alumno("Makein", 14.0));
        alumnos.add(new Alumno("Felipe", 10.0));
    }

    public List<Alumno> listarAlumnos() {
        return alumnos;
    }

    public void agregarAlumno(String nombre, double nota) {
        alumnos.add(new Alumno(nombre, nota));
    }

    public void eliminarAlumno(String nombre) {
        for (int i = 0; i < alumnos.size(); i++) {
            if (alumnos.get(i).getNombre().equals(nombre)) {
                alumnos.remove(i);
                break;
            }
        }
    }

    public double promedioNotas() {
        double suma = 0;

        for (int i = 0; i < alumnos.size(); i++) {
            suma = suma + alumnos.get(i).getNota();
        }

        return suma / alumnos.size();
    }

}
