//Ariadna Sarai Lobato Brito-Sistemas distribuidos- 7CM4

import java.util.Locale;

// Clase abstracta: no se pueden crear objetos Figura directamente,
// solo de sus subclases concretas (TrianguloEq y Rectangulo)
public abstract class Figura implements Desplazable {
    protected Coordenada centro;
    protected Coordenada[] vertices;

    // Constructor que inicializa los atributos comunes a todas las figuras
    public Figura(Coordenada centro, int numVertices) {
        this.centro = new Coordenada(centro.abcisa(), centro.ordenada());
        this.vertices = new Coordenada[numVertices];
    }

    // Metodo abstracto: cada figura calcula su area en base a sus coordenadas
    public abstract double area();

    // Implementacion del metodo de la interfaz Desplazable:
    // mueve el centro y todos los vertices de la figura
    @Override
    public void desplazar(double dx, double dy) {
        centro = new Coordenada(centro.abcisa() + dx, centro.ordenada() + dy);
        for (int i = 0; i < vertices.length; i++) {
            vertices[i] = new Coordenada(vertices[i].abcisa() + dx, vertices[i].ordenada() + dy);
        }
    }

    // Distancia entre dos coordenadas (se usa para calcular el area)
    protected static double distancia(Coordenada a, Coordenada b) {
        double dx = b.abcisa() - a.abcisa();
        double dy = b.ordenada() - a.ordenada();
        return Math.sqrt(dx * dx + dy * dy);
    }

    // Da formato de dos decimales a una coordenada
    private static String formato(Coordenada c) {
        return String.format(Locale.US, "(%.2f, %.2f)", c.abcisa(), c.ordenada());
    }

    // Sobreescritura de toString para imprimir el centro y los vertices
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("  Centro: ").append(formato(centro)).append("\n");
        for (int i = 0; i < vertices.length; i++) {
            sb.append("  Vertice ").append(i + 1).append(": ").append(formato(vertices[i])).append("\n");
        }
        return sb.toString();
    }
}
