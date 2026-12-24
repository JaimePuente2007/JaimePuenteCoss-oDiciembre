// Escribe un programa que solicite cuántos números desea generar el usuario.
// La cantidad debe estar comprendida entre 5 y 15, ambos incluidos.
// Genera esa cantidad de números aleatorios entre 1 y 100
// y guárdalos en un array de enteros.

package Correccion;

import java.util.Random;
import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);
        Random r = new Random();

        int numGenerados;
        int pares = 0;
        int impares = 0;
        int mayor = 0;
        int menor = 0;
        double suma  = 0;
        double media = 0;
        int superiorMedia = 0;




        // PEDIR NÚMERO
        do {
            System.out.println("¿Cuántos números desea generar? (Entre 5 y 15)");
            numGenerados = kb.nextInt();
        } while (numGenerados < 5 || numGenerados > 15);

        int nums[] = new int[numGenerados];




        // PARES E IMPARES
        for (int i = 0; i < numGenerados; i++){
            nums[i] = r.nextInt(1, 101);
            System.out.println(nums[i]);
            if (nums[i] % 2 == 0){
                pares++;
            }else {
                impares++;
            }
        }
        System.out.println("Pares -> " + pares);
        System.out.println("Impares -> " + impares);




        // MAYOR Y MENOR
        mayor = nums[0];
        menor = nums[0];

        for (int i = 0; i < numGenerados; i++){
            if (mayor < nums[i]){
                mayor = nums[i];
            }
            if (menor > nums[i]){
                menor = nums[i];
            }
        }
        System.out.println("Mayor -> " + mayor);
        System.out.println("Menor -> " + menor);




        // MEDIA ARITMÉTICA
        for (int i = 0; i < numGenerados; i++){
            suma += nums[i];
            media = suma / numGenerados;

        }
        System.out.println("Media -> " + media);




        // SUPERIORES A LA MEDIA
        for (int i = 0; i < numGenerados; i++){
            if (nums[i] > media){
                superiorMedia++;
            }
        }
        System.out.println("Números superiores a la media -> " + superiorMedia);
    }
}
