package com.mycompany.finall;

// import java.util.ArrayList;
// import java.util.Collections;
// import java.util.Queue;
// import java.util.LinkedList;
import java.util.Random;
import javax.swing.JOptionPane;

/**
 * Núcleo del juego Star Collection. Acá está toda la lógica
 * de las partidas usando nuestras estructuras caseras (ListaSimple,
 * Pila, Cola, Nodo) en vez de las clases de java.util.
 * Se encarga de barajar, repartir, manejar rondas, empates,
 * y determinar al ganador final.
 */
public class Juego
{
    private final ListaSimple jugadores;
    private final Cola colaCartas;
    private final Random random;
    private int cartasParaGanar;
    private int indiceSelector;
    private int rondasJugadas;

    public Juego(ListaSimple jugadores, ListaSimple cartas)
    {
        this.jugadores = jugadores;
        this.colaCartas = new Cola(100);
        this.random = new Random();
        this.indiceSelector = 0;
        this.rondasJugadas = 0;

        definirMetaVictoria(contarJugadores());
        cargarCartas(cartas);
        repartirCartas();
    }

    private int contarJugadores()
    {
        return jugadores.size();
    }

    private void definirMetaVictoria(int cantidadJugadores)
    {
        switch(cantidadJugadores)
        {
            case 2:
                cartasParaGanar = 14;
                break;
            case 3:
                cartasParaGanar = 21;
                break;
            case 4:
                cartasParaGanar = 28;
                break;
            case 5:
                cartasParaGanar = 35;
                break;
            case 6:
                cartasParaGanar = 42;
                break;
            default:
                cartasParaGanar = 100;
                break;
        }
    }

    /**
     * Baraja las cartas usando el algoritmo Fisher-Yates (bueno, una
     * versión casera con intercambios aleatorios repetidos). O sea,
     * mezcla los datos de los nodos un montón de veces pa' que quede
     * bien random, como cuando revolvés un mazo de verdad.
     */
    private ListaSimple barajarLista(ListaSimple lista)
    {
        int tamaño = lista.size();

        if(tamaño <= 1)
        {
            return lista;
        }

        Nodo[] nodos = new Nodo[tamaño];
        Nodo actual = lista.getStart();

        for(int i = 0; i < tamaño; i++)
        {
            nodos[i] = actual;
            actual = actual.getSig();
        }

        for(int i = 0; i < tamaño * 10; i++)
        {
            int a = random.nextInt(tamaño);
            int b = random.nextInt(tamaño);

            if(a != b)
            {
                Object temp = nodos[a].getDato();
                nodos[a].setDato(nodos[b].getDato());
                nodos[b].setDato(temp);
            }
        }

        ListaSimple nueva = new ListaSimple();

        for(int i = 0; i < tamaño; i++)
        {
            nueva.insertarNodoPorFinal(nodos[i].getDato());
        }

        return nueva;
    }

    private void cargarCartas(ListaSimple cartas)
    {
        ListaSimple barajadas = barajarLista(cartas);
        Nodo actual = barajadas.getStart();

        while(actual != null)
        {
            colaCartas.Push(actual.getDato());
            actual = actual.getSig();
        }
    }

    private Jugador obtenerJugadorPorIndice(int indice)
    {
        if(indice < 0 || indice >= jugadores.size())
        {
            return null;
        }

        Nodo actual = jugadores.getStart();

        for(int i = 0; i < indice && actual != null; i++)
        {
            actual = actual.getSig();
        }

        return actual == null ? null : (Jugador) actual.getDato();
    }

    private int obtenerValorAtributo(Carta carta, int atributo)
    {
        switch(atributo)
        {
            case 1:
                return carta.getCapacidad();
            case 2:
                return carta.getCaballosFuerza();
            case 3:
                return carta.getVelocidadMaxima();
            default:
                return carta.getCapacidad();
        }
    }

    private String nombreAtributo(int atributo)
    {
        switch(atributo)
        {
            case 1: return "Capacidad";
            case 2: return "Caballos de fuerza";
            case 3: return "Velocidad máxima";
            default: return "";
        }
    }

    private Carta cartaDeJugadorEnMesa(
            ListaSimple jugadoresMesa,
            ListaSimple cartasMesa,
            Jugador buscado)
    {
        Nodo nodoJugador = jugadoresMesa.getStart();
        Nodo nodoCarta = cartasMesa.getStart();

        while(nodoJugador != null && nodoCarta != null)
        {
            Jugador jugador = (Jugador) nodoJugador.getDato();

            if(jugador == buscado)
            {
                return (Carta) nodoCarta.getDato();
            }

            nodoJugador = nodoJugador.getSig();
            nodoCarta = nodoCarta.getSig();
        }

        return null;
    }

    private boolean contieneJugador(ListaSimple lista, Jugador buscado)
    {
        Nodo actual = lista.getStart();

        while(actual != null)
        {
            if(actual.getDato() == buscado)
            {
                return true;
            }

            actual = actual.getSig();
        }

        return false;
    }

    private int seleccionarAtributo(Jugador selector, Carta carta)
    {
        String mensaje = "Seleccione atributo para comparar: \n\n"
                       + "Jugador que elige: " + selector.getAlias() + "\n"
                       + "Carta superior: " + carta + "\n\n"
                       + "1. Capacidad (cc)\n"
                       + "2. Caballos de fuerza\n"
                       + "3. Velocidad máxima";

        String opcion = JOptionPane.showInputDialog(mensaje);

        try
        {
            int opt = Integer.parseInt(opcion);

            if(opt >= 1 && opt <= 3)
            {
                return opt;
            }
        }
        catch(Exception e)
        {
            // Se usa valor por defecto.
        }

        return 1;
    }

    private void repartirCartas()
    {
        for(int i = 0; i < 7; i++)
        {
            Nodo actual = jugadores.getStart();

            while(actual != null)
            {
                if(!colaCartas.IsEmpty())
                {
                    ((Jugador) actual.getDato()).agregarCarta((Carta) colaCartas.Pop());
                }

                actual = actual.getSig();
            }
        }
    }

    private ListaSimple copiarCartasMesa(ListaSimple cartasMesa)
    {
        ListaSimple copia = new ListaSimple();
        Nodo actual = cartasMesa.getStart();

        while(actual != null)
        {
            copia.insertarNodoPorFinal(actual.getDato());
            actual = actual.getSig();
        }

        return copia;
    }

    /**
     * Resuelve empates cuando dos o más jugadores sacaron el mismo
     * valor en el atributo elegido. Van soltando cartas una por una
     * hasta que solo quede uno con el número más alto. Básicamente
     * es un desempate recursivo (con while, no recursión real) donde
     * las cartas que se van usando caen al pozo.
     */
    private Jugador resolverEmpate(ListaSimple empatados, int atributo, ListaSimple pozo)
    {
        ListaSimple empatadosActuales = empatados;

        while(empatadosActuales.size() > 1)
        {
            ListaSimple siguiente = new ListaSimple();
            int mejorValor = Integer.MIN_VALUE;
            Nodo actual = empatadosActuales.getStart();

            while(actual != null)
            {
                Jugador jugador = (Jugador) actual.getDato();

                if(jugador.tieneCartas())
                {
                    Carta carta = jugador.sacarCarta();

                    if(carta != null)
                    {
                        pozo.insertarNodoPorFinal(carta);
                        int valor = obtenerValorAtributo(carta, atributo);

                        if(valor > mejorValor)
                        {
                            mejorValor = valor;
                            siguiente = new ListaSimple();
                            siguiente.insertarNodoPorFinal(jugador);
                        }
                        else if(valor == mejorValor)
                        {
                            siguiente.insertarNodoPorFinal(jugador);
                        }
                    }
                }

                actual = actual.getSig();
            }

            empatadosActuales = siguiente;

            if(empatadosActuales.isEmpty())
            {
                return null;
            }
        }

        return (Jugador) empatadosActuales.getStart().getDato();
    }

    private void agregarCartasAPila(Jugador jugador, ListaSimple pozo)
    {
        Nodo actual = pozo.getStart();

        while(actual != null)
        {
            jugador.agregarCarta((Carta) actual.getDato());
            actual = actual.getSig();
        }
    }

    private void hacerRobarPerdedores(ListaSimple jugadoresActivos, Jugador ganador)
    {
        Nodo actual = jugadoresActivos.getStart();

        while(actual != null)
        {
            Jugador jugador = (Jugador) actual.getDato();

            if(jugador != ganador && !colaCartas.IsEmpty())
            {
                jugador.agregarCarta((Carta) colaCartas.Pop());
            }

            actual = actual.getSig();
        }
    }

    /**
     * Revisa si algún jugador ya alcanzó la cantidad de cartas
     * necesaria pa' ganar la partida (la meta varía según cuántos
     * jugadores haya). Si alguien la cumple, es el ganador final.
     */
    private Jugador verificarGanador()
    {
        Nodo actual = jugadores.getStart();

        while(actual != null)
        {
            Jugador jugador = (Jugador) actual.getDato();

            if(jugador.cantidadCartas() >= cartasParaGanar)
            {
                return jugador;
            }

            actual = actual.getSig();
        }

        return null;
    }

    private boolean hayJugadoresConCartas()
    {
        Nodo actual = jugadores.getStart();

        while(actual != null)
        {
            if(((Jugador) actual.getDato()).tieneCartas())
            {
                return true;
            }

            actual = actual.getSig();
        }

        return false;
    }

    private Jugador ganadorPorCantidadDeCartas()
    {
        Nodo actual = jugadores.getStart();
        Jugador ganador = null;
        int maxCartas = -1;

        while(actual != null)
        {
            Jugador jugador = (Jugador) actual.getDato();

            if(jugador.cantidadCartas() > maxCartas)
            {
                maxCartas = jugador.cantidadCartas();
                ganador = jugador;
            }

            actual = actual.getSig();
        }

        return ganador;
    }

    private void actualizarResultadosFinales(Jugador ganador)
    {
        Nodo actual = jugadores.getStart();

        while(actual != null)
        {
            Jugador jugador = (Jugador) actual.getDato();

            if(jugador == ganador)
            {
                jugador.sumarVictoria();
            }
            else
            {
                jugador.sumarDerrota();
            }

            actual = actual.getSig();
        }
    }

    /**
     * Flujo de una ronda completa:
     * 1. Cada jugador activo pone una carta en la mesa.
     * 2. Se elige al selector (el que escoge atributo este turno).
     * 3. El selector elige qué atributo comparar (cc, HP o velocidad).
     * 4. Se compara entre todos y se define al ganador (o se va a empate).
     * 5. El ganador se lleva todas las cartas del pozo.
     * 6. Los perdedores roban una carta del mazo si queda.
     */
    private void jugarRonda()
    {
        ListaSimple cartasMesa = new ListaSimple();
        ListaSimple jugadoresActivos = new ListaSimple();
        Nodo actual = jugadores.getStart();

        while(actual != null)
        {
            Jugador jugador = (Jugador) actual.getDato();

            if(jugador.tieneCartas())
            {
                Carta carta = jugador.sacarCarta();

                if(carta != null)
                {
                    cartasMesa.insertarNodoPorFinal(carta);
                    jugadoresActivos.insertarNodoPorFinal(jugador);
                }
            }

            actual = actual.getSig();
        }

        if(cartasMesa.isEmpty())
        {
            JOptionPane.showMessageDialog(null, "No hay cartas disponibles.");
            return;
        }

        Jugador selector = obtenerJugadorPorIndice(indiceSelector % jugadores.size());

        if(selector == null || !contieneJugador(jugadoresActivos, selector))
        {
            boolean encontrado = false;
            for(int i = 1; i < jugadores.size(); i++)
            {
                Jugador alt = obtenerJugadorPorIndice((indiceSelector + i) % jugadores.size());
                if(alt != null && contieneJugador(jugadoresActivos, alt))
                {
                    selector = alt;
                    encontrado = true;
                    break;
                }
            }

            if(!encontrado)
            {
                selector = (Jugador) jugadoresActivos.getStart().getDato();
            }
        }

        Carta cartaSuperior = selector.verCartaSuperior();

        StringBuilder mensaje = new StringBuilder("=== RONDA ").append(rondasJugadas + 1).append(" ===\n\n");
        actual = jugadoresActivos.getStart();
        Nodo actualCarta = cartasMesa.getStart();

        while(actual != null && actualCarta != null)
        {
            Jugador jugador = (Jugador) actual.getDato();
            Carta carta = (Carta) actualCarta.getDato();

            mensaje.append(jugador.getAlias())
                   .append("\n")
                   .append(carta)
                   .append("\n\n");

            actual = actual.getSig();
            actualCarta = actualCarta.getSig();
        }

        JOptionPane.showMessageDialog(null, mensaje.toString());

        String msgSelector = "Es tu turno de elegir atributo, "
                           + selector.getAlias()
                           + "\n\nTu carta superior:\n";

        if(cartaSuperior != null)
        {
            msgSelector += cartaSuperior.getMarca()
                         + "\nCapacidad: " + cartaSuperior.getCapacidad()
                         + "\nHP: " + cartaSuperior.getCaballosFuerza()
                         + "\nVelocidad: " + cartaSuperior.getVelocidadMaxima()
                         + "\n";
        }
        else
        {
            msgSelector += "(sin cartas)\n";
        }

        int atributo;

        if(selector.esBot())
        {
            atributo = selector.seleccionarAtributoAutomatico();
            JOptionPane.showMessageDialog(
                    null,
                    selector.getAlias() + " (bot) eligió: " + nombreAtributo(atributo)
            );
        }
        else
        {
            JOptionPane.showMessageDialog(null, msgSelector);
            atributo = seleccionarAtributo(selector, cartaSuperior != null ? cartaSuperior : (Carta) cartasMesa.getStart().getDato());
        }
        ListaSimple pozo = copiarCartasMesa(cartasMesa);

        int mayor = Integer.MIN_VALUE;
        ListaSimple empatados = new ListaSimple();
        actual = jugadoresActivos.getStart();
        actualCarta = cartasMesa.getStart();

        while(actual != null && actualCarta != null)
        {
            Jugador jugador = (Jugador) actual.getDato();
            Carta carta = (Carta) actualCarta.getDato();
            int valor = obtenerValorAtributo(carta, atributo);

            if(valor > mayor)
            {
                mayor = valor;
                empatados = new ListaSimple();
                empatados.insertarNodoPorFinal(jugador);
            }
            else if(valor == mayor)
            {
                empatados.insertarNodoPorFinal(jugador);
            }

            actual = actual.getSig();
            actualCarta = actualCarta.getSig();
        }

        Jugador ganador = empatados.isEmpty() ? null : resolverEmpate(empatados, atributo, pozo);

        if(ganador != null)
        {
            agregarCartasAPila(ganador, pozo);
            hacerRobarPerdedores(jugadoresActivos, ganador);

            JOptionPane.showMessageDialog(
                    null,
                    "Ganó la ronda: " + ganador.getAlias() + "\nAtributo comparado: " + atributo
            );
        }

        rondasJugadas++;
        indiceSelector = (indiceSelector + 1) % jugadores.size();
    }

    /**
     * Bucle principal del juego. Mientras no haya ganador y queden
     * cartas, sigue llamando a jugarRonda(). Si alguien llega a la
     * meta de cartas, se declara ganador. Si se acaban las cartas,
     * gana el que más tenga. Al final muestra un resumen de la partida.
     */
    public void jugar()
    {
        JOptionPane.showMessageDialog(null, "Iniciando partida con " + jugadores.size() + " jugadores.");

        while(true)
        {
            Jugador ganador = verificarGanador();

            if(ganador != null)
            {
                actualizarResultadosFinales(ganador);
                JOptionPane.showMessageDialog(
                        null,
                        "GANADOR FINAL\n\n" + ganador.getAlias() + "\nCartas: " + ganador.cantidadCartas()
                );
                break;
            }

            if(!hayJugadoresConCartas())
            {
                Jugador ganadorPorCantidad = ganadorPorCantidadDeCartas();

                if(ganadorPorCantidad != null)
                {
                    actualizarResultadosFinales(ganadorPorCantidad);
                    JOptionPane.showMessageDialog(
                            null,
                            "La partida terminó por falta de cartas.\nGanador: " + ganadorPorCantidad.getAlias()
                    );
                }
                else
                {
                    JOptionPane.showMessageDialog(null, "Juego terminado. No quedan cartas.");
                }

                break;
            }

            jugarRonda();
        }

        String resumen = "=== RESUMEN DE LA PARTIDA ===\n"
                       + "Rondas jugadas: " + rondasJugadas + "\n";

        Nodo actual = jugadores.getStart();

        while(actual != null)
        {
            Jugador jugador = (Jugador) actual.getDato();
            resumen += jugador.getAlias() + " -> V: " + jugador.getVictorias() + " D: " + jugador.getDerrotas() + "\n";
            actual = actual.getSig();
        }

        JOptionPane.showMessageDialog(null, resumen);
    }
}
