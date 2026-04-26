package com.fastdelivery.bl.dao;

import com.fastdelivery.bl.entities.DetallePedido;
import com.fastdelivery.bl.entities.EstadoPedido;
import com.fastdelivery.bl.entities.Pedido;
import com.fastdelivery.dl.AccesoBD;
import com.fastdelivery.dl.Conector;

import java.sql.ResultSet;

public class DAOPedido {
    public void registrar(Pedido pedido) throws Exception {
        AccesoBD acceso = Conector.getConexion();
        
        Integer idRepartidor = pedido.getRepartidor() != null ? pedido.getRepartidor().getId() : null;
        
        String queryPedido = "INSERT INTO pedidos (id_cliente, id_repartidor, estado) VALUES (?, ?, ?)";
        ResultSet rs = acceso.ejecutarStatementYObtenerId(queryPedido, pedido.getCliente().getId(), idRepartidor, pedido.getEstado().name());
        
        if (rs.next()) {
            pedido.setId(rs.getInt(1));
        }

        for (DetallePedido dp : pedido.getDetalles()) {
            String queryDetalle = "INSERT INTO detalles_pedido (id_pedido, id_producto, cantidad) VALUES (?, ?, ?)";
            acceso.ejecutarStatement(queryDetalle, pedido.getId(), dp.getProducto().getId(), dp.getCantidad());
        }
    }
}
