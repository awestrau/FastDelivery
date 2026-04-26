package com.fastdelivery.bl.logic;

import com.fastdelivery.bl.dao.DAORepartidor;
import com.fastdelivery.bl.entities.Repartidor;

import java.util.List;

public class GestorRepartidor {
    private DAORepartidor daoRepartidor;

    public GestorRepartidor() {
        daoRepartidor = new DAORepartidor();
    }

    public String registrarRepartidor(String nombre, String correo, String password, String licencia) {
        try {
            Repartidor repartidor = new Repartidor(nombre, correo, password, licencia);
            daoRepartidor.registrar(repartidor);
            return "Repartidor registrado exitosamente con ID: " + repartidor.getId();
        } catch (Exception e) {
            return "Error al registrar repartidor: " + e.getMessage();
        }
    }

    public List<Repartidor> listarRepartidores() {
        try {
            return daoRepartidor.listar();
        } catch (Exception e) {
            System.out.println("Error al listar repartidores: " + e.getMessage());
            return null;
        }
    }
}
