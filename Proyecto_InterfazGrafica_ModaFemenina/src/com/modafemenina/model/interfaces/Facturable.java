package com.modafemenina.model.interfaces;

public interface Facturable {
    String generarNumeroFactura();
    double calcularSubtotal();
    double calcularIVA();
    double calcularTotal();
    boolean validarFactura();
}