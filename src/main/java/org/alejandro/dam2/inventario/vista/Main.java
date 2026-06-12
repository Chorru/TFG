package org.alejandro.dam2.inventario.vista;

import org.alejandro.dam2.inventario.util.DatosIniciales;
import org.alejandro.dam2.inventario.util.InicializarBD;

/**
 * Clase principal de la aplicación.
 */
public class Main {

	public static void main(String[] args) {

	    try {

	        // Crear tablas
	        InicializarBD.crearTablas();

	        // Cargar datos demo
	        DatosIniciales.cargarDatos();

	        // ======================================================
	        // USUARIOS DEMO PARA PRUEBAS Y EXPOSICIÓN
	        // ======================================================
	        //
	        // EMPRESA: TechSolutions
	        // Correo: alejandro@techsolutions.com
	        // Contraseña: 1234
	        //
	        // EMPRESA: MotorFix
	        // Correo: maria@motorfix.com
	        // Contraseña: 1234
	        //
	        // ======================================================

	        // Abrir ventana login
	        new LoginFrame();

	    } catch (Exception e) {

	        e.printStackTrace();
	    }
	}
}