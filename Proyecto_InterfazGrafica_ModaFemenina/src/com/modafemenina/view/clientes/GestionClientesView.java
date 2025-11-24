package com.modafemenina.view.clientes;

import com.modafemenina.controller.ClienteController;
import com.modafemenina.model.entidades.Cliente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class GestionClientesView extends JPanel {
    private ClienteController clienteController;
    private JTable clientesTable;
    private DefaultTableModel tableModel;
    private JTextField txtBuscar;

    public GestionClientesView() {
        this.clienteController = new ClienteController();
        initComponents();
        cargarClientes();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Panel superior con botones
        add(createTopPanel(), BorderLayout.NORTH);

        // Tabla de clientes
        add(createTablePanel(), BorderLayout.CENTER);
    }

    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnAgregar = new JButton("➕ Agregar Cliente");
        JButton btnEditar = new JButton("✏️ Editar");
        JButton btnEliminar = new JButton("🗑️ Eliminar");
        JButton btnActualizar = new JButton("🔄 Actualizar");

        txtBuscar = new JTextField(20);
        JButton btnBuscar = new JButton("🔍 Buscar");

        // Acciones de los botones
        btnAgregar.addActionListener(e -> abrirFormularioCliente(null));
        btnEditar.addActionListener(e -> editarCliente());
        btnEliminar.addActionListener(e -> eliminarCliente());
        btnActualizar.addActionListener(e -> cargarClientes());
        btnBuscar.addActionListener(e -> buscarClientes());

        topPanel.add(btnAgregar);
        topPanel.add(btnEditar);
        topPanel.add(btnEliminar);
        topPanel.add(btnActualizar);
        topPanel.add(new JLabel("Buscar:"));
        topPanel.add(txtBuscar);
        topPanel.add(btnBuscar);

        return topPanel;
    }

    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());

        // Modelo de la tabla
        String[] columnNames = {"ID", "Identificación", "Nombres", "Apellidos", "Email", "Teléfono", "Dirección", "NIT"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer la tabla no editable
            }
        };

        clientesTable = new JTable(tableModel);
        clientesTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(clientesTable);

        tablePanel.add(scrollPane, BorderLayout.CENTER);
        return tablePanel;
    }

    private void cargarClientes() {
        // Limpiar tabla
        tableModel.setRowCount(0);

        // Obtener clientes del controlador
        List<Cliente> clientes = clienteController.obtenerTodosClientes();

        // Llenar tabla
        for (Cliente cliente : clientes) {
            Object[] row = {
                    cliente.getIdCliente(),
                    cliente.getIdentificacion(),
                    cliente.getNombres(),
                    cliente.getApellidos(),
                    cliente.getEmail(),
                    cliente.getTelefono(),
                    cliente.getDireccion(),
                    cliente.getNit()
            };
            tableModel.addRow(row);
        }
    }

    private void buscarClientes() {
        String textoBusqueda = txtBuscar.getText().trim();
        if (textoBusqueda.isEmpty()) {
            cargarClientes();
            return;
        }

        // Limpiar tabla
        tableModel.setRowCount(0);

        // Buscar por identificación
        Cliente cliente = clienteController.buscarPorIdentificacion(textoBusqueda);
        if (cliente != null) {
            Object[] row = {
                    cliente.getIdCliente(),
                    cliente.getIdentificacion(),
                    cliente.getNombres(),
                    cliente.getApellidos(),
                    cliente.getEmail(),
                    cliente.getTelefono(),
                    cliente.getDireccion(),
                    cliente.getNit()
            };
            tableModel.addRow(row);
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró cliente con esa identificación",
                    "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void abrirFormularioCliente(Cliente cliente) {
        // Crear diálogo de formulario
        JDialog dialog = new JDialog();
        dialog.setTitle(cliente == null ? "Agregar Cliente" : "Editar Cliente");
        dialog.setModal(true);
        dialog.setLayout(new BorderLayout());

        // Aquí irían los campos del formulario...
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));

        JTextField txtIdentificacion = new JTextField();
        JTextField txtNombres = new JTextField();
        JTextField txtApellidos = new JTextField();
        JTextField txtEmail = new JTextField();
        JTextField txtTelefono = new JTextField();
        JTextField txtDireccion = new JTextField();
        JTextField txtNit = new JTextField();

        // Si estamos editando, llenar los campos
        if (cliente != null) {
            txtIdentificacion.setText(cliente.getIdentificacion());
            txtNombres.setText(cliente.getNombres());
            txtApellidos.setText(cliente.getApellidos());
            txtEmail.setText(cliente.getEmail());
            txtTelefono.setText(cliente.getTelefono());
            txtDireccion.setText(cliente.getDireccion());
            txtNit.setText(cliente.getNit());
        }

        formPanel.add(new JLabel("Identificación:"));
        formPanel.add(txtIdentificacion);
        formPanel.add(new JLabel("Nombres:"));
        formPanel.add(txtNombres);
        formPanel.add(new JLabel("Apellidos:"));
        formPanel.add(txtApellidos);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(txtEmail);
        formPanel.add(new JLabel("Teléfono:"));
        formPanel.add(txtTelefono);
        formPanel.add(new JLabel("Dirección:"));
        formPanel.add(txtDireccion);
        formPanel.add(new JLabel("NIT:"));
        formPanel.add(txtNit);

        // Botones
        JPanel buttonPanel = new JPanel();
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(e -> {
            // Validar y guardar cliente
            if (validarFormulario(txtIdentificacion, txtNombres, txtApellidos)) {
                boolean resultado;
                if (cliente == null) {
                    resultado = clienteController.crearCliente(
                            txtIdentificacion.getText(),
                            txtNombres.getText(),
                            txtApellidos.getText(),
                            txtEmail.getText(),
                            txtTelefono.getText(),
                            txtDireccion.getText(),
                            txtNit.getText()
                    );
                } else {
                    resultado = clienteController.actualizarCliente(
                            cliente.getIdCliente(),
                            txtIdentificacion.getText(),
                            txtNombres.getText(),
                            txtApellidos.getText(),
                            txtEmail.getText(),
                            txtTelefono.getText(),
                            txtDireccion.getText(),
                            txtNit.getText()
                    );
                }

                if (resultado) {
                    JOptionPane.showMessageDialog(dialog, "Cliente guardado exitosamente");
                    dialog.dispose();
                    cargarClientes();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Error al guardar cliente",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCancelar.addActionListener(e -> dialog.dispose());

        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);

        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private boolean validarFormulario(JTextField identificacion, JTextField nombres, JTextField apellidos) {
        if (identificacion.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La identificación es obligatoria");
            return false;
        }
        if (nombres.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Los nombres son obligatorios");
            return false;
        }
        if (apellidos.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Los apellidos son obligatorios");
            return false;
        }
        return true;
    }

    private void editarCliente() {
        int selectedRow = clientesTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Por favor seleccione un cliente para editar");
            return;
        }

        int idCliente = (int) tableModel.getValueAt(selectedRow, 0);
        Cliente cliente = clienteController.obtenerClientePorId(idCliente);

        if (cliente != null) {
            abrirFormularioCliente(cliente);
        }
    }

    private void eliminarCliente() {
        int selectedRow = clientesTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Por favor seleccione un cliente para eliminar");
            return;
        }

        int idCliente = (int) tableModel.getValueAt(selectedRow, 0);
        String nombreCliente = (String) tableModel.getValueAt(selectedRow, 2) + " " +
                (String) tableModel.getValueAt(selectedRow, 3);

        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar al cliente: " + nombreCliente + "?",
                "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean resultado = clienteController.eliminarCliente(idCliente);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Cliente eliminado exitosamente");
                cargarClientes();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar cliente",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}