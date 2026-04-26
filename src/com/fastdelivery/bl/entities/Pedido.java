package com.fastdelivery.bl.entities;

import java.util.ArrayList;
import java.util.List;

// ASOCIACIÓN Y COMPOSICIÓN
public class Pedido {
    private int id;
    private Cliente cliente; // ASOCIACIÓN: El pedido pertenece a un cliente
    private Repartidor repartidor; // ASOCIACIÓN: El pedido es gestionado por un repartidor
    private List<DetallePedido> detalles; // COMPOSICIÓN: El pedido "posee" sus detalles
    private EstadoPedido estado;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
        this.estado = EstadoPedido.PENDIENTE;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }

    public void agregarProducto(Producto producto, int cantidad) {
        DetallePedido detalle = new DetallePedido(producto, cantidad);
        this.detalles.add(detalle);
    }

    public void asignarRepartidor(Repartidor repartidor) {
        this.repartidor = repartidor;
        this.estado = EstadoPedido.EN_CAMINO;
    }

    public double calcularTotal() {
        double total = 0;
        for (DetallePedido detalle : detalles) {
            total += detalle.calcularSubtotal();
        }
        return total;
    }

    public void mostrarResumen() {
        System.out.println("----- RESUMEN DEL PEDIDO #" + id + " -----");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Dirección: " + cliente.getDireccionEnvio());
        System.out.println("Estado: " + estado);
        
        if (repartidor != null) {
            System.out.println("Repartidor asignado: " + repartidor.getNombre());
        }

        System.out.println("\nDetalles:");
        for (DetallePedido detalle : detalles) {
            System.out.println(" - " + detalle);
        }
        System.out.println("TOTAL A PAGAR: $" + calcularTotal());
        System.out.println("-----------------------------------");
    }
}
