package org.alejandro.dam2.inventario.modelo;

/**
 * Clase que representa la entidad ADMINISTRADOR en la base de datos.
 * Corresponde a la tabla ADMINISTRADOR.
 * Un administrador pertenece a una empresa y puede gestionar sus productos.
 */
public class Administrador {

    // Identificador único del administrador (clave primaria)
    private int idAdmin;

    // Nombre del administrador
    private String nombre;

    // Correo electrónico (único, se usa para login)
    private String correo;

    // Contraseña del administrador
    private String password;

    // Identificador de la empresa a la que pertenece (clave foránea)
    private int idEmpresa;

    /**
     * Constructor vacío necesario para JDBC y DAO.
     */
    public Administrador() {
    }

    /**
     * Constructor completo con ID.
     * Se utiliza cuando el objeto proviene de la base de datos.
     */
    public Administrador(int idAdmin, String nombre, String correo, String password, int idEmpresa) {
        this.idAdmin = idAdmin;
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
        this.idEmpresa = idEmpresa;
    }

    /**
     * Constructor sin ID.
     * Se utiliza al crear un nuevo administrador antes de insertarlo en la base de datos.
     */
    public Administrador(String nombre, String correo, String password, int idEmpresa) {
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
        this.idEmpresa = idEmpresa;
    }

    // ===== GETTERS Y SETTERS =====

    public int getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    /**
     * Método toString para mostrar información del administrador.
     * No se muestra la contraseña por seguridad.
     */
    @Override
    public String toString() {
        return "Administrador{" +
                "idAdmin=" + idAdmin +
                ", nombre='" + nombre + '\'' +
                ", correo='" + correo + '\'' +
                ", idEmpresa=" + idEmpresa +
                '}';
    }
}