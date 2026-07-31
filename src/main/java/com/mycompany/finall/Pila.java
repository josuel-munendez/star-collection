package com.mycompany.finall;

/**
 * Implementación manual de una Pila (LIFO) usando nodos enlazados.
 * La usamos pa' que cada jugador guarde sus cartas: la última carta
 * que se mete es la primera que sale (como un mazo de verdad).
 * Tiene un tamaño máximo pa' evitar desbordes raros.
 */
public class Pila {
    private int maxsize;
    private int size;
    private Nodo top;

    public Pila() { }
    public Pila(int n) {
        maxsize = n;
        top = null;
        size = 0;
    }

    public boolean IsEmpty() {
        return size <= 0; 
    }
    
    public boolean IsFull() { 
        return size >= maxsize; 
    }

    public void Push(Object d) {
        if (IsFull()) {
            System.out.println("Pila llena");
            return;
        }
        Nodo nuevo = new Nodo(d);
        nuevo.setSig(top);
        top = nuevo;
        size++;
    }

    public Object Pop() {
        if (IsEmpty()) {
            return null;
        }
        Object dato = top.getDato();
        top = top.getSig();
        size--;
        return dato;
    }

    public Object Peek() {
        // return (IsEmpty()) ? null : top.getDato();
        if (IsEmpty()) {
            return null;
        } else {
            return top.getDato();
        }
    }

    public int getSize() {
        return size; 
    }
    
    public Nodo getTop() { 
        return top; 
    }
}
