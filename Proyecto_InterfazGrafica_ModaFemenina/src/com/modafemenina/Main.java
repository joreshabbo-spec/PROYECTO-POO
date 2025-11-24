package com.modafemenina;

import com.modafemenina.view.main.MainDashboardView;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Usar SwingUtilities para thread safety
        SwingUtilities.invokeLater(() -> {
            try {
                // Establecer look and feel del sistema
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Crear y mostrar la ventana principal
            MainDashboardView mainView = new MainDashboardView();
            mainView.setVisible(true);
        });
    }
}