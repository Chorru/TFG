package org.alejandro.dam2.inventario.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.alejandro.dam2.inventario.modelo.Producto;
import org.alejandro.dam2.inventario.util.ConexionBD;

/**
 * Clase DAO encargada del acceso a datos de la tabla PRODUCTO.
 * Implementa las operaciones CRUD sobre productos.
 */
public class ProductoDAO {

    /**
     * Inserta un nuevo producto en la base de datos.
     */
    public void insertar(Producto producto) throws SQLException {
        String sql = """
                INSERT INTO PRODUCTO (nombre, precio, stock, categoria, id_empresa)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Se asignan los valores del objeto Producto a la consulta SQL
            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getStock());
            ps.setString(4, producto.getCategoria());
            ps.setInt(5, producto.getIdEmpresa());

            // Ejecuta la inserción
            ps.executeUpdate();
        }
    }

    /**
     * Lista todos los productos pertenecientes a una empresa concreta.
     * Esto garantiza la separación de datos entre empresas.
     */
    public List<Producto> listarPorEmpresa(int idEmpresa) throws SQLException {
        List<Producto> productos = new ArrayList<>();

        String sql = """
                SELECT id_producto, nombre, precio, stock, categoria, id_empresa
                FROM PRODUCTO
                WHERE id_empresa = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Filtra productos por empresa
            ps.setInt(1, idEmpresa);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Producto producto = new Producto();

                    // Conversión de cada fila de la base de datos a un objeto Producto
                    producto.setIdProducto(rs.getInt("id_producto"));
                    producto.setNombre(rs.getString("nombre"));
                    producto.setPrecio(rs.getDouble("precio"));
                    producto.setStock(rs.getInt("stock"));
                    producto.setCategoria(rs.getString("categoria"));
                    producto.setIdEmpresa(rs.getInt("id_empresa"));

                    productos.add(producto);
                }
            }
        }

        return productos;
    }

    /**
     * Busca un producto por su identificador.
     */
    public Producto buscarPorId(int idProducto) throws SQLException {
        String sql = """
                SELECT id_producto, nombre, precio, stock, categoria, id_empresa
                FROM PRODUCTO
                WHERE id_producto = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idProducto);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Producto producto = new Producto();

                    producto.setIdProducto(rs.getInt("id_producto"));
                    producto.setNombre(rs.getString("nombre"));
                    producto.setPrecio(rs.getDouble("precio"));
                    producto.setStock(rs.getInt("stock"));
                    producto.setCategoria(rs.getString("categoria"));
                    producto.setIdEmpresa(rs.getInt("id_empresa"));

                    return producto;
                }
            }
        }

        // Si no existe producto con ese ID, devuelve null
        return null;
    }

    /**
     * Actualiza los datos de un producto.
     * Se comprueba también el id_empresa para evitar modificar productos de otra empresa.
     */
    public void actualizar(Producto producto) throws SQLException {
        String sql = """
                UPDATE PRODUCTO
                SET nombre = ?, precio = ?, stock = ?, categoria = ?
                WHERE id_producto = ? AND id_empresa = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getStock());
            ps.setString(4, producto.getCategoria());
            ps.setInt(5, producto.getIdProducto());
            ps.setInt(6, producto.getIdEmpresa());

            ps.executeUpdate();
        }
    }

    /**
     * Elimina un producto de la base de datos.
     * Se usa id_empresa para asegurar que solo se borren productos de la empresa actual.
     */
    public void eliminar(int idProducto, int idEmpresa) throws SQLException {
        String sql = """
                DELETE FROM PRODUCTO
                WHERE id_producto = ? AND id_empresa = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idProducto);
            ps.setInt(2, idEmpresa);

            ps.executeUpdate();
        }
    }
}