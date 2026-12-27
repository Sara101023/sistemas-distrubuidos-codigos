public class PruebaPoligonoIrreg {
    public static void main(String[] args) {

        PoligonoIrreg poligono = new PoligonoIrreg(7);

        System.out.println("Poligono con 7 vertices generados aleatoriamente:");
        System.out.println(poligono);

        // Se modifica el vertice en el indice 3
        poligono.modificaVertice(3, new Coordenada(1.5, -2.5));

        System.out.println("Poligono despues de modificar el vertice 3:");
        System.out.println(poligono);
    }
}