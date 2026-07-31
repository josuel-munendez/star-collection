package com.mycompany.finall;

// Cada jugador tiene un código, un alias pa' identificarse,
// un registro de victorias/derrotas, rachas consecutivas,
// y una pila de cartas que representa su mano durante la partida.
// La pila es LIFO: la última carta que recibe es la primera
// que juega, como un mazo de verdad.
// Si esBot=true significa que es controlado por la CPU.
// Si esInvitado=true significa que no se guarda en archivo.
public class Jugador
{
    private int codigo;
    private String alias;
    private int victorias;
    private int derrotas;
    private int rachaVictorias;
    private int rachaDerrotas;
    private int maxRachaVictorias;
    private int maxRachaDerrotas;
    private boolean bot;
    private boolean invitado;
    private Pila pilaCartas;

    public Jugador(int codigo, String alias, int maxCartas, boolean bot, boolean invitado)
    {
        this.codigo = codigo;
        this.alias = alias;
        this.victorias = 0;
        this.derrotas = 0;
        this.rachaVictorias = 0;
        this.rachaDerrotas = 0;
        this.maxRachaVictorias = 0;
        this.maxRachaDerrotas = 0;
        this.bot = bot;
        this.invitado = invitado;
        this.pilaCartas = new Pila(maxCartas);
    }

    public Jugador(int codigo, String alias, int maxCartas)
    {
        this(codigo, alias, maxCartas, false, false);
    }

    public int getCodigo() { return codigo; }
    public String getAlias() { return alias; }
    public int getVictorias() { return victorias; }
    public int getDerrotas() { return derrotas; }
    public int getRachaVictorias() { return rachaVictorias; }
    public int getRachaDerrotas() { return rachaDerrotas; }
    public int getMaxRachaVictorias() { return maxRachaVictorias; }
    public int getMaxRachaDerrotas() { return maxRachaDerrotas; }
    public boolean esBot() { return bot; }
    public boolean esInvitado() { return invitado; }

    public void setCodigo(int codigo) { this.codigo = codigo; }
    public void setAlias(String alias) { this.alias = alias; }
    public void setVictorias(int victorias) { this.victorias = victorias; }
    public void setDerrotas(int derrotas) { this.derrotas = derrotas; }
    public void setBot(boolean bot) { this.bot = bot; }
    public void setInvitado(boolean invitado) { this.invitado = invitado; }
    public void setPilaCartas(Pila pilaCartas) { this.pilaCartas = pilaCartas; }
    public void setRachaVictorias(int rv) { this.rachaVictorias = rv; }
    public void setRachaDerrotas(int rd) { this.rachaDerrotas = rd; }
    public void setMaxRachaVictorias(int mrv) { this.maxRachaVictorias = mrv; }
    public void setMaxRachaDerrotas(int mrd) { this.maxRachaDerrotas = mrd; }

    public void agregarCarta(Carta carta) { pilaCartas.Push(carta); }

    public Carta sacarCarta()
    {
        if(!pilaCartas.IsEmpty())
            return (Carta) pilaCartas.Pop();
        return null;
    }

    public Carta verCartaSuperior()
    {
        if(!pilaCartas.IsEmpty())
            return (Carta) pilaCartas.Peek();
        return null;
    }

    public boolean tieneCartas() { return !pilaCartas.IsEmpty(); }
    public int cantidadCartas() { return pilaCartas.getSize(); }
    public Pila getPilaCartas() { return pilaCartas; }

    public void sumarVictoria()
    {
        victorias++;
        rachaVictorias++;
        rachaDerrotas = 0;
        if(rachaVictorias > maxRachaVictorias)
            maxRachaVictorias = rachaVictorias;
    }

    public void sumarDerrota()
    {
        derrotas++;
        rachaDerrotas++;
        rachaVictorias = 0;
        if(rachaDerrotas > maxRachaDerrotas)
            maxRachaDerrotas = rachaDerrotas;
    }

    public void reiniciarRachas()
    {
        rachaVictorias = 0;
        rachaDerrotas = 0;
    }

    public void reiniciarPilaCartas(int maxCartas)
    {
        this.pilaCartas = new Pila(maxCartas);
    }

    public int seleccionarAtributoAutomatico()
    {
        Carta c = verCartaSuperior();
        if(c == null) return 1;

        int cap = c.getCapacidad();
        int hp = c.getCaballosFuerza();
        int vel = c.getVelocidadMaxima();

        if(hp >= cap && hp >= vel) return 2;
        if(vel >= cap && vel >= hp) return 3;
        return 1;
    }

    @Override
    public String toString()
    {
        return codigo + "|" + alias + "|" + victorias + "|" + derrotas
             + "|" + rachaVictorias + "|" + rachaDerrotas
             + "|" + maxRachaVictorias + "|" + maxRachaDerrotas;
    }
}
