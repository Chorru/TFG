package org.alejandro.dam2.inventario.service;

import java.sql.SQLException;
import java.util.List;

import org.alejandro.dam2.inventario.dao.EmpresaDAO;
import org.alejandro.dam2.inventario.modelo.Empresa;

/**
 * Clase de servicio encargada de la lógica de negocio relacionada
 * con las empresas.
 * Actúa como intermediaria entre la vista y el DAO.
 */
public class EmpresaService {

    // DAO utilizado para acceder a la base de datos
    private EmpresaDAO empresaDAO = new EmpresaDAO();

    /**
     * Crea una nueva empresa después de validar sus datos.
     */
    public void crearEmpresa(Empresa empresa) throws SQLException {

        // Validación del nombre
        if (empresa.getNombre() == null || empresa.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        // Validación del CIF
        if (empresa.getCif() == null || empresa.getCif().isBlank()) {
            throw new IllegalArgumentException("El CIF no puede estar vacío");
        }

        // Si los datos son válidos, se inserta la empresa
        empresaDAO.insertar(empresa);
    }

    /**
     * Obtiene todas las empresas registradas.
     */
    public List<Empresa> obtenerEmpresas() throws SQLException {
        return empresaDAO.listarTodas();
    }

    /**
     * Busca una empresa por su identificador.
     */
    public Empresa obtenerPorId(int id) throws SQLException {
        return empresaDAO.buscarPorId(id);
    }

    /**
     * Actualiza una empresa existente después de validar el ID.
     */
    public void actualizarEmpresa(Empresa empresa) throws SQLException {

        // Validación del ID
        if (empresa.getIdEmpresa() <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        // Se actualiza la empresa mediante el DAO
        empresaDAO.actualizar(empresa);
    }

    /**
     * Elimina una empresa según su identificador.
     */
    public void eliminarEmpresa(int id) throws SQLException {
        empresaDAO.eliminar(id);
    }
}