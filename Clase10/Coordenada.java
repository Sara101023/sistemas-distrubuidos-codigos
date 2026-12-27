/**
 * Representa un punto (x, y) en el plano cartesiano.
 * Incluye la magnitud (distancia al origen), usada para el ordenamiento
 * de vertices por el Ejercicio 2.
 */
public class Coordenada {

    private double x;
    private double y;
    private double magnitud;

    public Coordenada(double x, double y) {
        this.x = x;
        this.y = y;
        this.magnitud = calculaMagnitud();
    }

    // Distancia euclidiana de la coordenada al origen (0,0)
    private double calculaMagnitud() {
        return Math.sqrt(x * x + y * y);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getMagnitud() {
        return magnitud;
    }

    @Override
    public String toString() {
        return String.format("(%.3f, %.3f) | magnitud = %.3f", x, y, magnitud);
    }
}