package com.modafemenina.controller;

import com.modafemenina.model.entidades.Usuario;
import com.modafemenina.view.auth.LoginView;
import com.modafemenina.view.auth.RecuperarView;

public class RecuperarController {
    private RecuperarView vista;
    private Usuario usuarioValido;

    public RecuperarController(RecuperarView vista) {
        this.vista = vista;
        this.usuarioValido = new Usuario(1, "Admin", "Sistema", "admin@com.modafemenina.com", "3000000000", "admin", "1234", "¿Tu color favorito?", "rosado");
    }

    public void recuperar() {
        String usuario = vista.getUsuario();
        String respuesta = vista.getRespuesta();
        String correo = vista.getCorreo();

        if (usuarioValido.getUsuario().equals(usuario) &&
                usuarioValido.getRespuestaSeguridad().equalsIgnoreCase(respuesta) &&
                usuarioValido.getEmail().equalsIgnoreCase(correo)) {
            vista.mostrarMensaje("¡Contraseña recuperada! Es: " + usuarioValido.getClave());
            vista.cerrar();
            new LoginView();
        } else {
            vista.mostrarMensaje("Datos incorrectos. Intenta nuevamente.");
        }
    }
}