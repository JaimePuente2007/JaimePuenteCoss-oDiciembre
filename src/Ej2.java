import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        String frase;
        int vocales = 0;
        int espacios = 0;
        int caracteres = 0;

        do {

            System.out.println("Introduce una frase (mínimo 10 caracteres)");
            frase = kb.nextLine();
            frase = frase.trim();

        } while (frase.length() < 10);

        frase = frase.toUpperCase();
        System.out.println("Mayúsculas: " + frase);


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




        for (int i = 0; i <= frase.length(); i++)
        if (frase.contains(" ")){
            espacios++;
            i++;

        }
        System.out.println("Espacios: " + espacios);




        for (int i = 1; i <= frase.length(); i++){
            caracteres++;
        }

        System.out.println("Caracteres: " + caracteres);



        int invertido[] = new int[frase.length()];
        for (int i = 0; i <= frase.length(); i++){
            invertido[i] = 
        }
    }
}
