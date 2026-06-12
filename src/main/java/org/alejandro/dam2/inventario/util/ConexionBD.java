package org.alejandro.dam2.inventario.util;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de gestionar la conexión con la base de datos SQLite.
 * Centraliza la lógica de conexión para que pueda ser reutilizada en todo el proyecto.
 */
public class ConexionBD {

    // Nombre de la carpeta donde se almacenará la base de datos
    private static final String CARPETA = "datos";

    // URL de conexión a SQLite
    // Indica que el archivo de base de datos estará dentro de la carpeta "datos"
    private static final String URL = "jdbc:sqlite:" + CARPETA + "/inventario.db";

    /**
     * Constructor privado para evitar instanciación.
     * Esta clase solo se utiliza mediante métodos estáticos.
     */
    private ConexionBD() {
    }

    /**
     * Método que devuelve una conexión a la base de datos.
     *
     * @return Connection objeto de conexión JDBC
     * @throws SQLException si ocurre un error al conectar
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Carga del driver de SQLite
            Class.forName("org.sqlite.JDBC");

            // Comprobación de la existencia de la carpeta "datos"
            // Si no existe, se crea automáticamente
            File carpetaDatos = new File(CARPETA);
            if (!carpetaDatos.exists()) {
                carpetaDatos.mkdirs();
            }

        } catch (ClassNotFoundException e) {
            // Error si no se encuentra el driver
            throw new SQLException("No se ha encontrado el driver de SQLite", e);
        }

        // Se devuelve la conexión a la base de datos
        return DriverManager.getConnection(URL);
    }
}