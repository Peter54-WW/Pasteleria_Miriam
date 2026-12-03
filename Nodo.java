/**
 * Nodo de un árbol N-ario.
 * Cada nodo guarda su nombre, una referencia a su padre
 * y una lista (propia) con sus hijos.
 */
public class Nodo {
    private String nombre;
    private Nodo padre;     // null si es la raíz
    private Lista hijos;    // lista enlazada propia, sin ArrayList

    public Nodo(String nombre) {
        this.nombre = nombre;
        this.padre = null;
        this.hijos = new Lista();
    }

    public String getNombre() { return nombre; }
    public Nodo getPadre()    { return padre; }
    public Lista getHijos()   { return hijos; }

    public void setPadre(Nodo padre) { this.padre = padre; }

    /** Agrega un hijo y le asigna este nodo como padre. */
    public void agregarHijo(Nodo hijo) {
        hijo.setPadre(this);
        hijos.agregar(hijo);
    }

    /** Grado = número de hijos directos. */
    public int grado() { return hijos.tamano(); }

    /** Un nodo es hoja si no tiene hijos. */
    public boolean esHoja() { return hijos.estaVacia(); }
}
