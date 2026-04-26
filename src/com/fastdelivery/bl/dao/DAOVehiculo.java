package com.fastdelivery.bl.dao;

import com.fastdelivery.bl.entities.Vehiculo;
import com.fastdelivery.dl.AccesoBD;
import com.fastdelivery.dl.Conector;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DAOVehiculo {
    public void registrar(Vehiculo vehiculo) throws Exception {
        AccesoBD acceso = Conector.getConexion();
        String query = "INSERT INTO vehiculos (matricula, modelo) VALUES (?, ?)";
        ResultSet rs = acceso.ejecutarStatementYObtenerId(query, vehiculo.getDetalles().substring(vehiculo.getDetalles().indexOf("(")+1, vehiculo.getDetalles().indexOf(")")), vehiculo.getDetalles().substring(0, vehiculo.getDetalles().indexOf(" (")));
        if (rs.next()) {
            vehiculo.setId(rs.getInt(1));
        }
    }

    public List<Vehiculo> listar() throws Exception {
        AccesoBD acceso = Conector.getConexion();
        String query = "SELECT id, matricula, modelo FROM vehiculos";
        ResultSet rs = acceso.ejecutarQuery(query);
        List<Vehiculo> lista = new ArrayList<>();
        while (rs.next()) {
            Vehiculo v = new Vehiculo(rs.getString("matricula"), rs.getString("modelo"));
            v.setId(rs.getInt("id"));
            lista.add(v);
        }
        return lista;
    }
}
