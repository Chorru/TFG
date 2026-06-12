package org.alejandro.dam2.inventario.modelo;

/**
 * Clase que representa la entidad PRODUCTO en la base de datos.
 * Corresponde a la tabla PRODUCTO.
 * Cada producto pertenece a una empresa.
 */
public class Producto {

    // Identificador único del producto (clave primaria)
    private int idProducto;

    // Nombre del producto
    private String nombre;

    // Precio del producto (no puede ser negativo)
    private double precio;

    // Cantidad disponible (stock, no puede ser negativo)
    private int stock;

    // Categoría del producto
    private String categoria;

    // Identificador de la empresa a la que pertenece (clave foránea)
    private int idEmpresa;

    /**
     * Constructor vacío necesario para JDBC y DAO.
     */
    public Producto() {
    }

    /**
     * Constructor completo con ID.
     * Se utiliza cuando el producto se obtiene desde la base de datos.
     */
    public Producto(int idProducto, String nombre, double precio, int stock, String categoria, int idEmpresa) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
        this.idEmpresa = idEmpresa;
    }

    /**
     * Constructor sin ID.
     * Se utiliza para crear nuevos productos antes de insertarlos en la base de datos.
     */
    public Producto(String nombre, double precio, int stock, String categoria, int idEmpresa) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
        this.idEmpresa = idEmpresa;
    }

    // ===== GETTERS Y SETTERS =====

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del producto.
     * Debe ser un valor mayor o igual a 0.
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    /**
     * Establece el stock del producto.
     * Debe ser un valor mayor o igual a 0.
     */
    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    /**
     * Método toString para mostrar la información del producto.
     * Se utiliza principalmente en el menú por consola.
     */
    @Override
    public String toString() {
        return "Producto{" +
                "idProducto=" + idProducto +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", categoria='" + categoria + '\'' +
                ", idEmpresa=" + idEmpresa +
                '}';
    }
}