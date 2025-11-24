package com.modafemenina.model.entidades;

public class Cliente {
    private int idCliente; // CORREGIDO: getIdCliente()
    private String identificacion;
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private String direccion;
    private String nit;

    public Cliente() {}

    public Cliente(String identificacion, String nombres, String apellidos, String email, String telefono, String direccion, String nit) {
        this.identificacion = identificacion;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
        this.nit = nit;
    }

    // Getters y Setters CORREGIDOS
    public int getIdCliente() { return idCliente; } // CORREGIDO
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; } // CORREGIDO

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    @Override
    public String toString() {
        return nombres + " " + apellidos + " - " + identificacion;
    }
}