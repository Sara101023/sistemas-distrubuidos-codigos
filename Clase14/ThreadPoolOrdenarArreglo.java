import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ThreadPoolOrdenarArreglo
{
    public static void main(String[] args) throws InterruptedException
    {
        if (args.length != 2) {
            System.out.println("Uso: java ThreadPoolOrdenarArreglo <n> <m>");
            return;
        }
        int n = Integer.parseInt(args[0]); 
        int m = Integer.parseInt(args[1]); 
        Random rnd = new Random();

        ArrayList<ArrayList<String>> listas = new ArrayList<ArrayList<String>>();
        for (int i = 0; i < m; i++) {
            ArrayList<String> lista = new ArrayList<String>();
            for (int j = 0; j < n; j++)
                lista.add(getCURP(rnd));
            listas.add(lista);
        }

        System.out.println("Contenido de todas las listas:");
        for (int i = 0; i < m; i++)
            System.out.println("Lista " + (i + 1) + ": " + listas.get(i));

        ExecutorService pool = Executors.newFixedThreadPool(2);
        for (int i = 0; i < m; i++) {
            final ArrayList<String> lista = listas.get(i);
            pool.submit(() -> {
                ArrayList<String> ordenada = ordenar(lista);
                synchronized (System.out) {
                    System.out.println("Ordenando arraylist en hilo: " + Thread.currentThread().getName());
                    System.out.println(ordenada);
                }
            });
        }
        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.HOURS);
    }

    static ArrayList<String> ordenar(ArrayList<String> original)
    {
        ArrayList<String> temp = new ArrayList<String>();
        for (String curp : original) {
            String prefijo = curp.substring(0, 4);
            int pos = 0;
            Iterator<String> it = temp.iterator();
            while (it.hasNext()) {
                if (prefijo.compareTo(it.next().substring(0, 4)) < 0)
                    break;
                pos++;
            }
            temp.add(pos, curp);
        }
        return temp;
    }

    static String getCURP(Random rnd)
    {
        String Letra = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String Numero = "0123456789";
        String Sexo = "HM";
        String Entidad[] = {"AS", "BC", "BS", "CC", "CS", "CH", "CL", "CM", "DF", "DG", "GT",
"GR", "HG", "JC", "MC", "MN", "MS", "NT", "NL", "OC", "PL", "QT", "QR", "SP", "SL", "SR", "TC",
"TL", "TS", "VZ", "YN", "ZS"};
        StringBuilder sb = new StringBuilder(18);
        for (int i = 1; i < 5; i++)
            sb.append(Letra.charAt(rnd.nextInt(Letra.length())));
        for (int i = 5; i < 11; i++)
            sb.append(Numero.charAt(rnd.nextInt(Numero.length())));
        sb.append(Sexo.charAt(rnd.nextInt(Sexo.length())));
        sb.append(Entidad[rnd.nextInt(Entidad.length)]);
        for (int i = 14; i < 17; i++)
            sb.append(Letra.charAt(rnd.nextInt(Letra.length())));
        for (int i = 17; i < 19; i++)
            sb.append(Numero.charAt(rnd.nextInt(Numero.length())));
        return sb.toString();
    }
}