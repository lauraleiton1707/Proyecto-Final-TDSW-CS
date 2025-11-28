package Lista;

import CARTA.Carta;

public class NodoLista {
    public Carta carta;
    public NodoLista siguiente;

    public NodoLista(Carta carta) {
        this.carta = carta;
        this.siguiente = null;
    }
}
