/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Inventario;

/**
 *
 * @author Emir Alvarado
 */
public class Producto {
    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double valorTotal() {
        return precio * cantidad;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Precio: $" + String.format("%.2f", precio) + ", Cantidad: " + cantidad;
    }
}