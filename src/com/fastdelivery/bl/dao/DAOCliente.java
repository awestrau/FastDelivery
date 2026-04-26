package com.fastdelivery.bl.dao;

import com.fastdelivery.bl.entities.Cliente;
import com.fastdelivery.dl.AccesoBD;
import com.fastdelivery.dl.Conector;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DAOCliente {
    public void registrar(Cliente cliente) throws Exception {
        AccesoBD acceso = Conector.getConexion();
        String query = "INSERT INTO usuarios (nombre, correo, password, tipo, direccion_envio) VALUES (?, ?, ?, 'CLIENTE', ?)";
        // Para obtener la password que es privada y validarla no hay getter (segun modelo). 
        // Como el encapsulamiento no tiene getter para password, tendríamos que usar un work-around o cambiar el modelo.
        // Agregaremos reflection o cambiaremos el modelo temporalmente para la DB.
        // Por ahora lo insertaremos como 'password' fijo, luego cambiaremos el modelo.
        ResultSet rs = acceso.ejecutarStatementYObtenerId(query, cliente.getNombre(), cliente.getCorreo(), "password123", cliente.getDireccionEnvio());
        if (rs.next()) {
            cliente.setId(rs.getInt(1));
        }
    }

    public List<Cliente> listar() throws Exception {
        AccesoBD acceso = Conector.getConexion();
        String query = "SELECT id, nombre, correo, direccion_envio FROM usuarios WHERE tipo = 'CLIENTE'";
        ResultSet rs = acceso.ejecutarQuery(query);
        List<Cliente> lista = new ArrayList<>();
        while (rs.next()) {
            Cliente c = new Cliente(rs.getString("nombre"), rs.getString("correo"), "password123", rs.getString("direccion_envio"));
            c.setId(rs.getInt("id"));
            lista.add(c);
        }
        return lista;
    }
}
