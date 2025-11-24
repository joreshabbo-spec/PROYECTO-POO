package com.modafemenina.dao;

import com.modafemenina.model.entidades.Factura;
import com.modafemenina.model.entidades.Cliente;
import com.modafemenina.model.entidades.DetalleFactura;
import com.modafemenina.model.enums.EstadoFactura;
import com.modafemenina.model.enums.MetodoPago;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FacturaDAO {

    // CREATE (Factura con detalles)
    public boolean crearFactura(Factura factura) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            // 1. Insertar factura
            String sqlFactura = "INSERT INTO facturas (numero_factura, id_cliente, fecha, total, estado, metodo_pago) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmtFactura = conn.prepareStatement(sqlFactura, Statement.RETURN_GENERATED_KEYS);

            stmtFactura.setString(1, factura.getNumeroFactura());
            stmtFactura.setInt(2, factura.getCliente().getIdCliente()); // CORREGIDO
            stmtFactura.setTimestamp(3, Timestamp.valueOf(factura.getFechaEmision())); // CORREGIDO
            stmtFactura.setDouble(4, factura.getTotal());
            stmtFactura.setString(5, factura.getEstado().name());
            stmtFactura.setString(6, factura.getMetodoPago().name()); // CORREGIDO

            stmtFactura.executeUpdate();

            // Obtener ID de la factura insertada
            ResultSet rs = stmtFactura.getGeneratedKeys();
            int idFactura = 0;
            if (rs.next()) {
                idFactura = rs.getInt(1);
                factura.setIdFactura(idFactura);
            }

            // 2. Insertar detalles de factura
            String sqlDetalle = "INSERT INTO detalles_factura (id_factura, id_producto, cantidad, subtotal) VALUES (?, ?, ?, ?)";
            PreparedStatement stmtDetalle = conn.prepareStatement(sqlDetalle);

            for (DetalleFactura detalle : factura.getDetalles()) {
                stmtDetalle.setInt(1, idFactura);
                stmtDetalle.setInt(2, detalle.getProducto().getIdProducto());
                stmtDetalle.setInt(3, detalle.getCantidad());
                stmtDetalle.setDouble(4, detalle.getSubtotal());
                stmtDetalle.addBatch();

                // 3. Actualizar stock del producto
                actualizarStockProducto(conn, detalle.getProducto().getIdProducto(), detalle.getCantidad());
            }

            stmtDetalle.executeBatch();
            conn.commit();
            return true;

        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                System.err.println("Error al hacer rollback: " + ex.getMessage());
            }
            System.err.println("Error al crear factura: " + e.getMessage());
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                System.err.println("Error cerrando conexión: " + e.getMessage());
            }
        }
    }

    private void actualizarStockProducto(Connection conn, int idProducto, int cantidadVendida) throws SQLException {
        String sql = "UPDATE productos SET stock = stock - ? WHERE id_producto = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, cantidadVendida);
        stmt.setInt(2, idProducto);
        stmt.executeUpdate();
    }

    // READ (Todas las facturas)
    public List<Factura> obtenerTodasFacturas() {
        List<Factura> facturas = new ArrayList<>();
        String sql = "SELECT f.*, c.nombres, c.apellidos, c.identificacion " +
                "FROM facturas f " +
                "JOIN clientes c ON f.id_cliente = c.id_cliente " +
                "ORDER BY f.fecha DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Factura factura = mapearFactura(rs);
                facturas.add(factura);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener facturas: " + e.getMessage());
        }
        return facturas;
    }

    // READ (Factura por ID)
    public Factura obtenerFacturaPorId(int idFactura) {
        String sql = "SELECT f.*, c.nombres, c.apellidos, c.identificacion " +
                "FROM facturas f " +
                "JOIN clientes c ON f.id_cliente = c.id_cliente " +
                "WHERE f.id_factura = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idFactura);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Factura factura = mapearFactura(rs);

                // Cargar detalles de la factura
                factura.setDetalles(obtenerDetallesFactura(conn, idFactura));
                return factura;
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener factura: " + e.getMessage());
        }
        return null;
    }

    // UPDATE (Estado de factura)
    public boolean actualizarEstadoFactura(int idFactura, EstadoFactura estado) {
        String sql = "UPDATE facturas SET estado = ? WHERE id_factura = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estado.name());
            stmt.setInt(2, idFactura);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar estado de factura: " + e.getMessage());
            return false;
        }
    }

    // DELETE (Anular factura)
    public boolean anularFactura(int idFactura) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            // 1. Restaurar stock de productos
            restaurarStockProductos(conn, idFactura);

            // 2. Anular factura
            String sql = "UPDATE facturas SET estado = 'ANULADA' WHERE id_factura = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idFactura);
            boolean resultado = stmt.executeUpdate() > 0;

            conn.commit();
            return resultado;

        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                System.err.println("Error al hacer rollback: " + ex.getMessage());
            }
            System.err.println("Error al anular factura: " + e.getMessage());
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                System.err.println("Error cerrando conexión: " + e.getMessage());
            }
        }
    }

    private void restaurarStockProductos(Connection conn, int idFactura) throws SQLException {
        String sql = "UPDATE productos p SET stock = stock + df.cantidad " +
                "FROM detalles_factura df " +
                "WHERE p.id_producto = df.id_producto AND df.id_factura = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, idFactura);
        stmt.executeUpdate();
    }

    private List<DetalleFactura> obtenerDetallesFactura(Connection conn, int idFactura) throws SQLException {
        List<DetalleFactura> detalles = new ArrayList<>();
        String sql = "SELECT df.*, p.nombre as producto_nombre, p.precio " +
                "FROM detalles_factura df " +
                "JOIN productos p ON df.id_producto = p.id_producto " +
                "WHERE df.id_factura = ?";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, idFactura);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            DetalleFactura detalle = new DetalleFactura();
            detalle.setIdDetalle(rs.getInt("id_detalle"));
            detalle.setCantidad(rs.getInt("cantidad"));
            detalle.setSubtotal(rs.getDouble("subtotal"));

            Producto producto = new Producto();
            producto.setIdProducto(rs.getInt("id_producto"));
            producto.setNombre(rs.getString("producto_nombre"));
            producto.setPrecio(rs.getDouble("precio"));
            detalle.setProducto(producto);

            detalles.add(detalle);
        }
        return detalles;
    }

    private Factura mapearFactura(ResultSet rs) throws SQLException {
        Factura factura = new Factura();
        factura.setIdFactura(rs.getInt("id_factura"));
        factura.setNumeroFactura(rs.getString("numero_factura"));
        factura.setFechaEmision(rs.getTimestamp("fecha").toLocalDateTime()); // CORREGIDO
        factura.setTotal(rs.getDouble("total"));
        factura.setEstado(EstadoFactura.valueOf(rs.getString("estado")));
        factura.setMetodoPago(MetodoPago.valueOf(rs.getString("metodo_pago"))); // CORREGIDO

        Cliente cliente = new Cliente();
        cliente.setIdCliente(rs.getInt("id_cliente")); // CORREGIDO
        cliente.setNombres(rs.getString("nombres")); // CORREGIDO
        cliente.setApellidos(rs.getString("apellidos")); // CORREGIDO
        cliente.setIdentificacion(rs.getString("identificacion")); // CORREGIDO
        factura.setCliente(cliente);

        return factura;
    }
}