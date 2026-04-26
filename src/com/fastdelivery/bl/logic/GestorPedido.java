package com.fastdelivery.bl.logic;

import com.fastdelivery.bl.dao.DAOPedido;
import com.fastdelivery.bl.entities.Cliente;
import com.fastdelivery.bl.entities.Pedido;
import com.fastdelivery.bl.entities.Producto;

import java.util.List;
import com.fastdelivery.bl.entities.EstadoPedido;
import com.fastdelivery.bl.entities.Repartidor;

public class GestorPedido {
    private DAOPedido daoPedido;

    public GestorPedido() {
        daoPedido = new DAOPedido();
    }

    public String crearPedido(Cliente cliente, Repartidor repartidor, Producto[] productos, int[] cantidades) {
        try {
            Pedido pedido = new Pedido(cliente);
            if (repartidor != null) {
                pedido.asignarRepartidor(repartidor);
            }
            for (int i = 0; i < productos.length; i++) {
                pedido.agregarProducto(productos[i], cantidades[i]);
            }
            daoPedido.registrar(pedido);
            return "Pedido registrado exitosamente con ID: " + pedido.getId();
        } catch (Exception e) {
            return "Error al registrar pedido: " + e.getMessage();
        }
    }

    public List<Pedido> listarPedidos() {
        try {
            return daoPedido.listar();
        } catch (Exception e) {
            System.out.println("Error al listar pedidos: " + e.getMessage());
            return null;
        }
    }

    public String actualizarEstadoPedido(int idPedido, EstadoPedido estado) {
        try {
            daoPedido.actualizarEstado(idPedido, estado);
            return "Estado del pedido #" + idPedido + " actualizado a " + estado.name();
        } catch (Exception e) {
            return "Error al actualizar estado del pedido: " + e.getMessage();
        }
    }
}
