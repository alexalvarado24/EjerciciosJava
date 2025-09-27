/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package AdivinarNumeros;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Emir Alvarado
 */
public class Ej7AdivinarNumeros {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random generador = new Random();

        int numeroSecreto = generador.nextInt(100) + 1;
        int intento = 0;
        int contadorIntentos = 0;
        boolean adivinado = false;

        System.out.println("¡Bienvenido al juego de adivinanza!");
        System.out.println("Hay un número entre 1 y 100... Adivina cuál es...");

        while (!adivinado) {
            System.out.print("Ingresa un número: ");

            // Validación de entrada
            if (entrada.hasNextInt()) {
                intento = entrada.nextInt();

                if (intento < 1 || intento > 100) {
                    System.out.println("Está fuera de los límites del juego");
                    continue;
                }

                contadorIntentos++;

                if (intento > numeroSecreto) {
                    System.out.println("Demasiado alto.");
                } else if (intento < numeroSecreto) {
                    System.out.println("Demasiado bajo.");
                } else {
                    System.out.println("¡Felicidades! Lo lograste en " + contadorIntentos + " intentos.");
                    adivinado = true;
                }
            } else {
                // Si no es un número entero, se muestra un mensaje de error
                System.out.println("Entrada inválida.");
                entrada.next(); 
            }
        }
    }
}
