import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class PoolTiempos
{
    static final int LISTAS = 500;
    static final int CURPS = 5000;

    public static void main(String[] args) throws InterruptedException
    {
        if (args.length != 1) {
            System.out.println("Uso: java PoolTiempos <hilosEnPool>");
            return;
        }
        int hilos = Integer.parseInt(args[0]);

        // Fixed seed: every run sorts exactly the same data
        Random rnd = new Random(14);
        ArrayList<ArrayList<String>> listas = new ArrayList<ArrayList<String>>();
        for (int i = 0; i < LISTAS; i++) {
            ArrayList<String> lista = new ArrayList<String>(CURPS);
            for (int j = 0; j < CURPS; j++)
                lista.add(getCURP(rnd));
            listas.add(lista);
        }

        AtomicInteger correctas = new AtomicInteger(0);
        ExecutorService pool = Executors.newFixedThreadPool(hilos);

        long inicio = System.currentTimeMillis();
        for (int i = 0; i < LISTAS; i++) {
            final ArrayList<String> lista = listas.get(i);
            pool.submit(() -> {
                ArrayList<String> ordenada = ordenar(lista);
                if (ordenada.size() == lista.size() && estaOrdenada(ordenada))
                    correctas.incrementAndGet();
            });
        }
        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.DAYS);
        long ms = System.currentTimeMillis() - inicio;

        System.out.println("Nucleos: " + Runtime.getRuntime().availableProcessors()
                + " | Hilos en pool: " + hilos
                + " | Listas ordenadas correctamente: " + correctas.get() + "/" + LISTAS
                + " | Tiempo de ordenamiento (ms): " + ms);
    }

    static boolean estaOrdenada(ArrayList<String> l)
    {
        for (int i = 1; i < l.size(); i++)
            if (l.get(i - 1).substring(0, 4).compareTo(l.get(i).substring(0, 4)) > 0)
                return false;
        return true;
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