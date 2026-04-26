package com.fastdelivery.bl.logic;

import com.fastdelivery.bl.dao.DAOProducto;
import com.fastdelivery.bl.entities.Producto;

import java.util.List;

public class GestorProducto {
    private DAOProducto daoProducto;

    public GestorProducto() {
        daoProducto = new DAOProducto();
    }

    public String registrarProducto(String nombre, double precio) {
        try {
            Producto producto = new Producto(nombre, precio);
            daoProducto.registrar(producto);
            return "Producto registrado exitosamente con ID: " + producto.getId();
        } catch (Exception e) {
            return "Error al registrar producto: " + e.getMessage();
        }
    }

    public List<Producto> listarProductos() {
        try {
            return daoProducto.listar();
        } catch (Exception e) {
            System.out.println("Error al listar productos: " + e.getMessage());
            return null;
        }
    }
}
