public class PoligonoIrreg {
    private Coordenada[] vertices;

    // El constructor recibe el numero de vertices e inicializa cada uno
    // con valores aleatorios de x y y en los cuatro cuadrantes del plano
    public PoligonoIrreg(int numVertices) {
        vertices = new Coordenada[numVertices];
        for (int i = 0; i < numVertices; i++) {
            double x = Math.random() * 20 - 10; // valores entre -10 y 10
            double y = Math.random() * 20 - 10;
            vertices[i] = new Coordenada(x, y);
        }
    }

    // Modifica el vertice n-esimo del poligono
    public void modificaVertice(int indice, Coordenada nuevaCoordenada) {
        // Composicion: el poligono guarda su propia copia de la coordenada
        vertices[indice] = new Coordenada(nuevaCoordenada.abcisa(), nuevaCoordenada.ordenada());
    }

    // Sobreescritura del metodo de la superclase objeto para imprimir con System.out.println()
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Vertices del poligono:\n");
        for (int i = 0; i < vertices.length; i++) {
            sb.append("Vertice ").append(i).append(": ").append(vertices[i]).append("\n");
        }
        return sb.toString();
    }
}