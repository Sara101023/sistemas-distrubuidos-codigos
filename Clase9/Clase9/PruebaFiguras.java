//Ariadna Sarai Lobato Brito-Sistemas distribuidos- 7CM4

public class PruebaFiguras {
    public static void main(String[] args) {

        TrianguloEq triangulo = new TrianguloEq(new Coordenada(-4, 0), 6);
        Rectangulo rectangulo = new Rectangulo(new Coordenada(4, 1), 6, 4);

        System.out.println("===== FIGURAS EN SU POSICION INICIAL =====");
        imprimir("Triangulo equilatero (lado = " + triangulo.getLado() + ")", triangulo);
        imprimir("Rectangulo (base = " + rectangulo.getBase() + ", altura = " + rectangulo.getAltura() + ")", rectangulo);

        // Se desplazan ambas figuras
        triangulo.desplazar(2, 6);
        rectangulo.desplazar(-3, -6);

        System.out.println("===== FIGURAS DESPUES DE DESPLAZARLAS =====");
        imprimir("Triangulo equilatero desplazado (dx = 2, dy = 6)", triangulo);
        imprimir("Rectangulo desplazado (dx = -3, dy = -6)", rectangulo);
    }

    // Recibe una Figura: funciona para cualquier subclase (polimorfismo)
    private static void imprimir(String titulo, Figura f) {
        System.out.println(titulo);
        System.out.print(f);
        System.out.printf(java.util.Locale.US, "  Area: %.2f%n%n", f.area());
    }
}
