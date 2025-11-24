package com.modafemenina.view.auth;

import com.modafemenina.controller.RecuperarController;

import javax.swing.*;
import java.awt.*;

public class RecuperarView {
    private RecuperarController controlador;
    private JFrame frame;
    private JTextField campoUsuario;
    private JTextField campoRespuesta;
    private JTextField campoCorreo;

    public RecuperarView() {
        controlador = new RecuperarController(this);
        crearVentana();
    }

    private void crearVentana() {
        frame = new JFrame("Recuperar Contraseña - Moda Femenina");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(new Color(255, 248, 220));

        JLabel lblTitulo = new JLabel("Recuperar Acceso", SwingConstants.CENTER);
        lblTitulo.setBounds(100, 20, 200, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(139, 69, 19));
        frame.add(lblTitulo);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(50, 70, 100, 25);
        frame.add(lblUsuario);

        campoUsuario = new JTextField();
        campoUsuario.setBounds(150, 70, 150, 25);
        frame.add(campoUsuario);

        JLabel lblPregunta = new JLabel("Respuesta de seguridad:");
        lblPregunta.setBounds(50, 110, 150, 25);
        frame.add(lblPregunta);

        campoRespuesta = new JTextField();
        campoRespuesta.setBounds(200, 110, 100, 25);
        frame.add(campoRespuesta);

        JLabel lblCorreo = new JLabel("Correo registrado:");
        lblCorreo.setBounds(50, 150, 150, 25);
        frame.add(lblCorreo);

        campoCorreo = new JTextField();
        campoCorreo.setBounds(200, 150, 100, 25);
        frame.add(campoCorreo);

        JButton btnRecuperar = new JButton("Recuperar");
        btnRecuperar.setBounds(150, 200, 100, 30);
        btnRecuperar.addActionListener(e -> controlador.recuperar());
        frame.add(btnRecuperar);

        frame.setVisible(true);
    }

    public String getUsuario() { return campoUsuario.getText(); }
    public String getRespuesta() { return campoRespuesta.getText(); }
    public String getCorreo() { return campoCorreo.getText(); }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(frame, mensaje);
    }

    public void cerrar() { frame.dispose(); }
}