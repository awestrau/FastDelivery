package com.fastdelivery;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA FAST DELIVERY: DEMOSTRACIÓN POO ===\n");

        // 1. Crear ACTORES (Cliente y Repartidor)
        Cliente cliente1 = new Cliente("Ana García", "ana@mail.com", "pass123", "Av. Reforma 123");
        Repartidor repartidor1 = new Repartidor("Carlos Pérez", "carlos@mail.com", "motorider", "LIC-98765");

        // 2. Crear y asignar VEHÍCULO (Agregación)
        Vehiculo moto = new Vehiculo("MOTO-2024", "Yamaha 150cc");
        repartidor1.asignarVehiculo(moto);

        System.out.println("-> Actores creados:");
        System.out.println(cliente1);
        System.out.println(repartidor1.getInfoRepartidor());
        System.out.println();

        // 3. Crear PRODUCTOS (Catálogo)
        Producto p1 = new Producto("Pizza Pepperoni", 12.50);
        Producto p2 = new Producto("Refresco Cola", 2.00);
        Producto p3 = new Producto("Helado Vainilla", 4.50);

        // 4. Crear PEDIDO (El cliente inicia una orden)
        Pedido orden1 = new Pedido(cliente1);
        
        // 5. Agregar detalles (Composición)
        orden1.agregarProducto(p1, 2); // 2 Pizzas
        orden1.agregarProducto(p2, 3); // 3 Refrescos
        
        System.out.println("-> Pedido creado (Estado Inicial):");
        orden1.mostrarResumen();
        System.out.println();

        // 6. Asignar Repartidor (Asociación) y cambiar estado
        System.out.println("-> Asignando repartidor...");
        orden1.asignarRepartidor(repartidor1);
        
        System.out.println("-> Pedido Actualizado:");
        orden1.mostrarResumen();

        // 7. Demostración de ENCAPSULAMIENTO
        System.out.println("\n-> Prueba de Seguridad (Encapsulamiento):");
        System.out.println("Intento de login con 'wrongpass': " + cliente1.validarPassword("wrongpass"));
        System.out.println("Intento de login con 'pass123': " + cliente1.validarPassword("pass123"));
    }
}
