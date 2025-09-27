/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Calificaciones;

import java.util.Scanner;

/**
 *
 * @author Emir Alvarado
 */
public class Ej6Calificaciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de notas: ");
        int num = entrada.nextInt();
        // Validación de entrada
        if (!entrada.hasNextInt()) {
            System.out.println("Debe ingresar un número entero.");
            return; // Termina el programa si la entrada no es válida
        }
        if (num <= 0) {
            System.out.println("Debe ingresar un número mayor que cero.");
        } else {
            double suma = 0;
            double notaMayor = Double.MIN_VALUE; // Inicializa con el menor valor posible
            double notaMenor = Double.MAX_VALUE; // Inicializa con el mayor valor posible

            for (int i = 1; i <= num; i++) {
                System.out.print("Ingrese la nota " + i + " del estudiante: ");
                double nota = entrada.nextDouble();

                suma += nota; // Acumula la nota para el promedio

                if (nota > notaMayor) {
                    notaMayor = nota; // Actualiza la nota más alta
                }

                if (nota < notaMenor) {
                    notaMenor = nota; // Actualiza la nota más baja
                }
            }
            double promedio = suma / num;
            System.out.println("\n=== Resultados ===");
            System.out.println("Promedio general: " + String.format("%.2f", promedio));
            System.out.println("Nota más alta: " + notaMayor);
            System.out.println("Nota más baja: " + notaMenor);
        }
    }
}
