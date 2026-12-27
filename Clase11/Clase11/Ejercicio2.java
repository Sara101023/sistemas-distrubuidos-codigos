//Ariadna Sarai Lobato Brito-Sistemas distribuidos- 7CM4

import java.util.ArrayList;
import java.util.Iterator;

public class Ejercicio2 {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Uso: java Ejercicio2 <numero de CURPs>");
            return;
        }

        int n = Integer.parseInt(args[0]);
        ArrayList<String> curps = new ArrayList<>();

        // La primera CURP se agrega directamente
        String curp = getCURP();
        curps.add(curp);
        System.out.println("CURP inicial: " + curp);

        // Las siguientes se insertan en orden segun sus primeros cuatro caracteres
        for (int i = 1; i < n; i++) {
            curp = getCURP();
            System.out.println("\nNueva CURP generada: " + curp);

            curps.add(buscarPosicion(curps, curp), curp);

            System.out.println("\nLa lista de CURPs es:");
            System.out.println(curps);
        }
    }

    // Recorre la lista con el cursor Iterator y devuelve la posicion donde
    // debe insertarse la nueva CURP para mantener el orden ascendente
    static int buscarPosicion(ArrayList<String> curps, String nueva) {
        String clave = nueva.substring(0, 4);
        Iterator<String> it = curps.iterator();
        int posicion = 0;

        while (it.hasNext()) {
            String actual = it.next().substring(0, 4);
            if (clave.compareTo(actual) < 0) {
                break; // la nueva CURP va antes de la actual
            }
            posicion++;
        }
        return posicion;
    }

    // Metodo estatico que genera una CURP aleatoria
    static String getCURP() {
        String Letra = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String Numero = "0123456789";
        String Sexo = "HM";
        String Entidad[] = {"AS", "BC", "BS", "CC", "CS", "CH", "CL", "CM", "DF", "DG", "GT",
            "GR", "HG", "JC", "MC", "MN", "MS", "NT", "NL", "OC", "PL", "QT", "QR", "SP", "SL", "SR", "TC",
            "TL", "TS", "VZ", "YN", "ZS"};
        int indice;

        StringBuilder sb = new StringBuilder(18);

        for (int i = 1; i < 5; i++) {
            indice = (int) (Letra.length() * Math.random());
            sb.append(Letra.charAt(indice));
        }

        for (int i = 5; i < 11; i++) {
            indice = (int) (Numero.length() * Math.random());
            sb.append(Numero.charAt(indice));
        }

        indice = (int) (Sexo.length() * Math.random());
        sb.append(Sexo.charAt(indice));

        sb.append(Entidad[(int) (Math.random() * 32)]);

        for (int i = 14; i < 17; i++) {
            indice = (int) (Letra.length() * Math.random());
            sb.append(Letra.charAt(indice));
        }

        for (int i = 17; i < 19; i++) {
            indice = (int) (Numero.length() * Math.random());
            sb.append(Numero.charAt(indice));
        }

        return sb.toString();
    }
}
