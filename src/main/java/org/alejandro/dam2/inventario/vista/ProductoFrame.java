package org.alejandro.dam2.inventario.vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

import org.alejandro.dam2.inventario.modelo.Administrador;
import org.alejandro.dam2.inventario.modelo.Producto;
import org.alejandro.dam2.inventario.service.ProductoService;

/**
 * Ventana principal de productos.
 * Permite gestionar el inventario de la empresa del administrador autenticado.
 */
public class ProductoFrame extends JFrame {

    private Administrador admin;

    private ProductoService productoService;

    private JTable tabla;

    private DefaultTableModel modeloTabla;

    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextField txtStock;
    private JTextField txtCategoria;

    // Campo búsqueda
    private JTextField txtBuscar;

    // Botones
    private JButton btnAgregar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnActualizar;
    private JButton btnBuscar;
    private JButton btnCerrarSesion;

    public ProductoFrame(Administrador admin) {

        this.admin = admin;

        productoService = new ProductoService();

        setTitle("Inventario - " + admin.getNombre());

        setSize(850, 500);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // =====================================================
        // TABLA
        // =====================================================

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Precio");
        modeloTabla.addColumn("Stock");
        modeloTabla.addColumn("Categoría");

        tabla = new JTable(modeloTabla);

        // Evento selección tabla
        tabla.getSelectionModel()
                .addListSelectionListener(
                        e -> cargarProductoSeleccionado());

        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        // =====================================================
        // FORMULARIO
        // =====================================================

        JPanel panelFormulario = new JPanel();

        panelFormulario.setLayout(new GridLayout(5, 2, 5, 5));

        // Nombre
        panelFormulario.add(new JLabel("Nombre"));

        txtNombre = new JTextField();

        panelFormulario.add(txtNombre);

        // Precio
        panelFormulario.add(new JLabel("Precio"));

        txtPrecio = new JTextField();

        panelFormulario.add(txtPrecio);

        // Stock
        panelFormulario.add(new JLabel("Stock"));

        txtStock = new JTextField();

        panelFormulario.add(txtStock);

        // Categoría
        panelFormulario.add(new JLabel("Categoría"));

        txtCategoria = new JTextField();

        panelFormulario.add(txtCategoria);

        // =====================================================
        // BOTONES
        // =====================================================

        btnAgregar = new JButton("Agregar");

        btnModificar = new JButton("Modificar");

        btnEliminar = new JButton("Eliminar");

        btnActualizar = new JButton("Actualizar lista");

        btnBuscar = new JButton("Buscar");

        btnCerrarSesion = new JButton("Cerrar sesión");

        panelFormulario.add(btnAgregar);

        panelFormulario.add(btnModificar);

        panelFormulario.add(btnEliminar);

        add(panelFormulario, BorderLayout.NORTH);

        // =====================================================
        // PANEL INFERIOR
        // =====================================================

        JPanel panelInferior = new JPanel();

        txtBuscar = new JTextField(15);

        panelInferior.add(new JLabel("Buscar"));

        panelInferior.add(txtBuscar);

        panelInferior.add(btnBuscar);

        panelInferior.add(btnActualizar);

        panelInferior.add(btnCerrarSesion);

        add(panelInferior, BorderLayout.SOUTH);

        // =====================================================
        // EVENTOS
        // =====================================================

        btnAgregar.addActionListener(
                e -> agregarProducto());

        btnModificar.addActionListener(
                e -> modificarProducto());

        btnEliminar.addActionListener(
                e -> eliminarProducto());

        btnActualizar.addActionListener(
                e -> cargarProductos());

        btnBuscar.addActionListener(
                e -> buscarProductos());

        btnCerrarSesion.addActionListener(
                e -> cerrarSesion());

        // =====================================================
        // CARGAR PRODUCTOS
        // =====================================================

        cargarProductos();

        setVisible(true);
    }

    /**
     * Carga los productos de la empresa en la tabla.
     */
    private void cargarProductos() {

        try {

            modeloTabla.setRowCount(0);

            List<Producto> productos =
                    productoService.listarProductosEmpresa(
                            admin.getIdEmpresa());

            for (Producto p : productos) {

                modeloTabla.addRow(new Object[]{
                        p.getIdProducto(),
                        p.getNombre(),
                        p.getPrecio(),
                        p.getStock(),
                        p.getCategoria()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Busca productos por nombre.
     */
    private void buscarProductos() {

        try {

            String textoBusqueda =
                    txtBuscar.getText().toLowerCase();

            modeloTabla.setRowCount(0);

            List<Producto> productos =
                    productoService.listarProductosEmpresa(
                            admin.getIdEmpresa());

            for (Producto p : productos) {

                if (p.getNombre()
                        .toLowerCase()
                        .contains(textoBusqueda)) {

                    modeloTabla.addRow(new Object[]{
                            p.getIdProducto(),
                            p.getNombre(),
                            p.getPrecio(),
                            p.getStock(),
                            p.getCategoria()
                    });
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Carga en el formulario los datos del producto seleccionado.
     */
    private void cargarProductoSeleccionado() {

        int fila = tabla.getSelectedRow();

        if (fila != -1) {

            txtNombre.setText(
                    modeloTabla.getValueAt(fila, 1).toString());

            txtPrecio.setText(
                    modeloTabla.getValueAt(fila, 2).toString());

            txtStock.setText(
                    modeloTabla.getValueAt(fila, 3).toString());

            txtCategoria.setText(
                    modeloTabla.getValueAt(fila, 4).toString());
        }
    }

    /**
     * Agrega un producto.
     */
    private void agregarProducto() {

        try {

            validarFormulario();

            String nombre = txtNombre.getText();

            double precio =
                    Double.parseDouble(txtPrecio.getText());

            int stock =
                    Integer.parseInt(txtStock.getText());

            String categoria =
                    txtCategoria.getText();

            Producto producto = new Producto(
                    nombre,
                    precio,
                    stock,
                    categoria,
                    admin.getIdEmpresa()
            );

            productoService.crearProducto(producto);

            JOptionPane.showMessageDialog(
                    this,
                    "Producto agregado correctamente");

            limpiarCampos();

            cargarProductos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Modifica un producto seleccionado.
     */
    private void modificarProducto() {

        try {

            int fila = tabla.getSelectedRow();

            if (fila == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona un producto");

                return;
            }

            validarFormulario();

            int idProducto =
                    (int) modeloTabla.getValueAt(fila, 0);

            String nombre = txtNombre.getText();

            double precio =
                    Double.parseDouble(txtPrecio.getText());

            int stock =
                    Integer.parseInt(txtStock.getText());

            String categoria =
                    txtCategoria.getText();

            Producto producto = new Producto(
                    idProducto,
                    nombre,
                    precio,
                    stock,
                    categoria,
                    admin.getIdEmpresa()
            );

            productoService.actualizarProducto(producto);

            JOptionPane.showMessageDialog(
                    this,
                    "Producto modificado correctamente");

            limpiarCampos();

            cargarProductos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Elimina el producto seleccionado.
     */
    private void eliminarProducto() {

        try {

            int fila = tabla.getSelectedRow();

            if (fila == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona un producto");

                return;
            }

            int confirmacion =
                    JOptionPane.showConfirmDialog(
                            this,
                            "¿Seguro que deseas eliminar este producto?",
                            "Confirmar eliminación",
                            JOptionPane.YES_NO_OPTION
                    );

            if (confirmacion == JOptionPane.YES_OPTION) {

                int idProducto =
                        (int) modeloTabla.getValueAt(fila, 0);

                productoService.eliminarProducto(
                        idProducto,
                        admin.getIdEmpresa()
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Producto eliminado correctamente");

                limpiarCampos();

                cargarProductos();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Limpia los campos del formulario.
     */
    private void limpiarCampos() {

        txtNombre.setText("");

        txtPrecio.setText("");

        txtStock.setText("");

        txtCategoria.setText("");
    }

    /**
     * Valida los datos del formulario.
     */
    private void validarFormulario() {

        // Nombre
        if (txtNombre.getText().isBlank()) {

            throw new IllegalArgumentException(
                    "El nombre no puede estar vacío");
        }

        // Precio
        if (txtPrecio.getText().isBlank()) {

            throw new IllegalArgumentException(
                    "El precio no puede estar vacío");
        }

        // Stock
        if (txtStock.getText().isBlank()) {

            throw new IllegalArgumentException(
                    "El stock no puede estar vacío");
        }

        // Categoría
        if (txtCategoria.getText().isBlank()) {

            throw new IllegalArgumentException(
                    "La categoría no puede estar vacía");
        }

        double precio;

        int stock;

        // Validar precio numérico
        try {

            precio =
                    Double.parseDouble(txtPrecio.getText());

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "El precio debe ser numérico");
        }

        // Validar stock numérico
        try {

            stock =
                    Integer.parseInt(txtStock.getText());

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "El stock debe ser un número entero");
        }

        // Negativos
        if (precio < 0) {

            throw new IllegalArgumentException(
                    "El precio no puede ser negativo");
        }

        if (stock < 0) {

            throw new IllegalArgumentException(
                    "El stock no puede ser negativo");
        }
    }

    /**
     * Cierra sesión y vuelve al login.
     */
    private void cerrarSesion() {

        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas cerrar sesión?",
                "Cerrar sesión",
                JOptionPane.YES_NO_OPTION
        );

        if (opcion == JOptionPane.YES_OPTION) {

            // Cerrar ventana actual
            dispose();

            // Volver al login
            new LoginFrame();
        }
    }
}