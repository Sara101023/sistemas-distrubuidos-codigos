public class TrianguloEq extends Figura {
    private double lado;

    public TrianguloEq(Coordenada centro, double lado) {
        super(centro, calcularVertices(centro, lado));
        this.lado = lado;
    }

    // Build the 3 vertices around the center using the circumradius
    private static Coordenada[] calcularVertices(Coordenada centro, double lado) {
        double r = lado / Math.sqrt(3);
        Coordenada[] v = new Coordenada[3];
        double[] angulos = {90, 210, 330};
        for (int i = 0; i < 3; i++) {
            double rad = Math.toRadians(angulos[i]);
            double x = centro.getX() + r * Math.cos(rad);
            double y = centro.getY() + r * Math.sin(rad);
            v[i] = new Coordenada(x, y);
        }
        return v;
    }

    @Override
    public double area() {
        return (Math.sqrt(3) / 4) * lado * lado;
    }
}