package pila;

import CARTA.Carta;

public class Pila {
    private NodoPila cima;
    private int tam;

    public Pila() {
        cima = null;
        tam = 0;
    }

    public void apilar(Carta c) {
        NodoPila n = new NodoPila(c);
        n.siguiente = cima;
        cima = n;
        tam++;
    }

    public Carta desapilar() {
        if (cima == null) return null;
        Carta c = cima.carta;
        cima = cima.siguiente;
        tam--;
        return c;
    }

    public Carta peek() {
        return cima != null ? cima.carta : null;
    }

    public boolean estaVacia() { return cima == null; }

    public int tamano() { return tam; }
}
