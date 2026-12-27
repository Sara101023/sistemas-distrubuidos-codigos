//Ariadna Sarai Lobato Brito-Sistemas distribuidos- 7CM4

// Triangulo equilatero: hereda de Figura
public class TrianguloEq extends Figura {
    private double lado;

    // Recibe el centro del triangulo y la longitud de su lado
    public TrianguloEq(Coordenada centro, double lado) {
        super(centro, 3); // se llama al constructor de la clase padre
        this.lado = lado;

        double cx = centro.abcisa();
        double cy = centro.ordenada();
        double r = lado / Math.sqrt(3); // distancia del centro a cada vertice

        vertices[0] = new Coordenada(cx, cy + r);                // vertice superior
        vertices[1] = new Coordenada(cx - lado / 2, cy - r / 2); // vertice inferior izquierdo
        vertices[2] = new Coordenada(cx + lado / 2, cy - r / 2); // vertice inferior derecho
    }

    public double getLado() { return lado; }

    // Area de un triangulo equilatero: (raiz(3) / 4) * lado^2
    // El lado se obtiene de la distancia entre dos de sus vertices
    @Override
    public double area() {
        double l = distancia(vertices[1], vertices[2]);
        return Math.sqrt(3) / 4 * l * l;
    }
}
