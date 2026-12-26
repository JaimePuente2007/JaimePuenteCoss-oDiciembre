// Escribe un programa que solicite una frase y realice varias operaciones de análisis de texto.
// Trabaja siempre con la frase aceptada por el programa.

package Correccion;

import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        String frase;
        String mayusculas;
        String letra;
        int vocales = 0;
        int espacios = 0;
        int apariciones = 0;


        do {
            System.out.println("Introduce la frase (mínimo 10 caracteres)");
            frase = kb.nextLine();
        }while (frase.trim().length() < 10);



        // Mayúsculas
        mayusculas = frase.toUpperCase();
        System.out.println("Mayúscula -> " + mayusculas);


        // Vocales
        for (int i = 0; i <= frase.length(); i++){
            if (frase.contains("a")){
                vocales++;
            } else if (frase.contains("e")) {
                vocales++;
            } else if (frase.contains("i")) {
                vocales++;
            } else if (frase.contains("o")) {
                vocales++;
            } else if (frase.contains("u")) {
                vocales++;
            }
        }
        System.out.println("vocales -> " + vocales);


        // Espacios
        for (int i = 0; i <= frase.length(); i++){
            if (frase.contains(" ")){
                espacios++;
            }
        }
        System.out.println("Espacios -> " + espacios);



        // Letra a buscar

        System.out.println("¿Que letra desea buscar?");
        letra = kb.nextLine();
        for (int i = 0; i <= frase.length(); i++){
            if (frase.contains(letra)){
                apariciones++;
            }
        }
        System.out.println("Apariciones -> " + apariciones);






    }
}
