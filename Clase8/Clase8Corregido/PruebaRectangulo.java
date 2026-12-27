public class PruebaRectangulo {
    public static void main(String[] args) {

        Rectangulo rect1 = new Rectangulo(2, 3, 5, 1);
        double ancho, alto;

        System.out.println("Calculando el area de un rectangulo dadas sus coordenadas en un plano cartesiano:");
        System.out.println(rect1);
        alto = rect1.superiorIzquierda().ordenada() - rect1.inferiorDerecha().ordenada();
        ancho = rect1.inferiorDerecha().abcisa() - rect1.superiorIzquierda().abcisa();
        System.out.println("El area del rectangulo es = " + ancho * alto);

        // Ejercicio 1: prueba del nuevo constructor con las mismas coordenadas que rect1
        Coordenada supIzq = new Coordenada(2, 3);
        Coordenada infDer = new Coordenada(5, 1);
        Rectangulo rect2 = new Rectangulo(supIzq, infDer);

        System.out.println("\nPrueba del constructor con objetos Coordenada:");
        System.out.println(rect2);
        alto = rect2.superiorIzquierda().ordenada() - rect2.inferiorDerecha().ordenada();
        ancho = rect2.inferiorDerecha().abcisa() - rect2.superiorIzquierda().abcisa();
        System.out.println("El area del rectangulo es = " + ancho * alto);

        // Ejercicio 2: caso con coordenadas correctas
        System.out.println("\nCaso valido (sin error):");
        try {
            Coordenada si = new Coordenada(0, 4);
            Coordenada id = new Coordenada(4, 0);
            Rectangulo rect3 = new Rectangulo(si, id);
            System.out.println(rect3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear el objeto Rectangulo: " + e.getMessage());
        }

        // Ejercicio 2: caso con coordenadas erroneas
        System.out.println("Caso invalido (con error):");
        try {
            Coordenada si = new Coordenada(4, 0);
            Coordenada id = new Coordenada(0, 4);
            Rectangulo rect4 = new Rectangulo(si, id);
            System.out.println(rect4);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear el objeto Rectangulo: " + e.getMessage());
        }
    }
}