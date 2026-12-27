//Ariadna Sarai Lobato Brito-Sistemas distribuidos-7CM4

import java.util.Random;

public class Ejercicio2 {

    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        // Si se pasa un segundo argumento "-v" se imprimen las posiciones
        boolean verbose = args.length > 1 && args[1].equals("-v");

        Random rnd = new Random();
        StringBuilder cadenota = new StringBuilder(n * 4);

        // Generar n palabras de 3 letras mayusculas separadas por un espacio
        for (int i = 0; i < n; i++) {
            cadenota.append((char) ('A' + rnd.nextInt(26)));
            cadenota.append((char) ('A' + rnd.nextInt(26)));
            cadenota.append((char) ('A' + rnd.nextInt(26)));
            cadenota.append(' ');
        }

        // Buscar la subcadena "IPN" con indexOf
        int ocurrencias = 0;
        int pos = cadenota.indexOf("IPN");
        while (pos != -1) {
            ocurrencias++;
            if (verbose) {
                System.out.println("IPN encontrado en la posicion " + pos);
            }
            pos = cadenota.indexOf("IPN", pos + 1);
        }

        System.out.println(ocurrencias);
    }
}
