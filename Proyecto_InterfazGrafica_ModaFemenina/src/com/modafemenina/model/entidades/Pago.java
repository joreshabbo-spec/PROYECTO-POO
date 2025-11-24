package com.modafemenina.model.entidades;

import com.modafemenina.model.enums.MetodoPago;

import java.time.LocalDate;

public class Pago {
    private int idPago;
    private Factura factura;
    private double monto;
    private LocalDate fecha;
    private MetodoPago metodo;  // Enum (Ítem 9)

    public Pago(int idPago, Factura factura, double monto, MetodoPago metodo) {
        this.idPago = idPago;
        this.factura = factura;
        this.monto = monto;
        this.fecha = LocalDate.now();
        this.metodo = metodo;
    }

    // Getters y setters
    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }
    public Factura getFactura() { return factura; }
    public void setFactura(Factura factura) { this.factura = factura; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public MetodoPago getMetodo() { return metodo; }
    public void setMetodo(MetodoPago metodo) { this.metodo = metodo; }

    @Override
    public String toString() {
        return "Pago #" + idPago + " - " + metodo + " - $" + String.format("%.2f", monto);
    }
}