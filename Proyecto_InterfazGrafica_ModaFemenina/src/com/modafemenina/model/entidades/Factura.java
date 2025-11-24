package com.modafemenina.model.entidades;

import com.modafemenina.model.enums.EstadoFactura;
import com.modafemenina.model.enums.MetodoPago;
import com.modafemenina.model.interfaces.Facturable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Factura implements Facturable {
    private int idFactura;
    private String numeroFactura;
    private Cliente cliente;
    private LocalDateTime fechaEmision;
    private double subtotal;
    private double iva;
    private double total;
    private EstadoFactura estado;
    private MetodoPago metodoPago;
    private List<DetalleFactura> detalles;

    public Factura() {
        this.detalles = new ArrayList<>();
        this.fechaEmision = LocalDateTime.now();
        this.estado = EstadoFactura.PENDIENTE;
    }

    public Factura(Cliente cliente) {
        this();
        this.cliente = cliente;
        this.numeroFactura = generarNumeroFactura();
    }

    // ✅ IMPLEMENTACIÓN CORRECTA de la interfaz
    @Override
    public String generarNumeroFactura() {
        return "FAC-" + System.currentTimeMillis() + "-" + (int)(Math.random() * 1000);
    }

    @Override
    public double calcularSubtotal() {
        return detalles.stream()
                .mapToDouble(DetalleFactura::getSubtotal)
                .sum();
    }

    @Override
    public double calcularIVA() {
        return calcularSubtotal() * 0.19; // 19% IVA Colombia
    }

    @Override
    public double calcularTotal() {
        this.subtotal = calcularSubtotal();
        this.iva = calcularIVA();
        this.total = subtotal + iva;
        return total;
    }

    @Override
    public boolean validarFactura() {
        return cliente != null &&
                !detalles.isEmpty() &&
                total > 0 &&
                estado != EstadoFactura.ANULADA;
    }


    public void agregarDetalle(Producto producto, int cantidad) {
        // Crear detalle sin pasar la factura en el constructor
        DetalleFactura detalle = new DetalleFactura();
        detalle.setProducto(producto);
        detalle.setCantidad(cantidad);
        detalle.setPrecioUnitario(producto.getPrecio());
        detalles.add(detalle);

        calcularTotal(); // Recalcular total automáticamente
    }

    // Getters y Setters
    public int getIdFactura() { return idFactura; }
    public void setIdFactura(int idFactura) { this.idFactura = idFactura; }

    public String getNumeroFactura() { return numeroFactura; }
    public void setNumeroFactura(String numeroFactura) { this.numeroFactura = numeroFactura; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public LocalDateTime getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDateTime fechaEmision) { this.fechaEmision = fechaEmision; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public double getIva() { return iva; }
    public void setIva(double iva) { this.iva = iva; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public EstadoFactura getEstado() { return estado; }
    public void setEstado(EstadoFactura estado) { this.estado = estado; }

    public MetodoPago getMetodoPago() { return metodoPago; }
    public void setMetodoPago(MetodoPago metodoPago) { this.metodoPago = metodoPago; }

    public List<DetalleFactura> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleFactura> detalles) { this.detalles = detalles; }
}