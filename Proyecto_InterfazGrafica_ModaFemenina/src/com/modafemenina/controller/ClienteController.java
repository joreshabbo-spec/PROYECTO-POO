package com.modafemenina.controller;

import com.modafemenina.dao.ClienteDAO;
import com.modafemenina.model.entidades.Cliente;
import java.util.List;

public class ClienteController {
    private ClienteDAO clienteDAO;

    public ClienteController() {
        this.clienteDAO = new ClienteDAO();
    }

    public boolean crearCliente(String identificacion, String nombres, String apellidos,
                                String email, String telefono, String direccion, String nit) {
        Cliente cliente = new Cliente(identificacion, nombres, apellidos, email, telefono, direccion, nit);
        return clienteDAO.crearCliente(cliente);
    }

    public List<Cliente> obtenerTodosClientes() {
        return clienteDAO.obtenerTodosClientes();
    }

    public Cliente obtenerClientePorId(int id) {
        return clienteDAO.obtenerClientePorId(id);
    }

    public boolean actualizarCliente(int id, String identificacion, String nombres, String apellidos,
                                     String email, String telefono, String direccion, String nit) {
        Cliente cliente = new Cliente(identificacion, nombres, apellidos, email, telefono, direccion, nit);
        cliente.setIdCliente(id);
        return clienteDAO.actualizarCliente(cliente);
    }

    public boolean eliminarCliente(int id) {
        return clienteDAO.eliminarCliente(id);
    }

    public Cliente buscarPorIdentificacion(String identificacion) {
        return clienteDAO.buscarPorIdentificacion(identificacion);
    }
}