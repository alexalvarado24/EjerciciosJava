/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Factorial;
import java.util.Scanner;
/**
 *
* @author Emir Alvarado
 */
public class Ej5Factorial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un número entero positivo: ");

        // Validación: ¿el usuario ingresó un número entero?
        if (!entrada.hasNextInt()) {
            System.out.println("Debe ingresar un número entero.");
            return; // Termina el programa si la entrada no es válida
        }

        int n = entrada.nextInt();

        if (n < 0) {
            System.out.println("No se permiten números negativos.");
        } else {
            long factorial = 1; // Se usa 'long' para manejar resultados grandes

            // Cálculo del factorial usando un bucle
            for (int i = 1; i <= n; i++) {
                factorial *= i;
            }

            System.out.println("El factorial de " + n + " es: " + factorial);
        }
    }
}
