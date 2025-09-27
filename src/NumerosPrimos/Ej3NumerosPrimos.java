/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NumerosPrimos;

import java.util.Scanner;

/**
 *
 * @author Emir Alvarado
 */
public class Ej3NumerosPrimos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un número entero positivo: ");

        // Validación de entrada
        if (!entrada.hasNextInt()) {
            System.out.println("Debe ingresar un número entero.");
            return;
        }

        int numero = entrada.nextInt();

        if (numero <= 1) {
            System.out.println("El número no es primo.");
        } else {
            boolean esPrimo = true;

            // Se recorre desde 2 hasta la raíz cuadrada del número
            for (int i = 2; i <= Math.sqrt(numero); i++) {
                if (numero % i == 0) {
                    esPrimo = false;
                    break;
                }
            }

            if (esPrimo) {
                System.out.println("El número " + numero + " es primo.");
            } else {
                System.out.println("El número " + numero + " no es primo.");
            }
        }
    }
}
