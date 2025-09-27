/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Fibonacci;

import java.util.Scanner;

/**
 *
 * @author Emir Alvarado
 */
public class Ej4Fibonacci {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un número entero positivo: ");

        // Validación de entrada
        if (!entrada.hasNextInt()) {
            System.out.println("Debe ingresar un número entero.");
            return; // Termina el programa si la entrada no es válida
        }

        int numero = entrada.nextInt();

        if (numero <= 0) { //Si es menor o igual a cero
            System.out.println("Por favor, ingrese un número mayor que cero.");
        } else {
            System.out.println("Los " + numero + " primeros términos de la serie Fibonacci son:");

            int a = 0, b = 1; // Se inicializan los dos primeros términos

            for (int i = 1; i <= numero; i++) {
                System.out.print(a + " "); // Imprime el término actual
                int siguiente = a + b;     // Calcula el siguiente término
                a = b;                     // Actualiza 'a' al valor de 'b'
                b = siguiente;             // Actualiza 'b' al nuevo término
            }

            System.out.println(); // Salto de línea final
        }
    }
}