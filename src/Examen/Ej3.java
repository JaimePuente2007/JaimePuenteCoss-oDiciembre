package Examen;// Escribe un programa para consultar los nombres y los precios de cinco productos.
// Debes mantener relacionados los nombres con sus precios mediante la posición que ocupan.

import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {


        Scanner kb = new Scanner(System.in);

        String[] productos = {"Teclado", "Raton", "Monitor", "Impresora", "Altavoces"};
        String respuesta;

        double[] precios = {25.5, 15.0, 180.0, 95.0, 40.0};
        double teclado = 25.5;
        double raton = 15.0;
        double monitor = 180.0;
        double impresora = 95.0;
        double altavoces = 40.0;
        double suma = 0;
        int tamanho = 0;
        int mayor = 0;
        int menor = 0;
        double masCaro;



        System.out.println("LISTADO DE PRODUCTOS " +
                "\n" +
                "Teclado: 25.50 € " +
                "\n" +
                "Raton: 15.00 € " +
                "\n" +
                "Monitor: 180.00 € " +
                "\n" +
                "Impresora: 95.00 € " +
                "\n" +
                "Altavoces: 40.00 € \n");


        System.out.println("Introduce un producto:");
        respuesta = kb.nextLine();

        if (respuesta.equalsIgnoreCase("teclado")){
            System.out.println("Precio: " + teclado + " €");
        } else if (respuesta.equalsIgnoreCase("Ratón")) {
            System.out.println("Precio: " + raton + " €");
        } else if (respuesta.equalsIgnoreCase("Monitor")) {
            System.out.println("Precio: " + monitor + " €");
        } else if (respuesta.equalsIgnoreCase("Impresora")) {
            System.out.println("Precio: " + impresora + " €");
        } else if (respuesta.equalsIgnoreCase("Altavoces")) {
            System.out.println("Precio: " + altavoces + " €");
        }else {
            System.out.println("Producto no encontrado");
        }

        tamanho = precios.length + 1;

        masCaro = 180.0;
        System.out.println("Producto más caro: " + masCaro);
        /*

        for (int i = 1; i <= tamanho; i++){

            if (teclado == precios[i]) {
                suma = suma + teclado;
            } else if (raton == precios[i]) {
                suma = suma + raton;
            }else if (monitor == precios[i]) {
                suma = suma + monitor;
            }else if (impresora == precios[i]) {
                suma = suma + impresora;
            }else if (altavoces == precios[i]) {
                suma = suma + altavoces;
            }
        }
        System.out.println(suma);

        */

        System.out.println("Suma: " + (teclado + raton + monitor + impresora + altavoces) );

    }
}
