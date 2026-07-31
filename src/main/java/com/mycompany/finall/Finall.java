package com.mycompany.finall;

import javax.swing.JOptionPane;

/**
 * Punto de entrada del programa. Muestra un menú principal
 * con opciones pa' jugar, ver cartas, ranking, perfil, registro
 * e inicio de sesión. Desde acá se orquesta todo: se cargan las
 * cartas, se crea el gestor de jugadores y se ejecuta el loop
 * del menú hasta que el usuario decide salir.
 */
public class Finall
{
    private static GestorJugadores gestor;
    private static ListaSimple cartas;

    public static void main(String[] args)
    {
        // Cargar cartas al inicio
        LectorArchivo lector = new LectorArchivo();
        cartas = lector.leerCartas("src/main/resources/cartas.txt");

        if (cartas.isEmpty())
        {
            JOptionPane.showMessageDialog(null, "No se pudieron cargar las cartas. El archivo está vacío o no existe.");
            return;
        }

        JOptionPane.showMessageDialog(null, "Cartas cargadas: " + cartas.size());

        gestor = new GestorJugadores();

        int opcion;

        do
        {
            String menu = "=== STAR COLLECTION ===\n"
                        + "1. Jugar\n"
                        + "2. Historial de partidas\n"
                        + "3. Ver colección de cartas\n"
                        + "4. Historial de jugadores\n"
                        + "5. Ver ranking global\n"
                        + "6. Ver mi perfil\n"
                        + "7. Registrar nuevo jugador\n"
                        + "8. Iniciar sesión\n"
                        + "9. Cerrar sesión\n"
                        + "0. Salir\n"
                        + "Opción: ";

            String input = JOptionPane.showInputDialog(menu);
            try
            {
                opcion = Integer.parseInt(input);
            }
            catch (Exception e)
            {
                opcion = -1;
            }

            switch (opcion)
            {
                case 1:
                    jugar();
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, HistorialPartidas.mostrar());
                    break;
                case 3:
                    verColeccionCartas();
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, HistorialJugadores.mostrar(gestor));
                    break;
                case 5:
                    gestor.verRankingGlobal();
                    break;
                case 6:
                    gestor.verMiPerfil();
                    break;
                case 7:
                    gestor.registrarJugador();
                    break;
                case 8:
                    gestor.iniciarSesion();
                    break;
                case 9:
                    gestor.cerrarSesion();
                    break;
                case 0:
                    gestor.guardarJugadoresEnArchivo();
                    JOptionPane.showMessageDialog(null, "¡Gracias por jugar!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        }
        while (opcion != 0);
    }

    private static void jugar()
    {
        int humanos, bots, codigoContador = 1000;

        while(true)
        {
            try
            {
                String input = JOptionPane.showInputDialog(
                    "Configuración de partida\n\n" +
                    "Cantidad de jugadores humanos (0-6):"
                );
                if(input == null) return;
                humanos = Integer.parseInt(input.trim());

                input = JOptionPane.showInputDialog("Cantidad de bots (0-6):");
                if(input == null) return;
                bots = Integer.parseInt(input.trim());

                int total = humanos + bots;
                if(total >= 2 && total <= 6) break;

                JOptionPane.showMessageDialog(null, "El total (humanos + bots) debe ser entre 2 y 6.");
            }
            catch(Exception e)
            {
                JOptionPane.showMessageDialog(null, "Dato inválido");
                return;
            }
        }

        ListaSimple participantes = new ListaSimple();

        for(int i = 1; i <= humanos; i++)
        {
            String[] opciones = {"Iniciar sesión", "Jugar como invitado"};
            int eleccion = JOptionPane.showOptionDialog(
                    null,
                    "Jugador humano " + i + ":",
                    "Tipo de jugador",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            Jugador jugador = null;

            if(eleccion == 0)
            {
                if(!gestor.hayJugadoresRegistrados())
                {
                    JOptionPane.showMessageDialog(null, "No hay jugadores registrados. Jugarás como invitado.");
                    String alias = JOptionPane.showInputDialog("Alias del invitado " + i + ":");
                    if(alias == null || alias.trim().isEmpty()) alias = "Invitado" + i;
                    jugador = new Jugador(codigoContador++, alias.trim(), 100, false, true);
                }
                else
                {
                    JOptionPane.showMessageDialog(null, gestor.listarJugadoresRegistrados());
                    String alias = JOptionPane.showInputDialog("Alias del jugador " + i + " (debe estar registrado):");
                    if(alias == null || alias.trim().isEmpty())
                    {
                        JOptionPane.showMessageDialog(null, "Dato inválido.");
                        return;
                    }

                    jugador = gestor.buscarJugadorPorAlias(alias);
                    if(jugador == null)
                    {
                        JOptionPane.showMessageDialog(null, "No existe. Jugarás como invitado.");
                        jugador = new Jugador(codigoContador++, alias.trim(), 100, false, true);
                    }
                    else if(yaSeleccionado(participantes, jugador.getAlias()))
                    {
                        JOptionPane.showMessageDialog(null, "Ese jugador ya fue seleccionado.");
                        return;
                    }
                }
            }
            else
            {
                String alias = JOptionPane.showInputDialog("Alias del invitado " + i + ":");
                if(alias == null || alias.trim().isEmpty()) alias = "Invitado" + i;
                jugador = new Jugador(codigoContador++, alias.trim(), 100, false, true);
            }

            if(jugador != null)
            {
                participantes.insertarNodoPorFinal(jugador);
            }
        }

        for(int i = 1; i <= bots; i++)
        {
            participantes.insertarNodoPorFinal(new Jugador(codigoContador++, "Bot " + i, 100, true, true));
        }

        if(participantes.size() < 2)
        {
            JOptionPane.showMessageDialog(null, "Se necesitan al menos 2 jugadores para jugar.");
            return;
        }

        boolean seguirJugando;

        do
        {
            if(cartas.isEmpty())
            {
                JOptionPane.showMessageDialog(null, "No hay cartas disponibles.");
                return;
            }

            prepararParticipantes(participantes);

            ListaSimple copiaCartas = copiarCartas();
            Juego juego = new Juego(participantes, copiaCartas);
            juego.jugar();

            gestor.guardarJugadoresEnArchivo();

            int repetir = JOptionPane.showConfirmDialog(
                    null,
                    "La partida terminó. ¿Quieres jugar otra vez con los mismos jugadores?",
                    "Volver a jugar",
                    JOptionPane.YES_NO_OPTION
            );

            seguirJugando = repetir == JOptionPane.YES_OPTION;
        }
        while(seguirJugando);
    }

    private static int pedirCantidadJugadores()
    {
        while (true)
        {
            String input = JOptionPane.showInputDialog("Cantidad de jugadores (2-6)");

            if (input == null)
            {
                return -1;
            }

            try
            {
                int cantidad = Integer.parseInt(input.trim());

                if (cantidad >= 2 && cantidad <= 6)
                {
                    return cantidad;
                }
            }
            catch (Exception e)
            {
                // Se repite el ciclo.
            }

            JOptionPane.showMessageDialog(null, "Dato inválido.");
        }
    }

    private static ListaSimple seleccionarParticipantes(int cantidadJugadores)
    {
        ListaSimple participantes = new ListaSimple();

        JOptionPane.showMessageDialog(null, gestor.listarJugadoresRegistrados());

        for (int i = 1; i <= cantidadJugadores; i++)
        {
            String alias = JOptionPane.showInputDialog(
                    "Alias del jugador " + i + " (debe estar registrado):"
            );

            if (alias == null || alias.trim().isEmpty())
            {
                JOptionPane.showMessageDialog(null, "Dato inválido.");
                return null;
            }

            Jugador jugador = gestor.buscarJugadorPorAlias(alias);

            if (jugador == null)
            {
                JOptionPane.showMessageDialog(null, "No existe un jugador con ese alias.");
                return null;
            }

            if (yaSeleccionado(participantes, jugador.getAlias()))
            {
                JOptionPane.showMessageDialog(null, "Ese jugador ya fue seleccionado.");
                return null;
            }

            participantes.insertarNodoPorFinal(jugador);
        }

        return participantes;
    }

    private static boolean yaSeleccionado(ListaSimple participantes, String alias)
    {
        Nodo actual = participantes.getStart();

        while (actual != null)
        {
            Jugador j = (Jugador) actual.getDato();

            if (j.getAlias().equalsIgnoreCase(alias))
            {
                return true;
            }

            actual = actual.getSig();
        }

        return false;
    }

    private static void prepararParticipantes(ListaSimple participantes)
    {
        Nodo actual = participantes.getStart();

        while (actual != null)
        {
            Jugador jugador = (Jugador) actual.getDato();
            jugador.reiniciarPilaCartas(100);
            actual = actual.getSig();
        }
    }

    private static ListaSimple copiarCartas()
    {
        ListaSimple copiaCartas = new ListaSimple();
        Nodo actual = cartas.getStart();

        while (actual != null)
        {
            copiaCartas.insertarNodoPorFinal(actual.getDato());
            actual = actual.getSig();
        }

        return copiaCartas;
    }

    private static void verColeccionCartas()
    {
        StringBuilder sb = new StringBuilder("=== COLECCIÓN DE CARTAS ===\n");
        Nodo actual = cartas.getStart();
        int i = 1;
        while (actual != null)
        {
            Carta c = (Carta) actual.getDato();
            sb.append(i++).append(". ").append(c).append("\n");
            actual = actual.getSig();
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
}
