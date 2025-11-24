package com.modafemenina.model.entidades;

public class DetalleFactura {
    private int idDetalle;
    private Factura factura;
    private Producto producto;
    private int cantidad;
    private double precioUnitario;
    private double subtotal;

    // ✅ CONSTRUCTOR VACÍO (sin parámetros)
    public DetalleFactura() {}

    // ✅ CONSTRUCTOR CON PARÁMETROS (pero sin Factura)
    public DetalleFactura(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();
        calcularSubtotal();
    }

    // Getters y Setters
    public int getIdDetalle() { return idDetalle; }
    public void setIdDetalle(int idDetalle) { this.idDetalle = idDetalle; }

    public Factura getFactura() { return factura; }
    public void setFactura(Factura factura) { this.factura = factura; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) {
        this.producto = producto;
        this.precioUnitario = producto.getPrecio();
        calcularSubtotal();
    }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        calcularSubtotal();
    }

    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
        calcularSubtotal();
    }

    public double getSubtotal() {
        calcularSubtotal(); // Asegurar que siempre esté calculado
        return subtotal;
    }

    private void calcularSubtotal() {
        this.subtotal = cantidad * precioUnitario;
    }
}