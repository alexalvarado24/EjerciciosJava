/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Inventario;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author HP
 */
public class Ej8Inventario {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
        ArrayList<Producto> inventario = new ArrayList<>();
        int opcion = 0;

        do {
            System.out.println("=== Menú de Inventario ===");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos registrados");
            System.out.println("3. Calcular valor total del inventario");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            if (!entrada.hasNextInt()) {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
                entrada.next();
                continue;
            }

            opcion = entrada.nextInt();
            entrada.nextLine(); // Limpia el buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del producto: ");
                    String nombre = entrada.nextLine();

                    System.out.print("Ingrese el precio del producto: ");
                    if (!entrada.hasNextDouble()) {
                        System.out.println("Entrada inválida. El precio debe ser un número.");
                        entrada.next();
                        break;
                    }
                    double precio = entrada.nextDouble();

                    if (precio < 0) {
                        System.out.println("El precio no puede ser negativo.");
                        break;
                    }

                    System.out.print("Ingrese la cantidad del producto: ");
                    if (!entrada.hasNextInt()) {
                        System.out.println("Entrada inválida. La cantidad debe ser un número entero.");
                        entrada.next();
                        break;
                    }
                    int cantidad = entrada.nextInt();

                    if (cantidad < 0) {
                        System.out.println("La cantidad no puede ser negativa.");
                        break;
                    }

                    inventario.add(new Producto(nombre, precio, cantidad));
                    System.out.println("Producto registrado correctamente.");
                    break;

                case 2:
                    if (inventario.isEmpty()) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        System.out.println("Productos registrados:");
                        for (Producto p : inventario) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 3:
                    double total = 0;
                    for (Producto p : inventario) {
                        total += p.valorTotal();
                    }
                    System.out.println("Valor total del inventario: $" + String.format("%.2f", total));
                    break;

                case 4:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

            System.out.println();
        } while (opcion != 4);
    }
}