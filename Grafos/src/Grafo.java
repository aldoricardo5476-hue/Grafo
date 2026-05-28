/**
 * Clase Grafo: Implementa un grafo dirigido usando matriz de adyacencia
 * Permite agregar/eliminar aristas y vértices, y calcular rutas mínimas con Floyd-Warshall
 */
public class Grafo {
    private static final int INFINITO = 9999;
    private int[][] matrizAdyacencia;
    private int numVertices;

    /**
     * Constructor: Inicializa un grafo vacío con n vértices
     * La diagonal = 0 (distancia de un vértice a sí mismo)
     * El resto = INFINITO (sin conexión)
     */
    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        this.matrizAdyacencia = new int[numVertices][numVertices];
        
        // Inicializar matriz con infinito (sin conexión) y 0 en la diagonal
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                if (i == j) {
                    matrizAdyacencia[i][j] = 0;
                } else {
                    matrizAdyacencia[i][j] = INFINITO;
                }
            }
        }
    }

    /**
     * Agrega una arista de origen a destino con un peso específico
     * En un grafo dirigido, solo afecta una dirección
     */
    public void agregarArista(int origen, int destino, int peso) {
        if (origen >= 0 && origen < numVertices && destino >= 0 && destino < numVertices) {
            matrizAdyacencia[origen][destino] = peso;
            System.out.println("Arista agregada: " + origen + " -> " + destino + " (peso: " + peso + ")");
        } else {
            System.out.println("Vértices inválidos");
        }
    }

    /**
     * Elimina una arista entre dos vértices
     * Cambia el valor a INFINITO para indicar que no hay conexión
     */
    public void eliminarArista(int origen, int destino) {
        if (origen >= 0 && origen < numVertices && destino >= 0 && destino < numVertices) {
            matrizAdyacencia[origen][destino] = INFINITO;
            System.out.println("Arista eliminada: " + origen + " -> " + destino);
        } else {
            System.out.println("Vértices inválidos");
        }
    }

    /**
     * Elimina un vértice y reconstruye la matriz sin esa fila/columna
     * Reduce el tamaño de la matriz en 1 y ajusta los índices
     */
    public void eliminarVertice(int vertice) {
        if (vertice < 0 || vertice >= numVertices) {
            System.out.println("Vértice inválido");
            return;
        }

        int[][] nuevaMatriz = new int[numVertices - 1][numVertices - 1];

        int filaNew = 0;
        for (int i = 0; i < numVertices; i++) {
            if (i == vertice) continue;

            int colNew = 0;
            for (int j = 0; j < numVertices; j++) {
                if (j == vertice) continue;

                nuevaMatriz[filaNew][colNew] = matrizAdyacencia[i][j];
                colNew++;
            }
            filaNew++;
        }

        numVertices--;
        matrizAdyacencia = nuevaMatriz;
        System.out.println("Vértice " + vertice + " eliminado");
    }



    /**
     * Floyd-Warshall: Calcula las distancias mínimas entre TODOS los pares de vértices
     * Usa un vértice intermedio k para actualizar distancias
     * Complejidad: O(n³) pero funciona con pesos negativos
     */
    public void floydWarshall() {
        int[][] dist = new int[numVertices][numVertices];

        // Copiar la matriz original
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                dist[i][j] = matrizAdyacencia[i][j];
            }
        }

        // Probar todos los vértices intermedios posibles
        for (int k = 0; k < numVertices; k++) {
            for (int i = 0; i < numVertices; i++) {
                for (int j = 0; j < numVertices; j++) {
                    // Si existe un camino más corto a través de k, actualizar distancia
                    if (dist[i][k] != INFINITO && dist[k][j] != INFINITO) {
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    }
                }
            }
        }

        // Mostrar matriz de distancias mínimas
        System.out.print("");
        System.out.println("MATRIZ DE DISTANCIAS MÍNIMAS (FLOYD)");
        System.out.print("    ");
        for (int i = 0; i < numVertices; i++) {
            System.out.printf("%5d", i);
        }
        System.out.println();
        System.out.println("   " + "─".repeat(numVertices * 6));

        for (int i = 0; i < numVertices; i++) {
            System.out.printf("%3d │", i);
            for (int j = 0; j < numVertices; j++) {
                if (dist[i][j] == INFINITO) {
                    System.out.print("   ∞ ");
                } else {
                    System.out.printf("%5d", dist[i][j]);
                }
            }
            System.out.println();
        }
    }

    /**
     * Muestra la matriz de adyacencia con todos los pesos
     * Usa ∞ para representar vértices sin conexión
     */
    public void mostrarMatriz() {
        System.out.print("");
        System.out.println("MATRIZ DE ADYACENCIA CON PESOS");
        System.out.print("    ");
        for (int i = 0; i < numVertices; i++) {
            System.out.printf("%5d", i);
        }
        System.out.println();
        System.out.println("   " + "─".repeat(numVertices * 6));

        for (int i = 0; i < numVertices; i++) {
            System.out.printf("%3d │", i);
            for (int j = 0; j < numVertices; j++) {
                if (matrizAdyacencia[i][j] == INFINITO) {
                    System.out.print("   ∞ ");
                } else {
                    System.out.printf("%5d", matrizAdyacencia[i][j]);
                }
            }
            System.out.println();
        }
    }

    /**
     * Retorna el número de vértices del grafo
     */
    public int getNumVertices() {
        return numVertices;
    }
}
