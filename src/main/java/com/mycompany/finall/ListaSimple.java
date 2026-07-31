package com.mycompany.finall;

/**
 * Lista simplemente enlazada implementada a mano, sin usar
 * java.util.ArrayList ni nada de eso. Cada elemento es un Nodo
 * que apunta al siguiente, y llevamos punteros al inicio (start)
 * y final (end) pa' facilitar inserciones.
 */
public class ListaSimple {
    private Nodo start, end;

    public ListaSimple() {
        start = null;
        end = null;
    }

    public boolean isEmpty() {
        return start == null;
    }

    public void insertarNodoPorFinal(Object info) {
        if (isEmpty()) {
            start = new Nodo(info);
            end = start;
        } else {
            end.setSig(new Nodo(info));
            end = end.getSig();
        }
    }

    public void insertarNodoPorInicio(Object info) {
        if (isEmpty()) {
            start = new Nodo(info);
            end = start;
        } else {
            Nodo q = start;
            start = new Nodo(info);
            start.setSig(q);
        }
    }

    public Object eliminarInicio() {
        if (isEmpty()) return null;
        Object dato = start.getDato();
        start = start.getSig();
        if (start == null) end = null;
        return dato;
    }

    public Nodo getStart() { 
        return start; 
    }
    
    public Nodo getEnd() { 
        return end; 
    }

    public int size() {
        int cont = 0;
        Nodo actual = start;
        while (actual != null) {
            cont++;
            actual = actual.getSig();
        }
        return cont;
    }

    public Object get(int index) {
        Nodo actual = start;
        int cont = 0;
        while (actual != null && cont < index) {
            actual = actual.getSig();
            cont++;
        }
        // return (actual != null) ? actual.getDato() : null;
        if (actual != null) {
            return actual.getDato();
        } else {
            return null;
        }
    }

    public boolean contains(Object o) {
        Nodo actual = start;
        while (actual != null) {
            if (actual.getDato() != null && actual.getDato().equals(o)) {
                return true;
            }
            actual = actual.getSig();
        }
        return false;
    }

    public void listarRecursivo() {
        listarAux(start);
    }
    private void listarAux(Nodo actual) {
        if (actual == null) {
            return;
        }
        System.out.println(actual.getDato());
        listarAux(actual.getSig());
    }
}
