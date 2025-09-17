package com.recetas.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecetaDAO {
    public void insertarReceta(String nombre, int dificultadId) {
        String sql = "INSERT INTO recetas(nombre, FK_dificultad) VALUES(?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setInt(2, dificultadId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<String[]> listarRecetas() {
        List<String[]> recetas = new ArrayList<>();
        String sql = "SELECT r.id, r.nombre, d.dificultad FROM recetas r " +
                     "JOIN dificultades d ON r.FK_dificultad = d.id";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String[] row = {
                    String.valueOf(rs.getInt("id")),
                    rs.getString("nombre"),
                    rs.getString("dificultad")
                };
                recetas.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return recetas;
    }

    public List<String[]> listarDificultades() {
        List<String[]> difs = new ArrayList<>();
        String sql = "SELECT id, dificultad FROM dificultades";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String[] row = {
                    String.valueOf(rs.getInt("id")),
                    rs.getString("dificultad")
                };
                difs.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return difs;
    }
}
