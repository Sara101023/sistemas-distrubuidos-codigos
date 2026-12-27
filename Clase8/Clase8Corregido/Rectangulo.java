public class Rectangulo {
    private Coordenada superiorIzq, inferiorDer;

    public Rectangulo() {
        superiorIzq = new Coordenada(0, 0);
        inferiorDer = new Coordenada(0, 0);
    }

    public Rectangulo(double xSupIzq, double ySupIzq, double xInfDer, double yInfDer) {
        superiorIzq = new Coordenada(xSupIzq, ySupIzq);
        inferiorDer = new Coordenada(xInfDer, yInfDer);
    }

    // Ejercicio 1: constructor que recibe dos objetos Coordenada
    // Ejercicio 2: valida que la primera coordenada este arriba y a la izquierda de la segunda
    public Rectangulo(Coordenada supIzq, Coordenada infDer) {
        if (supIzq.abcisa() >= infDer.abcisa() || supIzq.ordenada() <= infDer.ordenada()) {
            throw new IllegalArgumentException("La primer coordenada no se encuentra arriba y a la izquierda de la segunda");
        }
        // Composicion: se crean objetos Coordenada propios del Rectangulo
        // (copias) en lugar de guardar las referencias de los objetos recibidos
        superiorIzq = new Coordenada(supIzq.abcisa(), supIzq.ordenada());
        inferiorDer = new Coordenada(infDer.abcisa(), infDer.ordenada());
    }

    // Metodo getter de la coordenada superior izquierda
    public Coordenada superiorIzquierda() { return superiorIzq; }
    // Metodo getter de la coordenada inferior derecha
    public Coordenada inferiorDerecha() { return inferiorDer; }

    // Sobreescritura del metodo de la superclase objeto para imprimir con System.out.println()
    @Override
    public String toString() {
        return "Esquina superior izquierda: " + superiorIzq + "\tEsquina inferior derecha:" + inferiorDer + "\n";
    }
}