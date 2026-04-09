/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asistencia;

/**
 *
 * @author ESTUDIANTE
 */
import java.sql.Timestamp;

public class Asistencia {

    private int id;
    private int usuarioId;
    private Timestamp fechaHora;

    public Asistencia(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Asistencia() {}

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public Timestamp getFechaHora() { return fechaHora; }
    public void setFechaHora(Timestamp fechaHora) { this.fechaHora = fechaHora; }
}