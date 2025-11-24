package com.modafemenina.controller;

import com.modafemenina.dao.ProductoDAO;
import com.modafemenina.model.entidades.Categoria;
import com.modafemenina.model.enums.TipoProducto;
import java.util.List;

public class ProductoController {
    private ProductoDAO productoDAO;

    public ProductoController() {
        this.productoDAO = new ProductoDAO();
    }

    public boolean crearProducto(String codigo, String nombre, String descripcion, double precio,
                                 int stock, int stockMinimo, Categoria categoria, TipoProducto tipoProducto) {
        Producto producto = new Producto(codigo, nombre, descripcion, precio, stock, stockMinimo, tipoProducto);
        producto.setCategoria(categoria);
        return productoDAO.crearProducto(producto);
    }

    public List<Producto> obtenerTodosProductos() {
        return productoDAO.obtenerTodosProductos();
    }

    public Producto obtenerProductoPorId(int id) {
        return productoDAO.obtenerProductoPorId(id);
    }

    public boolean actualizarProducto(int id, String codigo, String nombre, String descripcion, double precio,
                                      int stock, int stockMinimo, Categoria categoria, TipoProducto tipoProducto) {
        Producto producto = new Producto(codigo, nombre, descripcion, precio, stock, stockMinimo, tipoProducto);
        producto.setIdProducto(id);
        producto.setCategoria(categoria);
        return productoDAO.actualizarProducto(producto);
    }

    public boolean eliminarProducto(int id) {
        return productoDAO.eliminarProducto(id);
    }

    public List<Producto> buscarProductosPorNombre(String nombre) {
        return productoDAO.buscarPorNombre(nombre);
    }

    public List<Producto> obtenerProductosStockBajo() {
        return productoDAO.obtenerProductosStockBajo();
    }

    public boolean actualizarStock(int idProducto, int nuevoStock) {
        return productoDAO.actualizarStock(idProducto, nuevoStock);
    }
}