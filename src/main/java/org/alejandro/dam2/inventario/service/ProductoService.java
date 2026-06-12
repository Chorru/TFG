package org.alejandro.dam2.inventario.service;

import java.sql.SQLException;
import java.util.List;

import org.alejandro.dam2.inventario.dao.ProductoDAO;
import org.alejandro.dam2.inventario.modelo.Producto;

/**
 * Clase de servicio encargada de la lógica de negocio relacionada con productos.
 * Actúa como intermediaria entre la vista y el DAO.
 */
public class ProductoService {

    // DAO utilizado para acceder a la base de datos
    private ProductoDAO productoDAO = new ProductoDAO();

    /**
     * Crea un nuevo producto después de validar sus datos.
     */
    public void crearProducto(Producto producto) throws SQLException {

        // Validación del nombre
        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío");
        }

        // Validación del precio
        if (producto.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        // Validación del stock
        if (producto.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }

        // Validación de empresa asociada
        if (producto.getIdEmpresa() <= 0) {
            throw new IllegalArgumentException("El producto debe pertenecer a una empresa válida");
        }

        // Si todo es correcto, se inserta mediante el DAO
        productoDAO.insertar(producto);
    }

    /**
     * Obtiene todos los productos de una empresa.
     */
    public List<Producto> listarProductosEmpresa(int idEmpresa) throws SQLException {
        return productoDAO.listarPorEmpresa(idEmpresa);
    }

    /**
     * Busca un producto por su ID.
     */
    public Producto buscarProducto(int idProducto) throws SQLException {
        return productoDAO.buscarPorId(idProducto);
    }

    /**
     * Actualiza un producto después de validar sus datos.
     */
    public void actualizarProducto(Producto producto) throws SQLException {

        // Validación del ID del producto
        if (producto.getIdProducto() <= 0) {
            throw new IllegalArgumentException("ID de producto inválido");
        }

        // Validación del nombre
        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío");
        }

        // Validación del precio
        if (producto.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        // Validación del stock
        if (producto.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }

        // Si todo es correcto, se actualiza mediante el DAO
        productoDAO.actualizar(producto);
    }

    /**
     * Elimina un producto de una empresa concreta.
     */
    public void eliminarProducto(int idProducto, int idEmpresa) throws SQLException {
        productoDAO.eliminar(idProducto, idEmpresa);
    }
}