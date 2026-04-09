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

public class UsuarioDAO {

    public boolean agregarUsuario(Usuario u) {
        String sql = "INSERT INTO usuario(cedula, nombre) VALUES (?, ?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, u.getCedula());
            stmt.setString(2, u.getNombre());

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error usuario: " + e.getMessage());
            return false;
        }
    }

    public int obtenerIdPorCedula(String cedula) {
        String sql = "SELECT id FROM usuario WHERE cedula = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cedula);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (SQLException e) {
            System.out.println("Error buscar usuario: " + e.getMessage());
        }

        return -1;
    }
}