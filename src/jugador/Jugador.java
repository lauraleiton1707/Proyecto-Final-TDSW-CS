package jugador;

import CARTA.Carta;
import colas.Colas;
import pila.Pila;

public class Jugador {
    private String nombre;
    private Colas mazo;
    private Pila cementerio;
    private int rondasGanadas;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mazo = new Colas();
        this.cementerio = new Pila();
        this.rondasGanadas = 0;
    }

    public String getNombre() { return nombre; }
    public Colas getMazo() { return mazo; }
    public Pila getCementerio() { return cementerio; }

    public void anotarVictoria() { rondasGanadas++; }
    public int getRondasGanadas() { return rondasGanadas; }

    
    public void recibirCarta(Carta c) { mazo.encolar(c); }
    public Carta sacarCartaFrente() { return mazo.desencolar(); }
}
