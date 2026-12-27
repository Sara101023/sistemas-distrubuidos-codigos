//Ariadna Sarai Lobato Brito-Sistemas distribuidos- 7CM4

// Rectangulo: hereda de Figura
public class Rectangulo extends Figura {
    private double base, altura;

    // Recibe el centro del rectangulo, su base y su altura
    public Rectangulo(Coordenada centro, double base, double altura) {
        super(centro, 4); // se llama al constructor de la clase padre
        this.base = base;
        this.altura = altura;

        double cx = centro.abcisa();
        double cy = centro.ordenada();

        vertices[0] = new Coordenada(cx - base / 2, cy + altura / 2); // superior izquierdo
        vertices[1] = new Coordenada(cx + base / 2, cy + altura / 2); // superior derecho
        vertices[2] = new Coordenada(cx + base / 2, cy - altura / 2); // inferior derecho
        vertices[3] = new Coordenada(cx - base / 2, cy - altura / 2); // inferior izquierdo
    }

    public double getBase() { return base; }
    public double getAltura() { return altura; }

    // Area = base * altura, obtenidas de las distancias entre sus vertices
    @Override
    public double area() {
        double b = distancia(vertices[0], vertices[1]);
        double h = distancia(vertices[1], vertices[2]);
        return b * h;
    }
}
