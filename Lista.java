/**
 * Lista enlazada simple de Nodos (implementación propia).
 * Se usa para guardar los hijos de cada nodo del árbol.
 */
public class Lista {

    /** Caja interna de la lista enlazada: guarda un Nodo y apunta a la siguiente caja. */
    private class Elemento {
        Nodo dato;
        Elemento siguiente;
        Elemento(Nodo dato) { this.dato = dato; }
    }

    private Elemento primero;
    private Elemento ultimo;
    private int tamano;

    public Lista() {
        primero = null;
        ultimo = null;
        tamano = 0;
    }

    /** Agrega al final para conservar el orden en que se insertan los hijos. */
    public void agregar(Nodo dato) {
        Elemento nuevo = new Elemento(dato);
        if (primero == null) {
            primero = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }
        ultimo = nuevo;
        tamano++;
    }

    /** Devuelve el elemento en la posición i (0 = primero). */
    public Nodo obtener(int i) {
        if (i < 0 || i >= tamano) {
            throw new IndexOutOfBoundsException("Posición inválida: " + i);
        }
        Elemento actual = primero;
        for (int k = 0; k < i; k++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    public int tamano() { return tamano; }

    public boolean estaVacia() { return tamano == 0; }
}
