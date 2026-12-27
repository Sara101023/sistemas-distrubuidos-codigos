//Ariadna Sarai Lobato Brito-Sistemas distribuidos- 7CM4

import java.util.Random;

public class Ejercicio1 {

    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        // Si se pasa un segundo argumento "-v" se imprimen las posiciones
        boolean verbose = args.length > 1 && args[1].equals("-v");

        Random rnd = new Random();
        char[] cadenota = new char[n * 4];

        // Generar n palabras de 3 letras mayusculas separadas por un espacio
        for (int i = 0; i < n; i++) {
            int base = i * 4;
            cadenota[base]     = (char) ('A' + rnd.nextInt(26));
            cadenota[base + 1] = (char) ('A' + rnd.nextInt(26));
            cadenota[base + 2] = (char) ('A' + rnd.nextInt(26));
            cadenota[base + 3] = ' ';
        }

        // Buscar la subcadena "IPN" recorriendo el arreglo
        int ocurrencias = 0;
        for (int i = 0; i <= cadenota.length - 3; i++) {
            if (cadenota[i] == 'I' && cadenota[i + 1] == 'P' && cadenota[i + 2] == 'N') {
                ocurrencias++;
                if (verbose) {
                    System.out.println("IPN encontrado en la posicion " + i);
                }
            }
        }

        System.out.println(ocurrencias);
    }
}
