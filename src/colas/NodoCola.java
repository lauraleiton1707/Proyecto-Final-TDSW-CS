package colas;

import CARTA.Carta;

public class NodoCola {
    public Carta carta;
    public NodoCola siguiente;

    public NodoCola(Carta carta) {
        this.carta = carta;
        this.siguiente = null;
    }
}
