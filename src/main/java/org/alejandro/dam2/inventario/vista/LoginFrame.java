package org.alejandro.dam2.inventario.vista;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

import org.alejandro.dam2.inventario.modelo.Administrador;
import org.alejandro.dam2.inventario.service.AdministradorService;

/**
 * Ventana de inicio de sesión.
 */
public class LoginFrame extends JFrame {

    // Campo para introducir el correo
    private JTextField txtCorreo;

    // Campo para introducir la contraseña
    private JPasswordField txtPassword;

    // Botón de login
    private JButton btnLogin;

    // Servicio de administradores
    private AdministradorService adminService;

    /**
     * Constructor de la ventana.
     */
    public LoginFrame() {

        adminService = new AdministradorService();

        // Configuración básica de la ventana
        setTitle("Login - Inventario Multiempresa");
        setSize(400, 200);

        // Cerrar aplicación al cerrar ventana
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // Centrar ventana
        setLocationRelativeTo(null);

        // Layout simple
        setLayout(new GridLayout(3, 2, 10, 10));

        // Componentes
        JLabel lblCorreo = new JLabel("Correo:");
        txtCorreo = new JTextField();

        JLabel lblPassword = new JLabel("Contraseña:");
        txtPassword = new JPasswordField();

        btnLogin = new JButton("Iniciar sesión");

        // Añadir componentes
        add(lblCorreo);
        add(txtCorreo);

        add(lblPassword);
        add(txtPassword);

        add(new JLabel());
        add(btnLogin);

        // Acción botón login
        btnLogin.addActionListener(e -> iniciarSesion());

        // Mostrar ventana
        setVisible(true);
    }

    /**
     * Método que realiza el login.
     */
    private void iniciarSesion() {

        try {

            // Obtener datos introducidos
            String correo = txtCorreo.getText();

            String password = new String(txtPassword.getPassword());

            // Intentar login
            Administrador admin = adminService.login(correo, password);

            if (admin != null) {

                JOptionPane.showMessageDialog(this,
                        "Bienvenido " + admin.getNombre());

                // Cerrar login
                dispose();

                // Abrir ventana principal
                new ProductoFrame(admin);

            } else {

                JOptionPane.showMessageDialog(this,
                        "Correo o contraseña incorrectos",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}