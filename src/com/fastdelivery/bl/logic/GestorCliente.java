package com.fastdelivery.bl.logic;

import com.fastdelivery.bl.dao.DAOCliente;
import com.fastdelivery.bl.entities.Cliente;

import java.util.List;

public class GestorCliente {
    private DAOCliente daoCliente;

    public GestorCliente() {
        daoCliente = new DAOCliente();
    }

    public String registrarCliente(String nombre, String correo, String password, String direccionEnvio) {
        try {
            Cliente cliente = new Cliente(nombre, correo, password, direccionEnvio);
            daoCliente.registrar(cliente);
            return "Cliente registrado exitosamente con ID: " + cliente.getId();
        } catch (Exception e) {
            return "Error al registrar cliente: " + e.getMessage();
        }
    }

    public List<Cliente> listarClientes() {
        try {
            return daoCliente.listar();
        } catch (Exception e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
            return null;
        }
    }
}
