public class Ejercicio1 {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(7);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(0, 3);
        grafo.agregarArista(0, 4);
        grafo.agregarArista(0, 5);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(2, 3);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(4, 5);
        grafo.agregarArista(5, 6);

        System.out.println("EJERCICIO 1: grafo de 7 nodos y 10 arcos");
        grafo.mostrarMatriz();
        grafo.mostrarAdyacentes();
    }
}
