package com.mycompany.finall;

public class HistorialJugadores
{
    public static String mostrar(GestorJugadores gestor)
    {
        if(gestor != null && gestor.hayJugadoresRegistrados())
        {
            return gestor.listarJugadoresRegistrados();
        }
        return "No hay jugadores registrados.";
    }
}
