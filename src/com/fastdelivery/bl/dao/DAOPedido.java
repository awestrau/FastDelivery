package com.fastdelivery.bl.dao;

import com.fastdelivery.bl.entities.DetallePedido;
import com.fastdelivery.bl.entities.EstadoPedido;
import com.fastdelivery.bl.entities.Pedido;
import com.fastdelivery.dl.AccesoBD;
import com.fastdelivery.dl.Conector;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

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

    public List<Pedido> listar() throws Exception {
        AccesoBD acceso = Conector.getConexion();
        String query = "SELECT id, id_cliente, id_repartidor, estado FROM pedidos";
        ResultSet rs = acceso.ejecutarQuery(query);
        List<Pedido> lista = new ArrayList<>();
        
        // Asumiendo que listamos solo los IDs por simplicidad, aunque idealmente deberíamos cargar cliente y repartidor completo.
        // Para simplificar la consola, solo instanciaremos Pedido con cliente nulo (solo ID) o podemos omitir cargar detalles enteros si solo queremos un listado simple.
        // Lo haremos cargando temporalmente IDs en clientes dummy si es necesario, pero Pedido pide Cliente en el constructor.
        while (rs.next()) {
            com.fastdelivery.bl.entities.Cliente dummyCliente = new com.fastdelivery.bl.entities.Cliente("", "", "", "");
            dummyCliente.setId(rs.getInt("id_cliente"));
            Pedido p = new Pedido(dummyCliente);
            p.setId(rs.getInt("id"));
            int idRepartidor = rs.getInt("id_repartidor");
            if(!rs.wasNull()) {
                com.fastdelivery.bl.entities.Repartidor dummyRepartidor = new com.fastdelivery.bl.entities.Repartidor("", "", "", "");
                dummyRepartidor.setId(idRepartidor);
                p.asignarRepartidor(dummyRepartidor);
            }
            p.setEstado(EstadoPedido.valueOf(rs.getString("estado")));
            lista.add(p);
        }
        return lista;
    }

    public void actualizarEstado(int idPedido, EstadoPedido estado) throws Exception {
        AccesoBD acceso = Conector.getConexion();
        String query = "UPDATE pedidos SET estado = ? WHERE id = ?";
        acceso.ejecutarStatement(query, estado.name(), idPedido);
    }
}
