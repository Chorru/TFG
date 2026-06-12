package org.alejandro.dam2.inventario.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.alejandro.dam2.inventario.modelo.Empresa;
import org.alejandro.dam2.inventario.util.ConexionBD;

/**
 * Clase DAO encargada del acceso a datos de la tabla EMPRESA.
 * Implementa las operaciones CRUD sobre empresas.
 */
public class EmpresaDAO {

    /**
     * Inserta una nueva empresa en la base de datos.
     */
    public void insertar(Empresa empresa) throws SQLException {

        String sql = """
                INSERT INTO EMPRESA (nombre, cif, direccion)
                VALUES (?, ?, ?)
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Se asignan los datos del objeto Empresa a la consulta SQL
            ps.setString(1, empresa.getNombre());
            ps.setString(2, empresa.getCif());
            ps.setString(3, empresa.getDireccion());

            // Ejecuta la inserción
            ps.executeUpdate();
        }
    }

    /**
     * Obtiene todas las empresas registradas en la base de datos.
     */
    public List<Empresa> listarTodas() throws SQLException {

        List<Empresa> empresas = new ArrayList<>();

        String sql = """
                SELECT id_empresa, nombre, cif, direccion
                FROM EMPRESA
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Recorre todas las filas obtenidas
            while (rs.next()) {

                Empresa empresa = new Empresa();

                // Conversión de cada fila a un objeto Empresa
                empresa.setIdEmpresa(rs.getInt("id_empresa"));
                empresa.setNombre(rs.getString("nombre"));
                empresa.setCif(rs.getString("cif"));
                empresa.setDireccion(rs.getString("direccion"));

                empresas.add(empresa);
            }
        }

        return empresas;
    }

    /**
     * Busca una empresa por su identificador.
     */
    public Empresa buscarPorId(int idEmpresa) throws SQLException {

        String sql = """
                SELECT id_empresa, nombre, cif, direccion
                FROM EMPRESA
                WHERE id_empresa = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Se asigna el ID buscado
            ps.setInt(1, idEmpresa);

            try (ResultSet rs = ps.executeQuery()) {

                // Si encuentra la empresa, crea el objeto y lo devuelve
                if (rs.next()) {

                    Empresa empresa = new Empresa();

                    empresa.setIdEmpresa(rs.getInt("id_empresa"));
                    empresa.setNombre(rs.getString("nombre"));
                    empresa.setCif(rs.getString("cif"));
                    empresa.setDireccion(rs.getString("direccion"));

                    return empresa;
                }
            }
        }

        // Si no existe, devuelve null
        return null;
    }

    /**
     * Actualiza los datos de una empresa existente.
     */
    public void actualizar(Empresa empresa) throws SQLException {

        String sql = """
                UPDATE EMPRESA
                SET nombre = ?, cif = ?, direccion = ?
                WHERE id_empresa = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Se asignan los nuevos valores
            ps.setString(1, empresa.getNombre());
            ps.setString(2, empresa.getCif());
            ps.setString(3, empresa.getDireccion());

            // ID de la empresa que se actualizará
            ps.setInt(4, empresa.getIdEmpresa());

            // Ejecuta la actualización
            ps.executeUpdate();
        }
    }

    /**
     * Elimina una empresa de la base de datos.
     */
    public void eliminar(int idEmpresa) throws SQLException {

        String sql = """
                DELETE FROM EMPRESA
                WHERE id_empresa = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // ID de la empresa a eliminar
            ps.setInt(1, idEmpresa);

            // Ejecuta la eliminación
            ps.executeUpdate();
        }
    }
}