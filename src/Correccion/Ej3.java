// Escribe un programa para consultar los nombres y los precios de cinco productos.
// Debes mantener relacionados los nombres con sus precios mediante la posición que ocupan.

package Correccion;

import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);


        String[] productos = {"Teclado", "Raton", "Monitor", "Impresora", "Altavoces"};
        double[] precios = {25.5, 15.0, 180.0, 95.0, 40.0};
        String producto;
        double mayor;
        double acumulador = 0;


        // Menú de productos y precios
        System.out.println("LISTA DE PRODUCTOS");
        for (int i = 0; i < productos.length; i++){
            System.out.print(productos[i] + ": ");
            System.out.println(precios[i] + " €");
        }
        System.out.println();


        // Pedir precios
        System.out.print("Introduce producto: ");
        producto = kb.nextLine();


        for (int i = 0; i < precios.length; i++){
            if (producto.equalsIgnoreCase(productos[i])){
                System.out.println("Precio -> " + precios[i]);
            }
        }


        // Producto más caro
        mayor = precios[0];

        for (int i = 0; i < precios.length; i++){
            if (precios[i] > mayor){
                mayor = precios[i];
            }
        }

        System.out.println("Precio más grande -> " + mayor);



        // Suma de precios
        for (int i = 0; i < precios.length; i++){
            acumulador = precios[i] + acumulador;
        }
        System.out.println("Suma total -> " + acumulador);
    }
}
