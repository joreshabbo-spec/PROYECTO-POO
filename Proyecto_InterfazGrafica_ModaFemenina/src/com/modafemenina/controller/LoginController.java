package com.modafemenina.controller;

import com.modafemenina.view.main.MainDashboardView;
import javax.swing.*;

public class LoginController {

    // CONSTRUCTOR SIN PARÁMETROS - CORREGIDO
    public LoginController() {
        // Constructor vacío para compatibilidad
    }

    // MÉTODO DE AUTENTICACIÓN
    public boolean autenticarUsuario(String usuario, String password) {
        return "admin".equals(usuario) && "admin".equals(password);
    }

    // MÉTODO PARA INICIAR SESIÓN
    public void iniciarSesion(String usuario, String password) {
        if (autenticarUsuario(usuario, password)) {
            SwingUtilities.invokeLater(() -> {
                new MainDashboardView().setVisible(true);
            });
        } else {
            JOptionPane.showMessageDialog(null,
                    "Usuario o contraseña incorrectos",
                    "Error de autenticación",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}