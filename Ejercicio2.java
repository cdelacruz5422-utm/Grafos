public class Ejercicio2 {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(7);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(2, 4);
        grafo.agregarArista(3, 0);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(3, 5);
        grafo.agregarArista(3, 6);
        grafo.agregarArista(4, 5);
        grafo.agregarArista(5, 6);
        grafo.agregarArista(6, 2);

        System.out.println("EJERCICIO 2: grafo de 7 nodos y 12 arcos");
        grafo.mostrarMatriz();
        grafo.mostrarAdyacentes();
    }
}
