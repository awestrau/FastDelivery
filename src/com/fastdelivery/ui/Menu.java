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
            System.out.println("7. Crear Pedido");
            System.out.println("8. Listar Pedidos");
            System.out.println("9. Actualizar Estado de Pedido");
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
                System.out.println("=== Crear Pedido ===");
                List<Cliente> clis = controlador.listarClientes();
                if(clis == null || clis.isEmpty()) {
                    System.out.println("No hay clientes registrados.");
                    break;
                }
                for(Cliente c : clis) System.out.println(c.getId() + ". " + c.getNombre());
                System.out.print("Seleccione ID del Cliente: ");
                int idC = Integer.parseInt(in.readLine());
                Cliente cli = null;
                for(Cliente c : clis) if(c.getId() == idC) cli = c;
                if(cli == null) { System.out.println("Cliente no válido."); break; }

                List<Repartidor> reps = controlador.listarRepartidores();
                for(Repartidor r : reps) System.out.println(r.getId() + ". " + r.getNombre());
                System.out.print("Seleccione ID del Repartidor (0 para ninguno): ");
                int idR = Integer.parseInt(in.readLine());
                Repartidor rep = null;
                if (idR != 0) {
                    for(Repartidor r : reps) if(r.getId() == idR) rep = r;
                }

                List<Producto> prods = controlador.listarProductos();
                if(prods == null || prods.isEmpty()) {
                    System.out.println("No hay productos registrados.");
                    break;
                }
                
                java.util.ArrayList<Producto> prodsList = new java.util.ArrayList<>();
                java.util.ArrayList<Integer> cantsList = new java.util.ArrayList<>();
                boolean seguir = true;
                while(seguir) {
                    for(Producto p : prods) System.out.println(p.getId() + ". " + p.getNombre() + " - $" + p.getPrecio());
                    System.out.print("Seleccione ID del Producto (0 para terminar): ");
                    int idP = Integer.parseInt(in.readLine());
                    if(idP == 0) {
                        seguir = false;
                    } else {
                        Producto prod = null;
                        for(Producto p : prods) if(p.getId() == idP) prod = p;
                        if(prod != null) {
                            System.out.print("Cantidad: ");
                            int cant = Integer.parseInt(in.readLine());
                            prodsList.add(prod);
                            cantsList.add(cant);
                        } else {
                            System.out.println("Producto no válido.");
                        }
                    }
                }
                
                if(!prodsList.isEmpty()) {
                    Producto[] ps = prodsList.toArray(new Producto[0]);
                    int[] cs = new int[cantsList.size()];
                    for(int i=0; i<cs.length; i++) cs[i] = cantsList.get(i);
                    System.out.println(controlador.crearPedido(cli, rep, ps, cs));
                } else {
                    System.out.println("Pedido cancelado: no se agregaron productos.");
                }
                break;
            case 8:
                List<com.fastdelivery.bl.entities.Pedido> pedidos = controlador.listarPedidos();
                if(pedidos != null && !pedidos.isEmpty()) {
                    for(com.fastdelivery.bl.entities.Pedido p : pedidos) {
                        System.out.println("Pedido #" + p.getId() + " - Cliente ID: " + p.getCliente().getId() + " - Repartidor ID: " + (p.getRepartidor() != null ? p.getRepartidor().getId() : "N/A") + " - Estado: " + p.getEstado());
                    }
                } else System.out.println("No hay pedidos.");
                break;
            case 9:
                System.out.print("ID del Pedido a actualizar: ");
                int idPed = Integer.parseInt(in.readLine());
                System.out.println("Nuevos estados: 1. PENDIENTE, 2. EN_CAMINO, 3. COMPLETADO");
                System.out.print("Seleccione estado: ");
                int est = Integer.parseInt(in.readLine());
                com.fastdelivery.bl.entities.EstadoPedido nuevoEstado = null;
                if(est == 1) nuevoEstado = com.fastdelivery.bl.entities.EstadoPedido.PENDIENTE;
                else if(est == 2) nuevoEstado = com.fastdelivery.bl.entities.EstadoPedido.EN_CAMINO;
                else if(est == 3) nuevoEstado = com.fastdelivery.bl.entities.EstadoPedido.COMPLETADO;
                
                if(nuevoEstado != null) {
                    System.out.println(controlador.actualizarEstadoPedido(idPed, nuevoEstado));
                } else {
                    System.out.println("Estado no válido.");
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
