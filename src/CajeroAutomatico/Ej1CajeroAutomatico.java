/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package CajeroAutomatico;
import java.util.Scanner;

/**
 *
 * @author Emir Alvarado
 */
public class Ej1CajeroAutomatico {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double saldo = 500.00;
        int opcion = 0;

        System.out.println("=== Cajero Automático ===");

        do {
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Depositar Dinero");
            System.out.println("3. Retirar Dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            // Validación de entrada
        if (!entrada.hasNextInt()) {
            System.out.println("Debe ingresar un número entero.");
            return;
        }

            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Saldo actual: $" + String.format("%.2f", saldo));
                    break;

                case 2:
                    System.out.print("Ingrese la cantidad a depositar: $");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Debe ingresar un número valido.");
                        entrada.next();
                        break;
                    }
                    double deposito = entrada.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Depósito exitoso. Nuevo saldo: $" + String.format("%.2f", saldo));
                    } else {
                        System.out.println("Cantidad inválida.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese la cantidad a retirar: $");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida. Debe ingresar un número decimal.");
                        entrada.next();
                        break;
                    }
                    double retiro = entrada.nextDouble();
                    if (retiro > 0 && retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("Retiro exitoso. Nuevo saldo: $" + String.format("%.2f", saldo));
                    } else {
                        System.out.println("Cantidad inválida o saldo insuficiente.");
                    }
                    break;

                case 4:
                    System.out.println("Gracias por usar el cajero automático.");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

            System.out.println(); // Espacio entre iteraciones
        } while (opcion != 4);

        entrada.close();
    }
}