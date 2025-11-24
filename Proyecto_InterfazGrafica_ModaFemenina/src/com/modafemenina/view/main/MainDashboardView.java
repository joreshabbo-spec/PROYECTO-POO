package com.modafemenina.view.main;

import com.modafemenina.view.clientes.GestionClientesView;
import com.modafemenina.view.inventario.GestionProductosView;
import com.modafemenina.view.facturacion.FacturacionView;
import com.modafemenina.view.reportes.ReportesView;
import javax.swing.*;
import java.awt.*;

public class MainDashboardView extends JFrame {
    private JTabbedPane tabbedPane;

    public MainDashboardView() {
        initComponents();
        setupFrame();
    }

    private void initComponents() {
        setTitle("Sistema de Facturación - Moda Femenina");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(1200, 700));

        // Crear el panel de pestañas
        tabbedPane = new JTabbedPane();

        // Agregar las diferentes vistas como pestañas
        tabbedPane.addTab("🏠 Dashboard", new DashboardPanel());
        tabbedPane.addTab("👥 Clientes", new GestionClientesView());
        tabbedPane.addTab("📦 Productos", new GestionProductosView());
        tabbedPane.addTab("🧾 Facturación", new FacturacionView());
        tabbedPane.addTab("📊 Reportes", new ReportesView());

        add(tabbedPane);
        pack();
        setLocationRelativeTo(null); // Centrar en la pantalla
    }

    private void setupFrame() {
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/icon.png"));
        if (icon.getImage() != null) {
            setIconImage(icon.getImage());
        }
    }

    // Panel del Dashboard
    private class DashboardPanel extends JPanel {
        public DashboardPanel() {
            setLayout(new BorderLayout());

            // Panel de bienvenida
            JPanel welcomePanel = new JPanel();
            welcomePanel.setLayout(new BorderLayout());
            welcomePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            welcomePanel.setBackground(new Color(240, 240, 240));

            JLabel welcomeLabel = new JLabel("Bienvenido al Sistema de Facturación", JLabel.CENTER);
            welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
            welcomeLabel.setForeground(new Color(70, 130, 180));

            JLabel subLabel = new JLabel("Moda Femenina - Gestión Integral", JLabel.CENTER);
            subLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            subLabel.setForeground(Color.DARK_GRAY);

            welcomePanel.add(welcomeLabel, BorderLayout.NORTH);
            welcomePanel.add(subLabel, BorderLayout.CENTER);

            add(welcomePanel, BorderLayout.NORTH);

            // Panel de estadísticas rápidas
            add(createStatsPanel(), BorderLayout.CENTER);
        }

        private JPanel createStatsPanel() {
            JPanel statsPanel = new JPanel(new GridLayout(2, 2, 10, 10));
            statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // Aquí puedes agregar estadísticas reales de la base de datos
            statsPanel.add(createStatCard("Total Clientes", "150", Color.BLUE));
            statsPanel.add(createStatCard("Productos en Stock", "45", Color.GREEN));
            statsPanel.add(createStatCard("Ventas del Mes", "12", Color.ORANGE));
            statsPanel.add(createStatCard("Stock Bajo", "3", Color.RED));

            return statsPanel;
        }

        private JPanel createStatCard(String title, String value, Color color) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(color, 2),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
            card.setBackground(Color.WHITE);

            JLabel titleLabel = new JLabel(title, JLabel.CENTER);
            titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

            JLabel valueLabel = new JLabel(value, JLabel.CENTER);
            valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
            valueLabel.setForeground(color);

            card.add(titleLabel, BorderLayout.NORTH);
            card.add(valueLabel, BorderLayout.CENTER);

            return card;
        }
    }
}