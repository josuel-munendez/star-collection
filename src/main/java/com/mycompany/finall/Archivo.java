package com.mycompany.finall;

import java.io.*;

/**
 * Clase utilitaria pa' leer y escribir archivos de texto.
 * La usamos tanto pa' cargar las cartas desde cartas.txt
 * como pa' guardar/recuperar los datos de los jugadores.
 */
public class Archivo {
    private File archivo;
    private FileReader lectura;
    private BufferedReader buffer;
    private FileWriter escritura;
    private PrintWriter impresion;

    public String abrirModoLectura(String ruta) {
        String mensaje = "Modo lectura abierto";
        try {
            archivo = new File(ruta);
            lectura = new FileReader(archivo);
            buffer = new BufferedReader(lectura);
        } catch (Exception e) {
            mensaje = e.getMessage();
        }
        return mensaje;
    }

    public String cerrarModoLectura() {
        String mensaje = "Lectura cerrada";
        try {
            if (lectura != null) lectura.close();
        } catch (Exception e) {
            mensaje = e.getMessage();
        }
        return mensaje;
    }

    public String leerLinea() {
        try {
            return buffer.readLine();
        } catch (Exception e) {
            return null;
        }
    }

    public String abrirModoEscritura(String ruta, boolean append) {
        String mensaje = "Modo escritura abierto";
        try {
            archivo = new File(ruta);
            escritura = new FileWriter(archivo, append);
            impresion = new PrintWriter(escritura);
        } catch (Exception e) {
            mensaje = e.getMessage();
        }
        return mensaje;
    }

    public String cerrarModoEscritura() {
        String mensaje = "Escritura cerrada";
        try {
            if (impresion != null) impresion.close();
            if (escritura != null) escritura.close();
        } catch (Exception e) {
            mensaje = e.getMessage();
        }
        return mensaje;
    }

    public void escribir(String linea) {
        if (impresion != null) {
            impresion.println(linea);
        }
    }
}
