import java.util.ArrayList;
import java.util.Comparator;

/**
 * Representa un poligono irregular formado por un numero variable
 * de vertices (objetos Coordenada), almacenados en un ArrayList
 * (arreglo dinamico) en lugar de un arreglo estatico.
 */
public class Poligonoirreg {

    private ArrayList<Coordenada> vertices;

    public Poligonoirreg() {
        vertices = new ArrayList<Coordenada>();
    }

    // Ejercicio 1: agrega un nuevo vertice (Coordenada) al poligono
    public void anadeVertice(Coordenada c) {
        vertices.add(c);
    }

    // Ejercicio 2: ordena los vertices de menor a mayor segun su magnitud
    // usando una implementacion de Comparator
    public void ordenaVertices() {
        vertices.sort(new Comparator<Coordenada>() {
            @Override
            public int compare(Coordenada c1, Coordenada c2) {
                return Double.compare(c1.getMagnitud(), c2.getMagnitud());
            }
        });
    }

    // Ejercicio 1: imprime el conjunto de vertices usando un bucle for-each
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PoligonoIrreg con ").append(vertices.size()).append(" vertice(s):\n");
        int i = 1;
        for (Coordenada c : vertices) {
            sb.append("  V").append(i).append(": ").append(c).append("\n");
            i++;
        }
        return sb.toString();
    }
}