package org.alejandro.dam2.inventario.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.alejandro.dam2.inventario.modelo.Administrador;
import org.alejandro.dam2.inventario.util.ConexionBD;

/**
 * Clase DAO encargada del acceso a datos de la tabla ADMINISTRADOR.
 * Gestiona la inserción de administradores y la autenticación.
 */
public class AdministradorDAO {

    /**
     * Inserta un nuevo administrador en la base de datos.
     */
    public void insertar(Administrador administrador) throws SQLException {
        String sql = """
                INSERT INTO ADMINISTRADOR (nombre, correo, password, id_empresa)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Se asignan los valores del objeto Administrador a la consulta SQL
            ps.setString(1, administrador.getNombre());
            ps.setString(2, administrador.getCorreo());
            ps.setString(3, administrador.getPassword());
            ps.setInt(4, administrador.getIdEmpresa());

            // Ejecuta la inserción
            ps.executeUpdate();
        }
    }

    /**
     * Comprueba si existe un administrador con el correo y contraseña indicados.
     * Si existe, devuelve el objeto Administrador.
     * Si no existe, devuelve null.
     */
    public Administrador autenticar(String correo, String password) throws SQLException {
        String sql = """
                SELECT id_admin, nombre, correo, password, id_empresa
                FROM ADMINISTRADOR
                WHERE correo = ? AND password = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Parámetros introducidos por el usuario en el login
            ps.setString(1, correo);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                // Si encuentra una coincidencia, crea el objeto Administrador
                if (rs.next()) {
                    Administrador admin = new Administrador();

                    admin.setIdAdmin(rs.getInt("id_admin"));
                    admin.setNombre(rs.getString("nombre"));
                    admin.setCorreo(rs.getString("correo"));
                    admin.setPassword(rs.getString("password"));
                    admin.setIdEmpresa(rs.getInt("id_empresa"));

                    return admin;
                }
            }
        }

        // Si no hay coincidencia, el login falla
        return null;
    }
}