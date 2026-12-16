import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        String frase;
        int vocales = 0;
        int espacios = 0;
        int caracteres = 0;
        String letraABuscar;
        String invertida;
        int contadorLetraABuscar = 0;

        do {

            System.out.println("Introduce una frase (mínimo 10 caracteres)");
            frase = kb.nextLine();
            frase = frase.trim();

        } while (frase.length() < 10);


        // MAYÚSCULAS
        frase = frase.toUpperCase();
        System.out.println("Mayúsculas: " + frase);


        // VOCALES
        if (frase.contains("a")){
            vocales++;
        }else if (frase.contains("e")){
            vocales++;
        } else if (frase.contains("i")) {
            vocales++;
        } else if (frase.contains("o")) {
            vocales++;
        }else if (frase.contains("u")) {
            vocales++;
        }
        System.out.println("Número de vocales: " + vocales);



        // ESPACIOS
        for (int i = 0; i <= frase.length(); i++)
        if (frase.contains(" ")){
            espacios++;
            i++;

        }
        System.out.println("Espacios: " + espacios);



        // CARACTERES
        for (int i = 1; i <= frase.length(); i++){
            caracteres++;
        }

        System.out.println("Caracteres: " + caracteres);


        // INVERTIDA
        invertida = "";
        for (int i = frase.length() - 1; i >= 0; i--) {
            invertida = invertida + frase.charAt(i);
        }
        System.out.println("Invertida: " + invertida);



            // LETRA A BUSCAR
            System.out.println("Qué letra deseas buscar: ");
            letraABuscar = kb.nextLine();

            if (frase.contains(letraABuscar)){
                contadorLetraABuscar++;
                System.out.println("apariciones: " + contadorLetraABuscar);
            }

    }
}
