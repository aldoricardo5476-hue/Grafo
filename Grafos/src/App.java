import java.util.Scanner;

/**
 * Aplicación principal para gestionar grafos con Floyd-Warshall
 * Proporciona un menú interactivo para crear, modificar y analizar grafos
 */
public class App {
    private static Grafo grafo;
    private static Scanner scanner;

    /**
     * Método principal: Controla el flujo del programa
     * Maneja dos menús: inicial (crear grafo) y principal (operaciones sobre el grafo)
     */
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("GESTOR DE GRAFOS - FLOYD WARSHALL");

        while (continuar) {
            if (grafo == null) {
                mostrarMenuInicial();
            } else {
                mostrarMenuPrincipal();
            }

            String opcion = scanner.nextLine().trim();

            if (grafo == null) {
                switch (opcion) {
                    case "1":
                        crearGrafo();
                        break;
                    case "2":
                        continuar = false;
                        System.out.println("¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción inválida");
                }
            } else {
                switch (opcion) {
                    case "1":
                        agregarArista();
                        break;
                    case "2":
                        eliminarArista();
                        break;
                    case "3":
                        eliminarVertice();
                        break;
                    case "4":
                        grafo.floydWarshall();
                        break;
                    case "5":
                        grafo.mostrarMatriz();
                        break;
                    case "6":
                        grafo = null;
                        System.out.println("Grafo eliminado. Volviendo al menú inicial...\n");
                        break;
                    case "7":
                        continuar = false;
                        System.out.println("¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción inválida");
                }
            }
        }

        scanner.close();
    }

    /**
     * Muestra el menú cuando no hay grafo creado
     */
    private static void mostrarMenuInicial() {
        System.out.print("");
        System.out.println("MENÚ INICIAL");
        System.out.println("1. Crear un nuevo grafo");
        System.out.println("2. Salir");
        System.out.print("Selecciona una opción: ");
    }

    /**
     * Muestra el menú principal con opciones de operaciones sobre el grafo
     */
    private static void mostrarMenuPrincipal() {
        System.out.print("");
        System.out.print("Menu principal");
        System.out.println("1. Agregar arista (con peso)");
        System.out.println("2. Eliminar arista");
        System.out.println("3. Eliminar vértice");
        System.out.println("4. Calcular rutas mínimas (Floyd)");
        System.out.println("5. Ver matriz de adyacencia");
        System.out.println("6. Crear nuevo grafo");
        System.out.println("7. Salir");
        System.out.print("Selecciona una opción: ");
    }

    /**
     * Crea un nuevo grafo pidiendo el número de vértices
     * Opcionalmente permite agregar aristas durante la creación
     */
    private static void crearGrafo() {
        System.out.print("");
        System.out.println("\n--- Crear Grafo ---");
        System.out.print("¿Número de vértices? ");
        int numVertices = leerEntero();

        if (numVertices <= 0) {
            System.out.println("El número de vértices debe ser mayor a 0");
            return;
        }

        grafo = new Grafo(numVertices);
        System.out.println("✅ Grafo creado con " + numVertices + " vértices");

        System.out.print("\n¿Deseas agregar aristas ahora? (s/n): ");
        if (scanner.nextLine().trim().toLowerCase().startsWith("s")) {
            boolean agregarMas = true;
            while (agregarMas) {
                agregarArista();
                System.out.print("\n¿Agregar otra arista? (s/n): ");
                System.out.print("");
                agregarMas = scanner.nextLine().trim().toLowerCase().startsWith("s");
            }
        }

        grafo.mostrarMatriz();
    }

    /**
     * Agrega una arista solicitando origen, destino y peso
     */
    private static void agregarArista() {
        System.out.println("\n--- Agregar Arista ---");
        System.out.print("Vértice origen (0-" + (grafo.getNumVertices() - 1) + "): ");
        int origen = leerEntero();

        System.out.print("Vértice destino (0-" + (grafo.getNumVertices() - 1) + "): ");
        int destino = leerEntero();

        System.out.print("Peso de la arista: ");
        int peso = leerEntero();

        if (peso <= 0) {
            System.out.println("El peso debe ser mayor a 0");
            return;
        }

        grafo.agregarArista(origen, destino, peso);
    }

    /**
     * Elimina una arista solicitando origen y destino
     */
    private static void eliminarArista() {
        System.out.println("\n--- Eliminar Arista ---");
        System.out.print("Vértice origen (0-" + (grafo.getNumVertices() - 1) + "): ");
        int origen = leerEntero();

        System.out.print("Vértice destino (0-" + (grafo.getNumVertices() - 1) + "): ");
        int destino = leerEntero();

        grafo.eliminarArista(origen, destino);
    }

    /**
     * Elimina un vértice y reconstruye la matriz
     */
    private static void eliminarVertice() {
        System.out.println("\n--- Eliminar Vértice ---");
        System.out.print("Número del vértice a eliminar (0-" + (grafo.getNumVertices() - 1) + "): ");
        int vertice = leerEntero();

        grafo.eliminarVertice(vertice);
        grafo.mostrarMatriz();
    }

    /**
     * Lee un entero desde la entrada del usuario
     * Retorna -1 si hay error en el formato
     */
    private static int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, ingresa un número válido");
            return -1;
        }
    }
}
