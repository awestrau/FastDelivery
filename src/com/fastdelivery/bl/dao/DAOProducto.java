package com.fastdelivery.bl.dao;

import com.fastdelivery.bl.entities.Producto;
import com.fastdelivery.dl.AccesoBD;
import com.fastdelivery.dl.Conector;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DAOProducto {
    public void registrar(Producto producto) throws Exception {
        AccesoBD acceso = Conector.getConexion();
        String query = "INSERT INTO productos (nombre, precio) VALUES (?, ?)";
        ResultSet rs = acceso.ejecutarStatementYObtenerId(query, producto.getNombre(), producto.getPrecio());
        if (rs.next()) {
            producto.setId(rs.getInt(1));
        }
    }

    public List<Producto> listar() throws Exception {
        AccesoBD acceso = Conector.getConexion();
        String query = "SELECT id, nombre, precio FROM productos";
        ResultSet rs = acceso.ejecutarQuery(query);
        List<Producto> lista = new ArrayList<>();
        while (rs.next()) {
            Producto p = new Producto(rs.getString("nombre"), rs.getDouble("precio"));
            p.setId(rs.getInt("id"));
            lista.add(p);
        }
        return lista;
    }
}
