package com.fastdelivery.dl;

import com.fastdelivery.utils.Utilidades;

import java.io.IOException;
import java.sql.SQLException;

public class Conector {

    private static AccesoBD conexionBD = null;

    public static AccesoBD getConexion() throws SQLException, ClassNotFoundException, IOException {
        if (conexionBD != null) return conexionBD;
        String[] propiedades = Utilidades.getProperties();
        String direccion = "jdbc:mysql://" + propiedades[1] + "/" + propiedades[2];
        String usuario = propiedades[3];
        String contrasenia = propiedades[4];
        return conexionBD = new AccesoBD(direccion, usuario, contrasenia);
    }
}
