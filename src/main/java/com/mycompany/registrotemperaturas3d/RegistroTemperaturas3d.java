/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrotemperaturas3d;

/**
 *
 * @author Pablo Alexander
 */
public class RegistroTemperaturas3d {

    public static void main(String[] args) {
        String[] ciudades = {"Loja", "Cuenca"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        String[] semanas = {"Semana 1", "Semana 2"};
        double[][][] temperaturas = {
            {   // Loja
                {14, 12}, // Lunes
                {16, 17}, // Martes
                {15, 13}, // Miércoles
                {17, 19}, // Jueves
                {16, 18}, // Viernes
                {19, 20}, // Sábado
                {15, 17}  // Domingo
            },
            {   //Cuenca
                {10, 9}, // Lunes
                {12, 14}, // Martes
                {11, 13}, // Miércoles
                {14, 16}, // Jueves
                {17, 15}, // Viernes
                {18, 16}, // Sábado
                {11, 14}  // Domingo
            }
        };
        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("Temperatura promedio en la ciudad de " + ciudades[i] + ":");
            for (int j = 0; j < semanas.length; j++) {
                double suma = 0;
                for (int k = 0; k < dias.length; k++) {
                    suma += temperaturas[i][k][j];
                }
                double promedio = suma / dias.length;

                System.out.printf("  %s: %.2f°C%n", semanas[j], promedio);
            }
            System.out.println();
        }
    }
}