package com.example.demo.application;

import java.util.ArrayList;
import java.util.List;



public class LaboratorioService {
    private final List<String> laboratorio = new ArrayList<>();
    public LaboratorioService() {
        laboratorio.add("Lab-Software");
        laboratorio.add("Lab-Estadistica");
    }

    public List<String> listarLaboratorio() {
        return laboratorio;
    }

    public void agregarLab(String nomb){
        laboratorio.add(nomb);
    }

    public void EliminarLab(String nomb){
        laboratorio.remove(nomb);
    }

}
