public class Grafo {
    private int[][] matrizAdyacencia;
    private int numVertices;

    // Constructor para inicializar la matriz de adyacencia
    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        matrizAdyacencia = new int[numVertices][numVertices];
    }

    // Método para agregar una arista (grafo no dirigido)
    public void agregarArista(int origen, int destino) {
        matrizAdyacencia[origen][destino] = 1;
        matrizAdyacencia[destino][origen] = 1;
    }

    public boolean existeArista(int origen, int destino) {
        return matrizAdyacencia[origen][destino] == 1;
    }

    // Grado: número de vértices adyacentes a un nodo
    public int grado(int vertice) {
        int g = 0;
        for (int j = 0; j < numVertices; j++) {
            g += matrizAdyacencia[vertice][j];
        }
        return g;
    }

    // Grado del grafo: el mayor grado entre sus nodos
    public int gradoGrafo() {
        int mayor = 0;
        for (int i = 0; i < numVertices; i++) {
            mayor = Math.max(mayor, grado(i));
        }
        return mayor;
    }

    public void mostrarMatriz() {
        System.out.println("\nMatriz de Adyacencia:");
        System.out.print("    ");
        for (int j = 0; j < numVertices; j++) {
            System.out.printf("%3d", j);
        }
        System.out.println();
        for (int i = 0; i < numVertices; i++) {
            System.out.printf("%3d|", i);
            for (int j = 0; j < numVertices; j++) {
                System.out.printf("%3d", matrizAdyacencia[i][j]);
            }
            System.out.println();
        }
    }

    public void mostrarAdyacentes() {
        System.out.println("\nVértices adyacentes y grado:");
        int suma = 0;
        for (int i = 0; i < numVertices; i++) {
            System.out.print("Nodo " + i + " ->");
            for (int j = 0; j < numVertices; j++) {
                if (existeArista(i, j)) {
                    System.out.print(" " + j);
                }
            }
            System.out.println("  (grado " + grado(i) + ")");
            suma += grado(i);
        }
        System.out.println("Número de arcos: " + suma / 2);
        System.out.println("Grado del grafo: " + gradoGrafo());
    }
}
