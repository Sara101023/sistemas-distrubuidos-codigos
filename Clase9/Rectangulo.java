public class Rectangulo extends Figura {
    private double base;
    private double altura;

    public Rectangulo(Coordenada centro, double base, double altura) {
        super(centro, calcularVertices(centro, base, altura));
        this.base = base;
        this.altura = altura;
    }

    // Build the 4 vertices around the center
    private static Coordenada[] calcularVertices(Coordenada centro, double base, double altura) {
        double hx = base / 2;
        double hy = altura / 2;
        double cx = centro.getX();
        double cy = centro.getY();
        return new Coordenada[]{
            new Coordenada(cx - hx, cy - hy),
            new Coordenada(cx + hx, cy - hy),
            new Coordenada(cx + hx, cy + hy),
            new Coordenada(cx - hx, cy + hy)
        };
    }

    @Override
    public double area() {
        return base * altura;
    }
}