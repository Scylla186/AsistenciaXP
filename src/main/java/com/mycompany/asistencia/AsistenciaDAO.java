/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asistencia;

/**
 *
 * @author ESTUDIANTE
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AsistenciaDAO {

    public boolean registrarAsistencia(int usuarioId) {
        String sql = "INSERT INTO asistencia(usuario_id) VALUES (?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, usuarioId);
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error asistencia: " + e.getMessage());
            return false;
        }
    }

    public List<String> listarAsistencias() {
        List<String> lista = new ArrayList<>();

        String sql = """
            SELECT u.nombre, u.cedula, a.fecha_hora
            FROM asistencia a
            JOIN usuario u ON a.usuario_id = u.id
            ORDER BY a.fecha_hora DESC
        """;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(
                    rs.getString("nombre") + " | " +
                    rs.getString("cedula") + " | " +
                    rs.getTimestamp("fecha_hora")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error listado: " + e.getMessage());
        }

        return lista;
    }
}