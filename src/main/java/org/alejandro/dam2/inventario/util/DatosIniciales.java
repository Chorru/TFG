package org.alejandro.dam2.inventario.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Clase encargada de insertar datos iniciales en la base de datos.
 * Solo inserta los datos si todavía no existen.
 */
public class DatosIniciales {

    /**
     * Inserta empresas, administradores y productos demo.
     */
    public static void cargarDatos() {

        try (Connection conn = ConexionBD.getConnection()) {

            // =====================================================
            // COMPROBAR SI YA EXISTEN ADMINISTRADORES
            // =====================================================

            String comprobarAdmin = """
                    SELECT COUNT(*)
                    FROM ADMINISTRADOR
                    """;

            PreparedStatement psComprobar =
                    conn.prepareStatement(comprobarAdmin);

            ResultSet rs = psComprobar.executeQuery();

            // Si ya existen datos, no vuelve a insertarlos
            if (rs.next() && rs.getInt(1) > 0) {
                return;
            }

            // =====================================================
            // INSERTAR EMPRESA 1 - TECHSOLUTIONS
            // =====================================================

            String sqlEmpresa = """
                    INSERT INTO EMPRESA(nombre, cif, direccion)
                    VALUES (?, ?, ?)
                    """;

            PreparedStatement psEmpresa =
                    conn.prepareStatement(sqlEmpresa);

            psEmpresa.setString(1, "TechSolutions");
            psEmpresa.setString(2, "B12345678");
            psEmpresa.setString(3, "Calle Tecnología 15");

            psEmpresa.executeUpdate();

            // =====================================================
            // INSERTAR EMPRESA 2 - MOTORFIX
            // =====================================================

            PreparedStatement psEmpresa2 =
                    conn.prepareStatement(sqlEmpresa);

            psEmpresa2.setString(1, "MotorFix");
            psEmpresa2.setString(2, "B87654321");
            psEmpresa2.setString(3, "Avenida Mecánica 8");

            psEmpresa2.executeUpdate();

            // =====================================================
            // INSERTAR ADMINISTRADOR 1
            // =====================================================

            String sqlAdmin = """
                    INSERT INTO ADMINISTRADOR(nombre, correo, password, id_empresa)
                    VALUES (?, ?, ?, ?)
                    """;

            PreparedStatement psAdmin =
                    conn.prepareStatement(sqlAdmin);

            psAdmin.setString(1, "Alejandro");
            psAdmin.setString(2, "alejandro@techsolutions.com");
            psAdmin.setString(3, "1234");
            psAdmin.setInt(4, 1);

            psAdmin.executeUpdate();

            // =====================================================
            // INSERTAR ADMINISTRADOR 2
            // =====================================================

            PreparedStatement psAdmin2 =
                    conn.prepareStatement(sqlAdmin);

            psAdmin2.setString(1, "María");
            psAdmin2.setString(2, "maria@motorfix.com");
            psAdmin2.setString(3, "1234");
            psAdmin2.setInt(4, 2);

            psAdmin2.executeUpdate();

            // =====================================================
            // INSERTAR PRODUCTOS
            // =====================================================

            String sqlProducto = """
                    INSERT INTO PRODUCTO(nombre, precio, stock, categoria, id_empresa)
                    VALUES (?, ?, ?, ?, ?)
                    """;

            // =====================================================
            // PRODUCTOS TECHSOLUTIONS
            // =====================================================

            PreparedStatement psProducto1 =
                    conn.prepareStatement(sqlProducto);

            psProducto1.setString(1, "Teclado mecánico");
            psProducto1.setDouble(2, 49.99);
            psProducto1.setInt(3, 10);
            psProducto1.setString(4, "Informática");
            psProducto1.setInt(5, 1);

            psProducto1.executeUpdate();

            PreparedStatement psProducto2 =
                    conn.prepareStatement(sqlProducto);

            psProducto2.setString(1, "Monitor gaming");
            psProducto2.setDouble(2, 189.99);
            psProducto2.setInt(3, 5);
            psProducto2.setString(4, "Informática");
            psProducto2.setInt(5, 1);

            psProducto2.executeUpdate();

            PreparedStatement psProducto3 =
                    conn.prepareStatement(sqlProducto);

            psProducto3.setString(1, "Ratón inalámbrico");
            psProducto3.setDouble(2, 24.99);
            psProducto3.setInt(3, 15);
            psProducto3.setString(4, "Informática");
            psProducto3.setInt(5, 1);

            psProducto3.executeUpdate();

            // =====================================================
            // PRODUCTOS MOTORFIX
            // =====================================================

            PreparedStatement psProducto4 =
                    conn.prepareStatement(sqlProducto);

            psProducto4.setString(1, "Aceite 5W30");
            psProducto4.setDouble(2, 35.50);
            psProducto4.setInt(3, 20);
            psProducto4.setString(4, "Taller");
            psProducto4.setInt(5, 2);

            psProducto4.executeUpdate();

            PreparedStatement psProducto5 =
                    conn.prepareStatement(sqlProducto);

            psProducto5.setString(1, "Filtro de aire");
            psProducto5.setDouble(2, 18.75);
            psProducto5.setInt(3, 12);
            psProducto5.setString(4, "Taller");
            psProducto5.setInt(5, 2);

            psProducto5.executeUpdate();

            PreparedStatement psProducto6 =
                    conn.prepareStatement(sqlProducto);

            psProducto6.setString(1, "Batería coche");
            psProducto6.setDouble(2, 95.00);
            psProducto6.setInt(3, 7);
            psProducto6.setString(4, "Taller");
            psProducto6.setInt(5, 2);

            psProducto6.executeUpdate();

            System.out.println("Datos iniciales insertados correctamente");

        } catch (Exception e) {

            System.out.println("Error cargando datos iniciales");

            e.printStackTrace();
        }
    }
}