/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Calculadora;
import java.util.Scanner;

/**
 *
 * @author Emir Alvarado
 */
public class Ej2Calculadora {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;

        // Menú de opciones
        do {
            System.out.println("=== Calculadora ===");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("5. Potencia");
            System.out.println("6. Raíz cuadrada");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            // Validación de opción del menú
            if (!entrada.hasNextInt()) {
                System.out.println("Debe ingresar un número entero.");
                entrada.next(); // Limpia el token no válido
                continue;
            }

            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el primer número: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double suma1 = entrada.nextDouble();

                    System.out.print("Ingrese el segundo número: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double suma2 = entrada.nextDouble();

                    System.out.println("Resultado: " + (suma1 + suma2));
                    break;

                case 2:
                    System.out.print("Ingrese el primer número: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double resta1 = entrada.nextDouble();

                    System.out.print("Ingrese el segundo número: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double resta2 = entrada.nextDouble();

                    System.out.println("Resultado: " + (resta1 - resta2));
                    break;

                case 3:
                    System.out.print("Ingrese el primer número: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double mult1 = entrada.nextDouble();

                    System.out.print("Ingrese el segundo número: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double mult2 = entrada.nextDouble();

                    System.out.println("Resultado: " + (mult1 * mult2));
                    break;

                case 4:
                    System.out.print("Ingrese el dividendo: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double div1 = entrada.nextDouble();

                    System.out.print("Ingrese el divisor: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double div2 = entrada.nextDouble();

                    if (div2 != 0) {
                        System.out.println("Resultado: " + (div1 / div2));
                    } else {
                        System.out.println("Error: No se puede dividir entre cero.");
                    }
                    break;

                case 5:
                    System.out.print("Ingrese la base: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double base = entrada.nextDouble();

                    System.out.print("Ingrese el exponente: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double exponente = entrada.nextDouble();

                    System.out.println("Resultado: " + Math.pow(base, exponente));
                    break;

                case 6:
                    System.out.print("Ingrese el número: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida.");
                        entrada.next();
                        break;
                    }
                    double numero = entrada.nextDouble();

                    if (numero >= 0) {
                        System.out.println("Resultado: " + Math.sqrt(numero));
                    } else {
                        System.out.println("Error: No puede calcular la raíz cuadrada de un número negativo.");
                    }
                    break;

                case 7:
                    System.out.println("Gracias por usar la calculadora.");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

            System.out.println(); // Espacio entre iteraciones
        } while (opcion != 7);
    }
}
