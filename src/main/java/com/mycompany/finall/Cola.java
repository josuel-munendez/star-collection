package com.mycompany.finall;

/**
 * Implementación manual de una Cola (FIFO) con nodos enlazados.
 * Acá guardamos el mazo completo de cartas barajadas antes de
 * repartirlas a los jugadores. El primero que entra es el primero
 * que sale, como cuando repartís cartas de verdad.
 */
public class Cola {
    private int maxsize;
    private int size;
    private Nodo Front, Final;

    public Cola() { }
    public Cola(int n) {
        maxsize = n;
        Front = null;
        Final = null;
        size = 0;
    }

    public boolean IsEmpty() { return size <= 0; }
    public boolean IsFull() { return size >= maxsize; }

    public void Push(Object d) {
        if (IsFull()) {
            System.out.println("Cola llena");
            return;
        }
        Nodo nuevo = new Nodo(d);
        if (IsEmpty()) {
            Front = nuevo;
            Final = nuevo;
        } else {
            Final.setSig(nuevo);
            Final = nuevo;
        }
        size++;
    }

    public Object Pop() {
        if (IsEmpty()) { 
            return null;
        }
        Object dato = Front.getDato();
        Front = Front.getSig();
        if (Front == null) Final = null;
        size--;
        return dato;
    }

    public Object Peek() {
        return (IsEmpty()) ? null : Front.getDato();
    }

    public int getSize() { 
        return size; 
    }
    
    public Nodo getFront() { 
        return Front; 
    }
}
