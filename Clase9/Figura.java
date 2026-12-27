public abstract class Figura implements Desplazable {
    protected Coordenada centro;
    protected Coordenada[] vertices;

    public Figura(Coordenada centro, Coordenada[] vertices) {
        this.centro = centro;
        this.vertices = vertices;
    }

    public abstract double area();

    public Coordenada getCentro() {
        return centro;
    }

    public Coordenada[] getVertices() {
        return vertices;
    }

    // Move the center and every vertex by dx, dy
    @Override
    public void desplazar(double dx, double dy) {
        centro.desplazar(dx, dy);
        for (Coordenada v : vertices) {
            v.desplazar(dx, dy);
        }
    }

    public void imprimirVertices() {
        for (Coordenada v : vertices) {
            System.out.println("  " + v);
        }
    }
}