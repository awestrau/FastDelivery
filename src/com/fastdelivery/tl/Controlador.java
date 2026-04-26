package com.fastdelivery.tl;

import com.fastdelivery.bl.entities.Cliente;
import com.fastdelivery.bl.entities.Producto;
import com.fastdelivery.bl.entities.Repartidor;
import com.fastdelivery.bl.logic.GestorCliente;
import com.fastdelivery.bl.logic.GestorPedido;
import com.fastdelivery.bl.logic.GestorProducto;
import com.fastdelivery.bl.logic.GestorRepartidor;

import java.util.List;

public class Controlador {
    private GestorCliente gestorCliente = new GestorCliente();
    private GestorProducto gestorProducto = new GestorProducto();
    private GestorRepartidor gestorRepartidor = new GestorRepartidor();
    private GestorPedido gestorPedido = new GestorPedido();

    public String registrarCliente(String nombre, String correo, String password, String direccion) {
        return gestorCliente.registrarCliente(nombre, correo, password, direccion);
    }

    public List<Cliente> listarClientes() {
        return gestorCliente.listarClientes();
    }

    public String registrarProducto(String nombre, double precio) {
        return gestorProducto.registrarProducto(nombre, precio);
    }

    public List<Producto> listarProductos() {
        return gestorProducto.listarProductos();
    }

    public String registrarRepartidor(String nombre, String correo, String password, String licencia) {
        return gestorRepartidor.registrarRepartidor(nombre, correo, password, licencia);
    }

    public List<Repartidor> listarRepartidores() {
        return gestorRepartidor.listarRepartidores();
    }

    public String crearPedido(Cliente cliente, Producto[] productos, int[] cantidades) {
        return gestorPedido.crearPedido(cliente, productos, cantidades);
    }
}
