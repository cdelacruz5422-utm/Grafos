public class Ejercicio5 {
    private static final int GRADO = 5;

    public static void main(String[] args) {
        System.out.println("EJERCICIO 5: vértices y arcos por teclado");
        int n = Teclado.leerEntero("Ingrese el número de vértices (6 a 30): ", 6, 30);
        int m = Teclado.leerEntero("Ingrese el número de arcos: ", GRADO, n * GRADO / 2);
        Grafo grafo = new Grafo(n);
        int arcos = 0;

        // Se piden arcos hasta completar m y lograr al menos un nodo de grado 5
        while (arcos < m || grafo.gradoGrafo() < GRADO) {
            if (!hayArcoPosible(grafo, n)) {
                System.out.println("Ya no se pueden agregar más arcos sin pasar el grado 5.");
                break;
            }
            System.out.println("Arco " + (arcos + 1));
            int a = Teclado.leerEntero("  Origen: ", 0, n - 1);
            int b = Teclado.leerEntero("  Destino: ", 0, n - 1);

            if (a == b) {
                System.out.println("  No se permiten lazos.");
            } else if (grafo.existeArista(a, b)) {
                System.out.println("  Ese arco ya existe.");
            } else if (grafo.grado(a) == GRADO || grafo.grado(b) == GRADO) {
                System.out.println("  Rechazado: un nodo pasaría el grado 5.");
            } else {
                grafo.agregarArista(a, b);
                arcos++;
            }
        }

        grafo.mostrarMatriz();
        grafo.mostrarAdyacentes();
    }

    private static boolean hayArcoPosible(Grafo g, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (!g.existeArista(i, j) && g.grado(i) < GRADO && g.grado(j) < GRADO) {
                    return true;
                }
            }
        }
        return false;
    }
}
