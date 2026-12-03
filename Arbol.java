/**
 * Árbol N-ario para el catálogo de la pastelería.
 * Operaciones de la Fase 1: insertar, buscar por nombre,
 * altura, contar nodos y contar hojas.
 * Extras para identificar conceptos: nivel, grado, hermanos y subárbol.
 */
public class Arbol {
    private Nodo raiz;

    public Arbol() { raiz = null; }

    public Nodo getRaiz() { return raiz; }

    public boolean estaVacio() { return raiz == null; }

    // ------------------------------------------------------------
    // INSERTAR
    // ------------------------------------------------------------

    /** Crea la raíz si el árbol está vacío. */
    public Nodo insertarRaiz(String nombre) {
        if (raiz != null) {
            System.out.println("El árbol ya tiene raíz: " + raiz.getNombre());
            return raiz;
        }
        raiz = new Nodo(nombre);
        return raiz;
    }

    /**
     * Inserta un hijo debajo de un nodo padre que ya tenemos.
     * Se usa al construir el catálogo, porque hay nombres repetidos
     * (por ejemplo "Chocolate" en Pasteles y en Cupcakes).
     */
    public Nodo insertar(Nodo padre, String nombre) {
        Nodo nuevo = new Nodo(nombre);
        padre.agregarHijo(nuevo);
        return nuevo;
    }

    /**
     * Inserta un hijo buscando al padre por su nombre.
     * Si el nombre se repite, usa el primero que encuentre la búsqueda.
     */
    public Nodo insertar(String nombrePadre, String nombre) {
        Nodo padre = buscar(nombrePadre);
        if (padre == null) {
            System.out.println("No existe el padre: " + nombrePadre);
            return null;
        }
        return insertar(padre, nombre);
    }

    // ------------------------------------------------------------
    // BUSCAR POR NOMBRE (recursivo)
    // ------------------------------------------------------------

    public Nodo buscar(String nombre) {
        return buscar(raiz, nombre);
    }

    private Nodo buscar(Nodo actual, String nombre) {
        if (actual == null) return null;                          // caso base: árbol vacío
        if (actual.getNombre().equalsIgnoreCase(nombre)) return actual; // lo encontré

        Lista hijos = actual.getHijos();
        for (int i = 0; i < hijos.tamano(); i++) {                // busco en cada subárbol
            Nodo encontrado = buscar(hijos.obtener(i), nombre);
            if (encontrado != null) return encontrado;
        }
        return null;                                              // no estaba en este subárbol
    }

    // ------------------------------------------------------------
    // ALTURA
    // Convención: hoja = 0, árbol vacío = -1 (se cuenta en aristas).
    // ------------------------------------------------------------

    public int altura() {
        return altura(raiz);
    }

    public int altura(Nodo actual) {
        if (actual == null) return -1;
        int mayor = -1;                                 // si no tiene hijos, queda en -1 y regresa 0
        Lista hijos = actual.getHijos();
        for (int i = 0; i < hijos.tamano(); i++) {
            int h = altura(hijos.obtener(i));
            if (h > mayor) mayor = h;
        }
        return mayor + 1;                               // 1 + la altura del hijo más alto
    }

    // ------------------------------------------------------------
    // CONTAR NODOS
    // ------------------------------------------------------------

    public int contarNodos() {
        return contarNodos(raiz);
    }

    public int contarNodos(Nodo actual) {
        if (actual == null) return 0;
        int total = 1;                                  // me cuento a mí
        Lista hijos = actual.getHijos();
        for (int i = 0; i < hijos.tamano(); i++) {
            total += contarNodos(hijos.obtener(i));     // más los de cada subárbol
        }
        return total;
    }

    // ------------------------------------------------------------
    // CONTAR HOJAS
    // ------------------------------------------------------------

    public int contarHojas() {
        return contarHojas(raiz);
    }

    public int contarHojas(Nodo actual) {
        if (actual == null) return 0;
        if (actual.esHoja()) return 1;                  // no tiene hijos: es hoja
        int total = 0;
        Lista hijos = actual.getHijos();
        for (int i = 0; i < hijos.tamano(); i++) {
            total += contarHojas(hijos.obtener(i));
        }
        return total;
    }

    // ------------------------------------------------------------
    // EXTRAS PARA LOS CONCEPTOS
    // ------------------------------------------------------------

    /** Nivel = cuántos pasos hay desde la raíz (la raíz está en nivel 0). */
    public int nivel(Nodo nodo) {
        int nivel = 0;
        Nodo actual = nodo;
        while (actual.getPadre() != null) {
            actual = actual.getPadre();
            nivel++;
        }
        return nivel;
    }

    /** Muestra los hermanos: los otros hijos del mismo padre. */
    public void imprimirHermanos(Nodo nodo) {
        Nodo padre = nodo.getPadre();
        if (padre == null) {
            System.out.println("  (la raíz no tiene hermanos)");
            return;
        }
        Lista hijos = padre.getHijos();
        for (int i = 0; i < hijos.tamano(); i++) {
            Nodo h = hijos.obtener(i);
            if (h != nodo) System.out.println("  - " + h.getNombre());
        }
    }

    /** Imprime todo el árbol con forma de diagrama. */
    public void imprimir() {
        if (raiz == null) {
            System.out.println("(árbol vacío)");
            return;
        }
        imprimir(raiz);
    }

    /** Imprime un subárbol: el nodo dado y todos sus descendientes. */
    public void imprimir(Nodo actual) {
        System.out.println(actual.getNombre());
        imprimirHijos(actual, "");
    }

    private void imprimirHijos(Nodo actual, String prefijo) {
        Lista hijos = actual.getHijos();
        for (int i = 0; i < hijos.tamano(); i++) {
            Nodo h = hijos.obtener(i);
            boolean esUltimo = (i == hijos.tamano() - 1);
            System.out.println(prefijo + (esUltimo ? "└── " : "├── ") + h.getNombre());
            imprimirHijos(h, prefijo + (esUltimo ? "    " : "│   "));
        }
    }

    /** Ficha con todos los conceptos de un nodo. */
    public void describir(String nombre) {
        Nodo n = buscar(nombre);
        if (n == null) {
            System.out.println("\"" + nombre + "\" no existe en el catálogo.");
            return;
        }
        System.out.println("Nodo: " + n.getNombre());
        System.out.println("  Padre: " + (n.getPadre() == null ? "ninguno (es la raíz)" : n.getPadre().getNombre()));
        System.out.println("  Nivel: " + nivel(n));
        System.out.println("  Grado: " + n.grado());
        System.out.println("  ¿Es hoja?: " + (n.esHoja() ? "sí" : "no"));
        System.out.println("  Hijos:");
        if (n.esHoja()) System.out.println("  (ninguno)");
        for (int i = 0; i < n.getHijos().tamano(); i++) {
            System.out.println("  - " + n.getHijos().obtener(i).getNombre());
        }
        System.out.println("  Hermanos:");
        imprimirHermanos(n);
        System.out.println("  Subárbol: " + contarNodos(n) + " nodos, altura " + altura(n));
    }
}
