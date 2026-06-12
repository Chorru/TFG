package org.alejandro.dam2.inventario.service;

import java.sql.SQLException;

import org.alejandro.dam2.inventario.dao.AdministradorDAO;
import org.alejandro.dam2.inventario.modelo.Administrador;

/**
 * Clase de servicio encargada de la lógica de negocio relacionada
 * con los administradores.
 * Actúa como intermediaria entre la vista y el DAO.
 */
public class AdministradorService {

    // DAO utilizado para acceder a los datos de administradores
    private AdministradorDAO administradorDAO = new AdministradorDAO();

    /**
     * Crea un nuevo administrador después de validar sus datos.
     */
    public void crearAdministrador(Administrador administrador) throws SQLException {

        // Validación del nombre
        if (administrador.getNombre() == null || administrador.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del administrador no puede estar vacío");
        }

        // Validación del correo
        if (administrador.getCorreo() == null || administrador.getCorreo().isBlank()) {
            throw new IllegalArgumentException("El correo no puede estar vacío");
        }

        // Validación de la contraseña
        if (administrador.getPassword() == null || administrador.getPassword().isBlank()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía");
        }

        // Validación de empresa asociada
        if (administrador.getIdEmpresa() <= 0) {
            throw new IllegalArgumentException("El administrador debe pertenecer a una empresa válida");
        }

        // Si todo es correcto, se inserta mediante el DAO
        administradorDAO.insertar(administrador);
    }

    /**
     * Realiza el inicio de sesión de un administrador.
     * Valida los datos introducidos y llama al DAO para comprobarlos.
     */
    public Administrador login(String correo, String password) throws SQLException {

        // Validación del correo introducido
        if (correo == null || correo.isBlank()) {
            throw new IllegalArgumentException("El correo no puede estar vacío");
        }

        // Validación de la contraseña introducida
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía");
        }

        // Devuelve el administrador si existe, o null si el login falla
        return administradorDAO.autenticar(correo, password);
    }
}