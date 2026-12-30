public class Ejercicio3 {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(7);

        grafo.agregarArista(0, 2);
        grafo.agregarArista(0, 3);
        grafo.agregarArista(0, 4);
        grafo.agregarArista(0, 5);
        grafo.agregarArista(0, 6);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(1, 4);
        grafo.agregarArista(1, 5);
        grafo.agregarArista(1, 6);
        grafo.agregarArista(2, 4);
        grafo.agregarArista(2, 5);
        grafo.agregarArista(2, 6);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(3, 5);
        grafo.agregarArista(3, 6);
        grafo.agregarArista(4, 5);

        System.out.println("EJERCICIO 3: grafo de 7 nodos y 17 arcos");
        grafo.mostrarMatriz();
        grafo.mostrarAdyacentes();
    }
}
