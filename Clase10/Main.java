import java.util.Random;

public class Main {

    // Genera un valor aleatorio entre -100000.000 y +100000.000
    // con tres decimales distintos de cero (evitamos .000)
    private static double valorAleatorio(Random r) {
        double valor;
        do {
            int entero = r.nextInt(200001) - 100000;      // parte entera: -100000..100000
            int decimales = r.nextInt(999) + 1;            // 1..999 (evita .000)
            double signoDecimal = (entero < 0) ? -1.0 : 1.0;
            valor = entero + signoDecimal * (decimales / 1000.0);
        } while (valor == 0.0);
        return valor;
    }

    public static void main(String[] args) {
        Random r = new Random();

        System.out.println("=========== EJERCICIO 1 ===========");
        System.out.println("--- Poligono recien creado (sin vertices) ---");
        Poligonoirreg poligono1 = new Poligonoirreg();
        System.out.println(poligono1);

        System.out.println("--- Se agregan 3 vertices aleatorios ---");
        for (int i = 0; i < 3; i++) {
            Coordenada c = new Coordenada(valorAleatorio(r), valorAleatorio(r));
            poligono1.anadeVertice(c);
        }
        System.out.println(poligono1);

        System.out.println("=========== EJERCICIO 2 ===========");
        Poligonoirreg poligono2 = new Poligonoirreg();
        for (int i = 0; i < 7; i++) {
            Coordenada c = new Coordenada(valorAleatorio(r), valorAleatorio(r));
            poligono2.anadeVertice(c);
        }

        System.out.println("--- Poligono con 7 vertices (sin ordenar) ---");
        System.out.println(poligono2);

        poligono2.ordenaVertices();

        System.out.println("--- Poligono con 7 vertices (ordenado por magnitud) ---");
        System.out.println(poligono2);
    }
}