package com.mycompany.finall;

/**
 * Representa una carta de auto pa'l juego Star Collection.
 * Cada carta tiene los datos clave del carro: marca, cilindraje,
 * tipo de motor, caballos y velocidad. Básicamente la ficha técnica
 * con la que vamos a comparar atributos en cada ronda.
 */
public class Carta
{
    private String marca;
    private int capacidad;
    private String motor;
    private int caballosFuerza;
    private int velocidadMaxima;

    public Carta(String marca,
                 int capacidad,
                 String motor,
                 int caballosFuerza,
                 int velocidadMaxima)
    {
        this.marca = marca;
        this.capacidad = capacidad;
        this.motor = motor;
        this.caballosFuerza = caballosFuerza;
        this.velocidadMaxima = velocidadMaxima;
    }

    public String getMarca()
    {
        return marca;
    }

    public int getCapacidad()
    {
        return capacidad;
    }

    public String getMotor()
    {
        return motor;
    }

    public int getCaballosFuerza()
    {
        return caballosFuerza;
    }

    public int getVelocidadMaxima()
    {
        return velocidadMaxima;
    }
    
    @Override
    public String toString() {
        return marca + " | " + capacidad + "cc | " + motor + " | " + 
                caballosFuerza + " HP | " + velocidadMaxima + " km/h";
    }
}
