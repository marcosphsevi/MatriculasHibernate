package me.accesodatos.hibernate.matriculacion;

import me.accesodatos.hibernate.modelo.Alumno;
import me.accesodatos.hibernate.modelo.Modulo;

public class SimulacionMatriculacion {

    private static final int MAX_MATRICULAS = 5;   
    private static final String[][] DATOS_SIMULACION = {
        {"carlos.mendoza@example.com", "0486"},
        {"carlos.mendoza@example.com", "0488"},
        {"javier.romero@example.com", "0483"},
        {"marta.navarro@example.com", "0484"},
        {"pablo.ortega@example.com", "0485"}
    };

    public static void simulacionMatriculacion(String nombre_pu) {

        MatriculacionServicio ms = new MatriculacionServicio(nombre_pu);
        System.out.println("\n--- Resultado de la simulación ---");
        for (String[] dato : DATOS_SIMULACION) {
            if (ms.contarMatriculas() >= MAX_MATRICULAS) {
                System.out.println("Alcanzado el máximo de " + MAX_MATRICULAS + " matrículas.");
                break;
            }
            if (ms.moduloYaMatriculado(dato[1])) {
                System.out.println("El módulo " + dato[1] + " ya está matriculado.");
                continue;
            }

            Alumno alumno = ms.buscarAlumnoPorCorreo(dato[0]);
            Modulo modulo = ms.buscarModuloPorCodigo(dato[1]);

            if (alumno == null || modulo == null) {
                System.out.println("No se encuentra el alumno o el módulo: " + dato[0] + " / " + dato[1]);
                continue;
            }

            ms.matriculacion(modulo, alumno);
            System.out.printf("%s%n\tMódulo: %s%n", alumno, modulo);
        }
    }
}

