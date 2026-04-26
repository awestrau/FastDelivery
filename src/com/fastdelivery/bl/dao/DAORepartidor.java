package com.fastdelivery.bl.dao;

import com.fastdelivery.bl.entities.Repartidor;
import com.fastdelivery.dl.AccesoBD;
import com.fastdelivery.dl.Conector;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DAORepartidor {
    public void registrar(Repartidor repartidor) throws Exception {
        AccesoBD acceso = Conector.getConexion();
        String query = "INSERT INTO usuarios (nombre, correo, password, tipo, licencia_conducir) VALUES (?, ?, ?, 'REPARTIDOR', ?)";
        ResultSet rs = acceso.ejecutarStatementYObtenerId(query, repartidor.getNombre(), repartidor.getCorreo(), "password123", repartidor.getLicenciaConducir());
        if (rs.next()) {
            repartidor.setId(rs.getInt(1));
        }
    }

    public List<Repartidor> listar() throws Exception {
        AccesoBD acceso = Conector.getConexion();
        String query = "SELECT id, nombre, correo, licencia_conducir FROM usuarios WHERE tipo = 'REPARTIDOR'";
        ResultSet rs = acceso.ejecutarQuery(query);
        List<Repartidor> lista = new ArrayList<>();
        while (rs.next()) {
            Repartidor r = new Repartidor(rs.getString("nombre"), rs.getString("correo"), "password123", rs.getString("licencia_conducir"));
            r.setId(rs.getInt("id"));
            lista.add(r);
        }
        return lista;
    }
}
