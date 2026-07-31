package com.mycompany.finall;

import javax.swing.JOptionPane;

/**
 * Gestiona todo lo relacionado con los jugadores: registro,
 * inicio de sesión, cierre de sesión, ranking global, y
 * persistencia en archivo. La lista de jugadores se puede
 * guardar en un archivo y recuperar desde el mismo.
 */
public class GestorJugadores
{
    private ListaSimple jugadores;
    private Jugador jugadorActual;
    private Archivo archivo;

    public GestorJugadores()
    {
        jugadores = new ListaSimple();
        jugadorActual = null;
        archivo = new Archivo();
        cargarJugadoresDesdeArchivo();
    }

    // Cargar jugadores desde archivo (formato: codigo|alias|victorias|derrotas)
    private void cargarJugadoresDesdeArchivo()
    {
        String ruta = "jugadores.txt";
        archivo.abrirModoLectura(ruta);
        String linea;

        while ((linea = archivo.leerLinea()) != null)
        {
            String[] partes = linea.split("\\|");

            if(partes.length >= 4)
            {
                int codigo = Integer.parseInt(partes[0]);
                String alias = partes[1];
                int victorias = Integer.parseInt(partes[2]);
                int derrotas = Integer.parseInt(partes[3]);

                Jugador j = new Jugador(codigo, alias, 100, false, false);
                j.setVictorias(victorias);
                j.setDerrotas(derrotas);

                if(partes.length >= 8)
                {
                    j.setRachaVictorias(Integer.parseInt(partes[4]));
                    j.setRachaDerrotas(Integer.parseInt(partes[5]));
                    j.setMaxRachaVictorias(Integer.parseInt(partes[6]));
                    j.setMaxRachaDerrotas(Integer.parseInt(partes[7]));
                }

                jugadores.insertarNodoPorFinal(j);
            }
        }

        archivo.cerrarModoLectura();
    }

    // Guardar todos los jugadores en el archivo
    public void guardarJugadoresEnArchivo()
    {
        String ruta = "jugadores.txt";
        archivo.abrirModoEscritura(ruta, false);   // false = sobrescribir

        Nodo actual = jugadores.getStart();

        while (actual != null)
        {
            Jugador j = (Jugador) actual.getDato();
            String linea = j.getCodigo() + "|" + j.getAlias() + "|"
                         + j.getVictorias() + "|" + j.getDerrotas() + "|"
                         + j.getRachaVictorias() + "|" + j.getRachaDerrotas() + "|"
                         + j.getMaxRachaVictorias() + "|" + j.getMaxRachaDerrotas();
            archivo.escribir(linea);
            actual = actual.getSig();
        }

        archivo.cerrarModoEscritura();
    }

    public boolean hayJugadoresRegistrados()
    {
        return !jugadores.isEmpty();
    }

    public Jugador getJugadorActual()
    {
        return jugadorActual;
    }

    public ListaSimple getJugadoresRegistrados()
    {
        return jugadores;
    }

    public Jugador buscarJugadorPorAlias(String alias)
    {
        if (alias == null)
        {
            return null;
        }

        Nodo actual = jugadores.getStart();

        while (actual != null)
        {
            Jugador j = (Jugador) actual.getDato();

            if (j.getAlias().equalsIgnoreCase(alias.trim()))
            {
                return j;
            }

            actual = actual.getSig();
        }

        return null;
    }

    public String listarJugadoresRegistrados()
    {
        if (!hayJugadoresRegistrados())
        {
            return "No hay jugadores registrados.";
        }

        StringBuilder sb = new StringBuilder("=== JUGADORES REGISTRADOS ===\n");
        Nodo actual = jugadores.getStart();

        while (actual != null)
        {
            Jugador j = (Jugador) actual.getDato();
            sb.append(j.getCodigo())
              .append(" | ")
              .append(j.getAlias())
              .append(" | V:")
              .append(j.getVictorias())
              .append(" | D:")
              .append(j.getDerrotas())
              .append("\n");
            actual = actual.getSig();
        }

        return sb.toString();
    }

    public void registrarJugador()
    {
        if (jugadores.size() >= 10)
        {
            JOptionPane.showMessageDialog(null, "Máximo de 10 jugadores alcanzado.");
            return;
        }

        String codStr = JOptionPane.showInputDialog("Código único del jugador:");
        String alias = JOptionPane.showInputDialog("Alias del jugador:");

        if (codStr == null || alias == null || codStr.trim().isEmpty() || alias.trim().isEmpty())
        {
            JOptionPane.showMessageDialog(null, "Datos inválidos.");
            return;
        }

        int codigo;

        try
        {
            codigo = Integer.parseInt(codStr);
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(null, "El código debe ser un número entero.");
            return;
        }

        // Verificar si ya existe (por código o alias)
        Nodo actual = jugadores.getStart();

        while (actual != null)
        {
            Jugador j = (Jugador) actual.getDato();

            if (j.getCodigo() == codigo)
            {
                JOptionPane.showMessageDialog(null, "Ya existe un jugador con ese código.");
                return;
            }

            if (j.getAlias().equalsIgnoreCase(alias))
            {
                JOptionPane.showMessageDialog(null, "Ya existe un jugador con ese alias.");
                return;
            }

            actual = actual.getSig();
        }

        Jugador nuevo = new Jugador(codigo, alias, 100);
        jugadores.insertarNodoPorFinal(nuevo);
        guardarJugadoresEnArchivo();
        JOptionPane.showMessageDialog(null, "Jugador registrado con éxito.");
    }

    public boolean iniciarSesion()
    {
        if (!hayJugadoresRegistrados())
        {
            JOptionPane.showMessageDialog(null, "No hay jugadores registrados. Regístrese primero.");
            return false;
        }

        String alias = JOptionPane.showInputDialog("Ingrese su alias:");
        if (alias == null) return false;

        Nodo actual = jugadores.getStart();

        while (actual != null)
        {
            Jugador j = (Jugador) actual.getDato();

            if (j.getAlias().equalsIgnoreCase(alias))
            {
                jugadorActual = j;
                JOptionPane.showMessageDialog(null, "Bienvenido " + jugadorActual.getAlias());
                return true;
            }

            actual = actual.getSig();
        }

        JOptionPane.showMessageDialog(null, "Alias no encontrado. Regístrese primero.");
        return false;
    }

    public void cerrarSesion()
    {
        if (jugadorActual != null)
        {
            guardarJugadoresEnArchivo();
            jugadorActual = null;
            JOptionPane.showMessageDialog(null, "Sesión cerrada correctamente.");
        }
    }

    public void verRankingGlobal()
    {
        if (!hayJugadoresRegistrados())
        {
            JOptionPane.showMessageDialog(null, "No hay jugadores registrados.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== RANKING GLOBAL ===\n");
        sb.append("Alias\t\tV\tD\tRV\tRD\tMaxRV\tMaxRD\n");
        sb.append("----------------------------------------\n");

        Nodo actual = jugadores.getStart();

        while (actual != null)
        {
            Jugador j = (Jugador) actual.getDato();
            sb.append(j.getAlias()).append("\t\t")
              .append(j.getVictorias()).append("\t")
              .append(j.getDerrotas()).append("\t")
              .append(j.getRachaVictorias()).append("\t")
              .append(j.getRachaDerrotas()).append("\t")
              .append(j.getMaxRachaVictorias()).append("\t")
              .append(j.getMaxRachaDerrotas()).append("\n");
            actual = actual.getSig();
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    public void verMiPerfil()
    {
        if (jugadorActual == null)
        {
            JOptionPane.showMessageDialog(null, "No hay sesión activa. Inicie sesión primero.");
            return;
        }

        String msg = "=== MI PERFIL ===\n"
                + "Alias: " + jugadorActual.getAlias() + "\n"
                + "Código: " + jugadorActual.getCodigo() + "\n"
                + "Victorias: " + jugadorActual.getVictorias() + "\n"
                + "Derrotas: " + jugadorActual.getDerrotas() + "\n"
                + "Racha victorias: " + jugadorActual.getRachaVictorias() + "\n"
                + "Racha derrotas: " + jugadorActual.getRachaDerrotas() + "\n"
                + "Mejor racha victorias: " + jugadorActual.getMaxRachaVictorias() + "\n"
                + "Mejor racha derrotas: " + jugadorActual.getMaxRachaDerrotas();

        JOptionPane.showMessageDialog(null, msg);
    }
}
