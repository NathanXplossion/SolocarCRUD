package com.solocar.dao;

import com.solocar.model.Cotizacion;
import com.solocar.util.DatabaseConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CotizacionDAO {

    public boolean insertar(Cotizacion c) {
        String sql = "INSERT INTO cotizaciones (tipo_cliente, documento, nombre, email, telefono, " +
                     "producto, descripcion, fecha_estimada, fecha_creacion) VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, c.getTipoCliente());
            pstmt.setString(2, c.getDocumento());
            pstmt.setString(3, c.getNombre());
            pstmt.setString(4, c.getEmail());
            pstmt.setString(5, c.getTelefono());
            pstmt.setString(6, c.getProducto());
            pstmt.setString(7, c.getDescripcion());
            pstmt.setDate(8, c.getFechaEstimada() != null ? Date.valueOf(c.getFechaEstimada()) : null);
            pstmt.setDate(9, Date.valueOf(c.getFechaCreacion()));

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) c.setId(rs.getInt(1));
                return true;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public List<Cotizacion> listarTodas() {
        List<Cotizacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM cotizaciones ORDER BY fecha_creacion DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cotizacion c = new Cotizacion();
                c.setId(rs.getInt("id"));
                c.setTipoCliente(rs.getString("tipo_cliente"));
                c.setDocumento(rs.getString("documento"));
                c.setNombre(rs.getString("nombre"));
                c.setEmail(rs.getString("email"));
                c.setTelefono(rs.getString("telefono"));
                c.setProducto(rs.getString("producto"));
                c.setDescripcion(rs.getString("descripcion"));
                Date fechaEst = rs.getDate("fecha_estimada");
                if (fechaEst != null) c.setFechaEstimada(fechaEst.toLocalDate());
                c.setFechaCreacion(rs.getDate("fecha_creacion").toLocalDate());
                lista.add(c);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    public Cotizacion buscarPorId(int id) {
        String sql = "SELECT * FROM cotizaciones WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Cotizacion c = new Cotizacion();
                c.setId(rs.getInt("id"));
                c.setTipoCliente(rs.getString("tipo_cliente"));
                c.setDocumento(rs.getString("documento"));
                c.setNombre(rs.getString("nombre"));
                c.setEmail(rs.getString("email"));
                c.setTelefono(rs.getString("telefono"));
                c.setProducto(rs.getString("producto"));
                c.setDescripcion(rs.getString("descripcion"));
                Date fechaEst = rs.getDate("fecha_estimada");
                if (fechaEst != null) c.setFechaEstimada(fechaEst.toLocalDate());
                c.setFechaCreacion(rs.getDate("fecha_creacion").toLocalDate());
                return c;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public boolean actualizar(Cotizacion c) {
        String sql = "UPDATE cotizaciones SET tipo_cliente=?, documento=?, nombre=?, email=?, telefono=?, " +
                     "producto=?, descripcion=?, fecha_estimada=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, c.getTipoCliente());
            pstmt.setString(2, c.getDocumento());
            pstmt.setString(3, c.getNombre());
            pstmt.setString(4, c.getEmail());
            pstmt.setString(5, c.getTelefono());
            pstmt.setString(6, c.getProducto());
            pstmt.setString(7, c.getDescripcion());
            pstmt.setDate(8, c.getFechaEstimada() != null ? Date.valueOf(c.getFechaEstimada()) : null);
            pstmt.setInt(9, c.getId());
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM cotizaciones WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
}