package com.modafemenina.model.entidades;

public class Usuario extends Persona {
    private String usuario;
    private String clave;
    private String preguntaSeguridad;
    private String respuestaSeguridad;

    public Usuario(int id, String nombre, String apellido, String email, String telefono,
                   String usuario, String clave, String pregunta, String respuesta) {
        super(id, nombre, apellido, email, telefono);
        this.usuario = usuario;
        this.clave = clave;
        this.preguntaSeguridad = pregunta;
        this.respuestaSeguridad = respuesta;
    }

    // Getters y setters
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }
    public String getPreguntaSeguridad() { return preguntaSeguridad; }
    public void setPreguntaSeguridad(String preguntaSeguridad) { this.preguntaSeguridad = preguntaSeguridad; }
    public String getRespuestaSeguridad() { return respuestaSeguridad; }
    public void setRespuestaSeguridad(String respuestaSeguridad) { this.respuestaSeguridad = respuestaSeguridad; }
}