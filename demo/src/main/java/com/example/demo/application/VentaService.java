package com.example.demo.application;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.domain.Venta;

@Service
public class VentaService {

    private final List<Venta> ventas = new ArrayList<>();

    public VentaService() {
        ventas.add(new Venta("Jabon", 10.0));
        ventas.add(new Venta("Shampoo", 20.0));
    }

    public List<Venta> listarVentas() {
        return ventas;
    }

    public void agregarVenta(String nombre, double precio) {
        ventas.add(new Venta(nombre, precio));
    }

    public void eliminarVenta(String nombre) {
        for (int i = 0; i < ventas.size(); i++) {
            if (ventas.get(i).getProducto().equals(nombre)) {
                ventas.remove(i);
                break;
            }
        }
    }

    public double total() {
        return ventas.size();
    }

}
