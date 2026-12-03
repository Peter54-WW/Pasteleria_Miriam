import java.util.Scanner;

/**
 * Fase 1 - Catálogo de la Pastelería como árbol N-ario.
 */
public class Main {

    public static void main(String[] args) {
        Arbol catalogo = construirCatalogo();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== CATÁLOGO PASTELERÍA - FASE 1 =====");
            System.out.println("1. Ver catálogo");
            System.out.println("2. Buscar producto o categoría");
            System.out.println("3. Insertar producto o categoría");
            System.out.println("4. Altura del árbol");
            System.out.println("5. Contar nodos");
            System.out.println("6. Contar hojas");
            System.out.println("7. Ver conceptos de un nodo (padre, nivel, grado, hermanos, subárbol)");
            System.out.println("8. Ver un subárbol");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = leerEntero(sc);

            switch (opcion) {
                case 1:
                    catalogo.imprimir();
                    break;
                case 2: {
                    System.out.print("Nombre a buscar: ");
                    String nombre = sc.nextLine();
                    Nodo n = catalogo.buscar(nombre);
                    if (n == null) System.out.println("No se encontró \"" + nombre + "\".");
                    else System.out.println("Encontrado: " + n.getNombre() + " (nivel " + catalogo.nivel(n)
                            + ", padre: " + (n.getPadre() == null ? "ninguno" : n.getPadre().getNombre()) + ")");
                    break;
                }
                case 3: {
                    System.out.print("Nombre del padre: ");
                    String padre = sc.nextLine();
                    System.out.print("Nombre del nuevo nodo: ");
                    String nuevo = sc.nextLine();
                    if (catalogo.insertar(padre, nuevo) != null) System.out.println("Insertado.");
                    break;
                }
                case 4:
                    System.out.println("Altura: " + catalogo.altura());
                    break;
                case 5:
                    System.out.println("Total de nodos: " + catalogo.contarNodos());
                    break;
                case 6:
                    System.out.println("Total de hojas: " + catalogo.contarHojas());
                    break;
                case 7: {
                    System.out.print("Nombre del nodo: ");
                    catalogo.describir(sc.nextLine());
                    break;
                }
                case 8: {
                    System.out.print("Nombre de la raíz del subárbol: ");
                    String nombre = sc.nextLine();
                    Nodo n = catalogo.buscar(nombre);
                    if (n == null) System.out.println("No existe.");
                    else catalogo.imprimir(n);
                    break;
                }
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private static int leerEntero(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            return -1;
        }
    }

    /** Carga los 39 nodos del catálogo real de la pastelería. */
    private static Arbol construirCatalogo() {
        Arbol a = new Arbol();
        Nodo raiz = a.insertarRaiz("Catálogo de la Pastelería");

        // ---- Pasteles ----
        Nodo pasteles = a.insertar(raiz, "Pasteles");
        Nodo pChoc = a.insertar(pasteles, "Chocolate");
        a.insertar(pChoc, "Pastel Tres Chocolates");
        a.insertar(pChoc, "Pastel Chocolate Belga");
        a.insertar(pChoc, "Pastel Ferrero");
        Nodo pVai = a.insertar(pasteles, "Vainilla");
        a.insertar(pVai, "Pastel Vainilla Clásico");
        a.insertar(pVai, "Pastel Vainilla con Fresa");
        a.insertar(pVai, "Pastel Chantilly");
        Nodo pFru = a.insertar(pasteles, "Frutales");
        a.insertar(pFru, "Pastel de Fresa");
        a.insertar(pFru, "Pastel de Durazno");
        a.insertar(pFru, "Pastel de Mango");

        // ---- Cupcakes ----
        Nodo cupcakes = a.insertar(raiz, "Cupcakes");
        Nodo cChoc = a.insertar(cupcakes, "Chocolate");
        a.insertar(cChoc, "Cupcake Oreo");
        a.insertar(cChoc, "Cupcake Nutella");
        Nodo cVai = a.insertar(cupcakes, "Vainilla");
        a.insertar(cVai, "Cupcake Arcoíris");
        a.insertar(cVai, "Cupcake Red Velvet");
        Nodo cEsp = a.insertar(cupcakes, "Especiales");
        a.insertar(cEsp, "Cupcake Zanahoria");
        a.insertar(cEsp, "Cupcake Limón");

        // ---- Galletas ----
        Nodo galletas = a.insertar(raiz, "Galletas");
        a.insertar(galletas, "Chispas de Chocolate");
        a.insertar(galletas, "Avena");
        a.insertar(galletas, "Mantequilla");
        a.insertar(galletas, "Decoradas");

        // ---- Panadería ----
        Nodo panaderia = a.insertar(raiz, "Panadería");
        a.insertar(panaderia, "Conchas");
        a.insertar(panaderia, "Cuernitos");
        a.insertar(panaderia, "Roles de Canela");
        a.insertar(panaderia, "Donas");

        // ---- Bebidas ----
        Nodo bebidas = a.insertar(raiz, "Bebidas");
        a.insertar(bebidas, "Café");
        a.insertar(bebidas, "Capuchino");
        a.insertar(bebidas, "Té");
        a.insertar(bebidas, "Chocolate Caliente");

        return a;
    }
}
