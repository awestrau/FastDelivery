package com.fastdelivery.ui;

import com.fastdelivery.bl.entities.Cliente;
import com.fastdelivery.bl.entities.Producto;
import com.fastdelivery.bl.entities.Repartidor;
import com.fastdelivery.tl.Controlador;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

public class Menu {
    private static Controlador controlador = new Controlador();
    private static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

    public static void mostrarMenu() {
        int opcion = -1;
        do {
            System.out.println("\n=== FAST DELIVERY MVC + DAO ===");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Registrar Producto");
            System.out.println("4. Listar Productos");
            System.out.println("5. Registrar Repartidor");
            System.out.println("6. Listar Repartidores");
            System.out.println("7. Crear Pedido (Demostración)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = Integer.parseInt(in.readLine());
                procesarOpcion(opcion);
            } catch (Exception e) {
                System.out.println("Error: Ingrese un valor válido.");
            }
        } while (opcion != 0);
    }

    private static void procesarOpcion(int opcion) throws Exception {
        switch (opcion) {
            case 1:
                System.out.print("Nombre: "); String nc = in.readLine();
                System.out.print("Correo: "); String cc = in.readLine();
                System.out.print("Password: "); String pc = in.readLine();
                System.out.print("Dirección: "); String dc = in.readLine();
                System.out.println(controlador.registrarCliente(nc, cc, pc, dc));
                break;
            case 2:
                List<Cliente> clientes = controlador.listarClientes();
                if(clientes != null && !clientes.isEmpty()) {
                    for(Cliente c : clientes) System.out.println(c.getId() + " - " + c.getNombre() + " (" + c.getCorreo() + ")");
                } else System.out.println("No hay clientes.");
                break;
            case 3:
                System.out.print("Nombre del Producto: "); String np = in.readLine();
                System.out.print("Precio: "); double pp = Double.parseDouble(in.readLine());
                System.out.println(controlador.registrarProducto(np, pp));
                break;
            case 4:
                List<Producto> productos = controlador.listarProductos();
                if(productos != null && !productos.isEmpty()) {
                    for(Producto p : productos) System.out.println(p.getId() + " - " + p.getNombre() + " - $" + p.getPrecio());
                } else System.out.println("No hay productos.");
                break;
            case 5:
                System.out.print("Nombre: "); String nr = in.readLine();
                System.out.print("Correo: "); String cr = in.readLine();
                System.out.print("Password: "); String pr = in.readLine();
                System.out.print("Licencia: "); String lr = in.readLine();
                System.out.println(controlador.registrarRepartidor(nr, cr, pr, lr));
                break;
            case 6:
                List<Repartidor> repartidores = controlador.listarRepartidores();
                if(repartidores != null && !repartidores.isEmpty()) {
                    for(Repartidor r : repartidores) System.out.println(r.getId() + " - " + r.getNombre() + " (" + r.getLicenciaConducir() + ")");
                } else System.out.println("No hay repartidores.");
                break;
            case 7:
                // Demostración rápida de creación de pedido con el primer cliente y producto
                List<Cliente> clis = controlador.listarClientes();
                List<Producto> prods = controlador.listarProductos();
                if(clis != null && !clis.isEmpty() && prods != null && !prods.isEmpty()) {
                    Cliente cli = clis.get(0);
                    Producto prod = prods.get(0);
                    Producto[] ps = {prod};
                    int[] cant = {2};
                    System.out.println(controlador.crearPedido(cli, ps, cant));
                } else {
                    System.out.println("Debe existir al menos un cliente y un producto para crear un pedido de demostración.");
                }
                break;
            case 0:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }
}
