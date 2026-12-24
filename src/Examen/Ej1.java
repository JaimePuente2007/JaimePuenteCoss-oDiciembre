package Examen;// Escribe un programa que solicite cuántos números desea generar el usuario.
// La cantidad debe estar comprendida entre 5 y 15, ambos incluidos.
// Genera esa cantidad de números aleatorios entre 1 y 100 y guárdalos en un array de enteros.

import java.util.Random;
import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {


        Scanner kb = new Scanner(System.in);
        Random r = new Random();


        int numVeces;
        int generados;

        do {
            System.out.println("¿Cuantos números desea generar?");
            numVeces = kb.nextInt();
            int array[] = new int[numVeces];

            for (int i = 0; i <= numVeces; i++){

                generados = r.nextInt(1, 101);
                array[i] = generados;
                System.out.println(array[i]);
                i++;

            }


        }while (numVeces < 1 || numVeces > 16);





    }
}
