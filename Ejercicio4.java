public class Ejercicio4 {
    public static void main(String[] args) {
        System.out.println("EJERCICIO 4: vértices por teclado, arcos automáticos");
        // Para que exista un nodo de grado 5 se necesitan al menos 6 vértices
        int n = Teclado.leerEntero("Ingrese el número de vértices (6 a 30): ", 6, 30);
        Grafo grafo = new Grafo(n);

        // El nodo 0 se une con 5 nodos
        for (int i = 1; i <= 5; i++) {
            grafo.agregarArista(0, i);
        }
        // Cada nodo se une con el siguiente
        for (int i = 1; i < n - 1; i++) {
            grafo.agregarArista(i, i + 1);
        }

        grafo.mostrarMatriz();
        grafo.mostrarAdyacentes();
    }
}
