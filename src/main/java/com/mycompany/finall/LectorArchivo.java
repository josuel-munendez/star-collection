package com.mycompany.finall;

import java.io.BufferedReader;
import java.io.FileReader;
// import java.util.ArrayList;

/**
 * Lee el archivo de cartas (CSV con formato: marca,cc,motor,hp,velocidad)
 * y devuelve una ListaSimple con todas las cartas cargadas como objetos Carta.
 */
public class LectorArchivo
{
    private Archivo archivo;
    
    // public ArrayList<Carta> leerCartas(String ruta)
    public ListaSimple leerCartas(String ruta) {
        //ArrayList<Carta> cartas =
        //       new ArrayList<>();
        ListaSimple cartas = new ListaSimple();
        try {
            BufferedReader br = new BufferedReader(new FileReader(ruta));
            archivo.abrirModoLectura(ruta);
            String linea;
            while ((linea = archivo.leerLinea()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 5) {
                    Carta carta = new Carta(
                            datos[0].trim(),
                            Integer.parseInt(datos[1].trim()),
                            datos[2].trim(),
                            Integer.parseInt(datos[3].trim()),
                            Integer.parseInt(datos[4].trim())
                    );
                    // cartas.add(carta);
                    cartas.insertarNodoPorFinal(carta);
                }
            }
            archivo.cerrarModoLectura();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return cartas;
    }

    public LectorArchivo() {
        archivo = new Archivo();
    }

}
