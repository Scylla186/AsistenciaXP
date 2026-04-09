/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.asistencia;

/**
 *
 * @author ESTUDIANTE
 */
import java.util.List;
import java.util.Scanner;

public class AsistenciaXP {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        AsistenciaDAO asistenciaDAO = new AsistenciaDAO();

        int opcion;

        do {
            System.out.println("\n--- CONTROL DE ASISTENCIA ---");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Registrar asistencia");
            System.out.println("3. Ver asistencias");
            System.out.println("0. Salir");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    sc.nextLine();
                    System.out.print("Cedula: ");
                    String cedula = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    usuarioDAO.agregarUsuario(new Usuario(cedula, nombre));
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Cedula: ");
                    String ced = sc.nextLine();

                    int id = usuarioDAO.obtenerIdPorCedula(ced);

                    if (id != -1) {
                        asistenciaDAO.registrarAsistencia(id);
                        System.out.println("Asistencia registrada");
                    } else {
                        System.out.println("Usuario no existe");
                    }
                    break;

                case 3:
                    List<String> lista = asistenciaDAO.listarAsistencias();
                    lista.forEach(System.out::println);
                    break;
            }

        } while (opcion != 0);

        sc.close();
    }
}
