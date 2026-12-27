//Ariadna Sarai Lobato Brito-Sistemas distribuidos- 7CM4

import java.util.ArrayList;
import java.util.Iterator;

public class Ejercicio1 {

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Uso: java Ejercicio1 <numero de CURPs> <sexo H|M>");
            return;
        }

        int n = Integer.parseInt(args[0]);
        char sexo = Character.toUpperCase(args[1].charAt(0));
        if (sexo != 'H' && sexo != 'M') {
            System.out.println("El sexo debe ser H (hombre) o M (mujer)");
            return;
        }

        // Se generan n CURPs y se almacenan en el ArrayList
        ArrayList<String> curps = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            curps.add(getCURP());
        }

        System.out.println("CURPs generadas: " + n);
        for (String curp : curps) {
            System.out.println("CURP = " + curp);
        }

        // Se recorre la lista con el cursor Iterator y se eliminan las CURPs
        // cuyo sexo (caracter en la posicion 10) es el indicado por el usuario
        Iterator<String> it = curps.iterator();
        while (it.hasNext()) {
            String curp = it.next();
            if (curp.charAt(10) == sexo) {
                it.remove();
            }
        }

        System.out.println("\nEl ArrayList de CURPs filtrando los registros " + sexo + " es:");
        System.out.println(curps);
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
