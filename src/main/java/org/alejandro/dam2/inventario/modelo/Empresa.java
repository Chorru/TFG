package org.alejandro.dam2.inventario.modelo;

/**
 * Clase que representa la entidad EMPRESA en la base de datos.
 * Corresponde a la tabla EMPRESA.
 */
public class Empresa {

    // Identificador único de la empresa (clave primaria)
    private int idEmpresa;

    // Nombre de la empresa
    private String nombre;

    // CIF de la empresa (único)
    private String cif;

    // Dirección de la empresa
    private String direccion;

    /**
     * Constructor vacío necesario para trabajar con JDBC y DAO.
     */
    public Empresa() {
    }

    /**
     * Constructor completo (incluye ID).
     * Se usa normalmente cuando el objeto ya viene de la base de datos.
     */
    public Empresa(int idEmpresa, String nombre, String cif, String direccion) {
        this.idEmpresa = idEmpresa;
        this.nombre = nombre;
        this.cif = cif;
        this.direccion = direccion;
    }

    /**
     * Constructor sin ID.
     * Se usa para crear nuevas empresas antes de insertarlas en la base de datos.
     */
    public Empresa(String nombre, String cif, String direccion) {
        this.nombre = nombre;
        this.cif = cif;
        this.direccion = direccion;
    }

    // ===== GETTERS Y SETTERS =====

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCif() {
        return cif;
    }

    public void setCif(String cif) {
        this.cif = cif;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * Método toString para mostrar la información de la empresa.
     * Se utiliza principalmente para depuración y visualización por consola.
     */
    @Override
    public String toString() {
        return "Empresa{" +
                "idEmpresa=" + idEmpresa +
                ", nombre='" + nombre + '\'' +
                ", cif='" + cif + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }
}