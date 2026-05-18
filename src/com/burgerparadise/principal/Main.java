package com.burgerparadise.principal;

import com.burgerparadise.dao.ProductoDAO;
import com.burgerparadise.modelo.Producto;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        System.out.println("--- 1. PROBANDO INSERCIÓN (C) ---");
        Producto nuevaHamburguesa = new Producto(0, "Hamburguesa Doble Carne", 24000.0, 25);
        if (dao.insertar(nuevaHamburguesa)) {
            System.out.println("¡Producto insertado con éxito en MySQL!");
        }

        System.out.println("\n--- 2. PROBANDO CONSULTA (R) ---");
        List<Producto> productos = dao.listar();
        for (Producto p : productos) {
            System.out.println("ID: " + p.getIdProducto() + " | " + p.getNombre() + " | Precio: $" + p.getPrecio() + " | Stock: " + p.getStock());
        }
    }
}