package org.alejandro.dam2.inventario.util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Clase encargada de inicializar la base de datos.
 * Crea las tablas necesarias si todavía no existen.
 */
public class InicializarBD {

    /**
     * Constructor privado para evitar crear objetos de esta clase.
     * Se utiliza únicamente mediante métodos estáticos.
     */
    private InicializarBD() {
    }

    /**
     * Método que crea las tablas principales del sistema:
     * EMPRESA, ADMINISTRADOR y PRODUCTO.
     *
     * @throws SQLException si ocurre un error al ejecutar el SQL
     */
    public static void crearTablas() throws SQLException {

        // Tabla que almacena las empresas registradas en el sistema
        String sqlEmpresa = """
                CREATE TABLE IF NOT EXISTS EMPRESA (
                    id_empresa INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    cif TEXT NOT NULL UNIQUE,
                    direccion TEXT
                );
                """;

        // Tabla que almacena los administradores asociados a una empresa
        String sqlAdministrador = """
                CREATE TABLE IF NOT EXISTS ADMINISTRADOR (
                    id_admin INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    correo TEXT NOT NULL UNIQUE,
                    password TEXT NOT NULL,
                    id_empresa INTEGER NOT NULL,
                    FOREIGN KEY (id_empresa) REFERENCES EMPRESA(id_empresa)
                );
                """;

        // Tabla que almacena los productos de cada empresa
        // Incluye restricciones para evitar precios o stock negativos
        String sqlProducto = """
                CREATE TABLE IF NOT EXISTS PRODUCTO (
                    id_producto INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    precio REAL NOT NULL CHECK (precio >= 0),
                    stock INTEGER NOT NULL CHECK (stock >= 0),
                    categoria TEXT,
                    id_empresa INTEGER NOT NULL,
                    FOREIGN KEY (id_empresa) REFERENCES EMPRESA(id_empresa)
                );
                """;

        // Se abre la conexión y se ejecutan las sentencias SQL
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sqlEmpresa);
            stmt.execute(sqlAdministrador);
            stmt.execute(sqlProducto);
        }
    }
}