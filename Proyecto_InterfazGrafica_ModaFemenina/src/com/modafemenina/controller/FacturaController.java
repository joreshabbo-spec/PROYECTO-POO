package com.modafemenina.controller;

import com.modafemenina.dao.FacturaDAO;
import com.modafemenina.model.entidades.Factura;
import com.modafemenina.model.entidades.Cliente;
import com.modafemenina.model.entidades.Producto;
import com.modafemenina.model.entidades.DetalleFactura;
import com.modafemenina.model.enums.EstadoFactura;
import com.modafemenina.model.enums.MetodoPago;
import java.util.List;
import java.util.ArrayList;

public class FacturaController {
    private final FacturaDAO facturaDAO;

    public FacturaController() {
        this.facturaDAO = new FacturaDAO();
    }

    public boolean crearFactura(Factura factura) {
        return facturaDAO.crearFactura(factura);
    }

    public List<Factura> obtenerTodasFacturas() {
        return facturaDAO.obtenerTodasFacturas();
    }

    public Factura obtenerFacturaPorId(int id) {
        return facturaDAO.obtenerFacturaPorId(id);
    }

    public boolean anularFactura(int idFactura) {
        return facturaDAO.anularFactura(idFactura);
    }

    public boolean actualizarEstadoFactura(int idFactura, EstadoFactura estado) {
        return facturaDAO.actualizarEstadoFactura(idFactura, estado);
    }

    // Método para crear una factura completa
    public Factura crearFacturaCompleta(Cliente cliente, List<Producto> productos,
                                        List<Integer> cantidades, MetodoPago metodoPago) {
        Factura factura = new Factura(cliente);
        factura.setMetodoPago(metodoPago);

        // Agregar productos al detalle
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            int cantidad = cantidades.get(i);

            // Crear detalle de factura
            DetalleFactura detalle = new DetalleFactura();
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setPrecioUnitario(producto.getPrecio());

            factura.getDetalles().add(detalle);
        }

        // Calcular totales
        factura.calcularTotal();

        return factura;
    }
}