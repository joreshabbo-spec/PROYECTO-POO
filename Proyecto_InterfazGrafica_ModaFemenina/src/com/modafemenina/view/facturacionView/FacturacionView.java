package com.modafemenina.view.facturacion;

import com.modafemenina.controller.FacturaController;
import com.modafemenina.controller.ClienteController;
import com.modafemenina.controller.ProductoController;
import com.modafemenina.model.entidades.*;
import com.modafemenina.model.enums.MetodoPago;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FacturacionView extends JPanel {
    private FacturaController facturaController;
    private ClienteController clienteController;
    private ProductoController productoController;

    private JTable carritoTable;
    private DefaultTableModel carritoModel;
    private JLabel lblTotal;
    private JComboBox<Cliente> cmbClientes;
    private JComboBox<Producto> cmbProductos;
    private JTextField txtCantidad;
    private JComboBox<MetodoPago> cmbMetodoPago;

    private List<DetalleFactura> detallesCarrito;

    public FacturacionView() {
        this.facturaController = new FacturaController();
        this.clienteController = new ClienteController();
        this.productoController = new ProductoController();
        this.detallesCarrito = new ArrayList<>();

        initComponents();
        cargarClientes();
        cargarProductos();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Panel superior - Selección de cliente y método de pago
        add(createTopPanel(), BorderLayout.NORTH);

        // Panel central - Carrito de compras
        add(createCarritoPanel(), BorderLayout.CENTER);

        // Panel inferior - Total y botones
        add(createBottomPanel(), BorderLayout.SOUTH);
    }

    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        topPanel.setBorder(BorderFactory.createTitledBorder("Información de Factura"));

        cmbClientes = new JComboBox<>();
        cmbMetodoPago = new JComboBox<>(MetodoPago.values());

        JButton btnBuscarCliente = new JButton("Buscar Cliente");
        JButton btnNuevoCliente = new JButton("Nuevo Cliente");

        btnBuscarCliente.addActionListener(e -> buscarCliente());
        btnNuevoCliente.addActionListener(e -> crearNuevoCliente());

        topPanel.add(new JLabel("Cliente:"));
        topPanel.add(cmbClientes);
        topPanel.add(new JLabel("Método de Pago:"));
        topPanel.add(cmbMetodoPago);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnBuscarCliente);
        buttonPanel.add(btnNuevoCliente);

        JPanel mainTopPanel = new JPanel(new BorderLayout());
        mainTopPanel.add(topPanel, BorderLayout.CENTER);
        mainTopPanel.add(buttonPanel, BorderLayout.SOUTH);

        return mainTopPanel;
    }

    private JPanel createCarritoPanel() {
        JPanel carritoPanel = new JPanel(new BorderLayout());
        carritoPanel.setBorder(BorderFactory.createTitledBorder("Carrito de Compras"));

        // Panel para agregar productos
        JPanel agregarPanel = new JPanel(new FlowLayout());

        cmbProductos = new JComboBox<>();
        txtCantidad = new JTextField("1", 5);
        JButton btnAgregar = new JButton("➕ Agregar al Carrito");

        btnAgregar.addActionListener(e -> agregarAlCarrito());

        agregarPanel.add(new JLabel("Producto:"));
        agregarPanel.add(cmbProductos);
        agregarPanel.add(new JLabel("Cantidad:"));
        agregarPanel.add(txtCantidad);
        agregarPanel.add(btnAgregar);

        // Tabla del carrito
        String[] columnNames = {"Producto", "Precio Unitario", "Cantidad", "Subtotal"};
        carritoModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        carritoTable = new JTable(carritoModel);
        JScrollPane scrollPane = new JScrollPane(carritoTable);

        // Botones del carrito
        JPanel carritoButtons = new JPanel();
        JButton btnQuitar = new JButton("➖ Quitar Seleccionado");
        JButton btnLimpiar = new JButton("🗑️ Limpiar Carrito");

        btnQuitar.addActionListener(e -> quitarDelCarrito());
        btnLimpiar.addActionListener(e -> limpiarCarrito());

        carritoButtons.add(btnQuitar);
        carritoButtons.add(btnLimpiar);

        carritoPanel.add(agregarPanel, BorderLayout.NORTH);
        carritoPanel.add(scrollPane, BorderLayout.CENTER);
        carritoPanel.add(carritoButtons, BorderLayout.SOUTH);

        return carritoPanel;
    }

    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel(new BorderLayout());

        // Panel de total
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalPanel.add(new JLabel("TOTAL: "));
        lblTotal = new JLabel("$0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));
        lblTotal.setForeground(Color.BLUE);
        totalPanel.add(lblTotal);

        // Botones de acción
        JPanel actionPanel = new JPanel();
        JButton btnGenerarFactura = new JButton("🧾 Generar Factura");
        JButton btnCancelar = new JButton("❌ Cancelar");

        btnGenerarFactura.addActionListener(e -> generarFactura());
        btnCancelar.addActionListener(e -> limpiarCarrito());

        actionPanel.add(btnGenerarFactura);
        actionPanel.add(btnCancelar);

        bottomPanel.add(totalPanel, BorderLayout.NORTH);
        bottomPanel.add(actionPanel, BorderLayout.SOUTH);

        return bottomPanel;
    }

    private void cargarClientes() {
        List<Cliente> clientes = clienteController.obtenerTodosClientes();
        cmbClientes.removeAllItems();
        for (Cliente cliente : clientes) {
            cmbClientes.addItem(cliente);
        }
    }

    private void cargarProductos() {
        List<Producto> productos = productoController.obtenerTodosProductos();
        cmbProductos.removeAllItems();
        for (Producto producto : productos) {
            cmbProductos.addItem(producto);
        }
    }

    private void agregarAlCarrito() {
        Producto producto = (Producto) cmbProductos.getSelectedItem();
        if (producto == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto");
            return;
        }

        try {
            int cantidad = Integer.parseInt(txtCantidad.getText());
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a 0");
                return;
            }

            if (cantidad > producto.getStock()) {
                JOptionPane.showMessageDialog(this,
                        "Stock insuficiente. Stock disponible: " + producto.getStock());
                return;
            }

            // Agregar al carrito
            DetalleFactura detalle = new DetalleFactura();
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setPrecioUnitario(producto.getPrecio());

            detallesCarrito.add(detalle);

            // Agregar a la tabla
            Object[] row = {
                    producto.getNombre(),
                    String.format("$%,.2f", producto.getPrecio()),
                    cantidad,
                    String.format("$%,.2f", detalle.getSubtotal())
            };
            carritoModel.addRow(row);

            actualizarTotal();
            txtCantidad.setText("1");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Cantidad debe ser un número válido");
        }
    }

    private void quitarDelCarrito() {
        int selectedRow = carritoTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un item para quitar");
            return;
        }

        detallesCarrito.remove(selectedRow);
        carritoModel.removeRow(selectedRow);
        actualizarTotal();
    }

    private void limpiarCarrito() {
        detallesCarrito.clear();
        carritoModel.setRowCount(0);
        actualizarTotal();
    }

    private void actualizarTotal() {
        double total = detallesCarrito.stream()
                .mapToDouble(DetalleFactura::getSubtotal)
                .sum();

        lblTotal.setText(String.format("$%,.2f", total));
    }

    private void generarFactura() {
        Cliente cliente = (Cliente) cmbClientes.getSelectedItem();
        MetodoPago metodoPago = (MetodoPago) cmbMetodoPago.getSelectedItem();

        if (cliente == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente");
            return;
        }

        if (detallesCarrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El carrito está vacío");
            return;
        }

        if (metodoPago == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un método de pago");
            return;
        }

        // Crear factura
        Factura factura = new Factura(cliente);
        factura.setMetodoPago(metodoPago);
        factura.setDetalles(detallesCarrito);
        factura.calcularTotal();

        // Confirmar
        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Generar factura por $" + String.format("%,.2f", factura.getTotal()) + "?",
                "Confirmar Factura", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean resultado = facturaController.crearFactura(factura);
            if (resultado) {
                JOptionPane.showMessageDialog(this,
                        "Factura generada exitosamente!\nNúmero: " + factura.getNumeroFactura());
                limpiarCarrito();
            } else {
                JOptionPane.showMessageDialog(this, "Error al generar factura",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void buscarCliente() {
        String identificacion = JOptionPane.showInputDialog(this, "Ingrese identificación del cliente:");
        if (identificacion != null && !identificacion.trim().isEmpty()) {
            Cliente cliente = clienteController.buscarPorIdentificacion(identificacion.trim());
            if (cliente != null) {
                cmbClientes.setSelectedItem(cliente);
            } else {
                JOptionPane.showMessageDialog(this, "Cliente no encontrado");
            }
        }
    }

    private void crearNuevoCliente() {
        // Aquí podrías abrir el formulario de cliente
        JOptionPane.showMessageDialog(this, "Función para crear nuevo cliente - Implementar");
    }
}