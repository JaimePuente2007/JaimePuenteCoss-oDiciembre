// Escribe un programa para consultar los nombres y los precios de cinco productos.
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

        int mayor = 0;
        int menor = 0;
        int masCaro;

        System.out.println("LISTADO DE PRODUCTOS \n" +
                "\n" +
                "Teclado: 25.50 € \n" +
                "\n" +
                "Raton: 15.00 € \n" +
                "\n" +
                "Monitor: 180.00 € \n" +
                "\n" +
                "Impresora: 95.00 € \n" +
                "\n" +
                "Altavoces: 40.00 € ");


        System.out.println("Introduce un producto");
        respuesta = kb.nextLine();

        if (respuesta.equalsIgnoreCase("teclado")){
            System.out.println("Precio: " + teclado);
        } else if (respuesta.equalsIgnoreCase("Ratón")) {
            System.out.println("Precio: " + raton);
        } else if (respuesta.equalsIgnoreCase("Monitor")) {
            System.out.println("Precio: " + monitor);
        } else if (respuesta.equalsIgnoreCase("Impresora")) {
            System.out.println("Precio: " + impresora);
        } else if (respuesta.equalsIgnoreCase("Altavoces")) {
            System.out.println("Precio: " + altavoces);
        }else {
            System.out.println("Producto no encontrado");
        }


        for (int i = 0; i <= precios.length; i++){
            if (precios[i] > precios.length){}
        }


        System.out.println("Suma de productos: " + (25.5 + 15.0 + 180.0 + 95.0 + 40.0 + " €"));

    }
}
