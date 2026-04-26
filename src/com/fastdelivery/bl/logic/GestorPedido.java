package com.fastdelivery.bl.logic;

import com.fastdelivery.bl.dao.DAOPedido;
import com.fastdelivery.bl.entities.Cliente;
import com.fastdelivery.bl.entities.Pedido;
import com.fastdelivery.bl.entities.Producto;

public class GestorPedido {
    private DAOPedido daoPedido;

    public GestorPedido() {
        daoPedido = new DAOPedido();
    }

    public String crearPedido(Cliente cliente, Producto[] productos, int[] cantidades) {
        try {
            Pedido pedido = new Pedido(cliente);
            for (int i = 0; i < productos.length; i++) {
                pedido.agregarProducto(productos[i], cantidades[i]);
            }
            daoPedido.registrar(pedido);
            return "Pedido registrado exitosamente con ID: " + pedido.getId();
        } catch (Exception e) {
            return "Error al registrar pedido: " + e.getMessage();
        }
    }
}
