package org.alejandro.dam2.inventario.vista;

import java.util.List;
import java.util.Scanner;

import org.alejandro.dam2.inventario.modelo.Administrador;
import org.alejandro.dam2.inventario.modelo.Producto;
import org.alejandro.dam2.inventario.service.ProductoService;

/**
 * Clase encargada de mostrar el menú principal de la aplicación.
 * Permite al administrador gestionar los productos de su empresa.
 */
public class Menu {

    // Servicio de productos utilizado para acceder a la lógica de negocio
    private ProductoService productoService = new ProductoService();

    // Scanner para leer datos introducidos por el usuario
    private Scanner scanner = new Scanner(System.in);

    /**
     * Inicia el menú principal de productos.
     * Recibe el administrador autenticado para saber a qué empresa pertenece.
     */
    public void iniciar(Administrador admin) {

        int opcion;

        do {
            System.out.println();
            System.out.println("===== MENÚ =====");
            System.out.println("1. Listar productos");
            System.out.println("2. Crear producto");
            System.out.println("3. Modificar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (opcion) {
                    case 1 -> listarProductos(admin);
                    case 2 -> crearProducto(admin);
                    case 3 -> modificarProducto(admin);
                    case 4 -> eliminarProducto(admin);
                    case 0 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción no válida");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    /**
     * Lista los productos pertenecientes a la empresa del administrador.
     */
    private void listarProductos(Administrador admin) throws Exception {
        List<Producto> productos = productoService.listarProductosEmpresa(admin.getIdEmpresa());

        System.out.println("Productos:");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    /**
     * Solicita los datos de un producto y lo crea.
     */
    private void crearProducto(Administrador admin) throws Exception {

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio: ");
        double precio = scanner.nextDouble();

        System.out.print("Stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Categoría: ");
        String categoria = scanner.nextLine();

        Producto producto = new Producto(nombre, precio, stock, categoria, admin.getIdEmpresa());

        productoService.crearProducto(producto);

        System.out.println("Producto creado correctamente");
    }

    /**
     * Modifica un producto existente.
     * Comprueba que el producto pertenezca a la empresa del administrador.
     */
    private void modificarProducto(Administrador admin) throws Exception {

        System.out.print("ID del producto a modificar: ");
        int idProducto = scanner.nextInt();
        scanner.nextLine();

        Producto producto = productoService.buscarProducto(idProducto);

        if (producto == null || producto.getIdEmpresa() != admin.getIdEmpresa()) {
            System.out.println("No existe un producto con ese ID para esta empresa");
            return;
        }

        System.out.println("Producto actual:");
        System.out.println(producto);

        System.out.print("Nuevo nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Nuevo precio: ");
        double precio = scanner.nextDouble();

        System.out.print("Nuevo stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nueva categoría: ");
        String categoria = scanner.nextLine();

        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setCategoria(categoria);

        productoService.actualizarProducto(producto);

        System.out.println("Producto modificado correctamente");
    }

    /**
     * Elimina un producto de la empresa del administrador.
     */
    private void eliminarProducto(Administrador admin) throws Exception {

        System.out.print("ID del producto: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        productoService.eliminarProducto(id, admin.getIdEmpresa());

        System.out.println("Producto eliminado");
    }
}