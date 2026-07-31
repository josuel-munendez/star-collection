package com.mycompany.finall;

public class HistorialCarros
{
    public static String mostrar(ListaSimple cartas)
    {
        if(cartas == null || cartas.isEmpty())
        {
            return "No hay carros registrados.";
        }

        StringBuilder sb = new StringBuilder("=== HISTORIAL DE CARROS ===\n");
        Nodo actual = cartas.getStart();
        int i = 1;
        while(actual != null)
        {
            Carta c = (Carta) actual.getDato();
            sb.append(i++).append(". ").append(c).append("\n");
            actual = actual.getSig();
        }
        return sb.toString();
    }
}
