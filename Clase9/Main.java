public class Main {
    public static void main(String[] args) {
        TrianguloEq triangulo = new TrianguloEq(new Coordenada(0, 0), 4);
        Rectangulo rectangulo = new Rectangulo(new Coordenada(10, 0), 6, 3);

        System.out.println("=== Posicion inicial ===");
        System.out.println("Triangulo equilatero - Area: " + triangulo.area());
        triangulo.imprimirVertices();
        System.out.println("Rectangulo - Area: " + rectangulo.area());
        rectangulo.imprimirVertices();

        triangulo.desplazar(5, 3);
        rectangulo.desplazar(-2, 4);

        System.out.println("\n=== Posicion desplazada ===");
        System.out.println("Triangulo equilatero - Area: " + triangulo.area());
        triangulo.imprimirVertices();
        System.out.println("Rectangulo - Area: " + rectangulo.area());
        rectangulo.imprimirVertices();
    }
}