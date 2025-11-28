package Lista;

import CARTA.Carta;
import java.util.Random;

public class ListaEnlazada {
    private NodoLista cabeza;
    private NodoLista cola;
    private int tam;
    private Random rand = new Random();

    public ListaEnlazada() {
        cabeza = null;
        cola = null;
        tam = 0;
    }

    // agregar al final en O(1)
    public void agregar(Carta carta) {
        NodoLista n = new NodoLista(carta);
        if (cabeza == null) {
            cabeza = cola = n;
        } else {
            cola.siguiente = n;
            cola = n;
        }
        tam++;
    }

    public int tamano() { return tam; }

    // obtener carta en indice
    public Carta obtener(int idx) {
        if (idx < 0 || idx >= tam) return null;
        NodoLista cur = cabeza;
        int i = 0;
        while (cur != null) {
            if (i == idx) return cur.carta;
            cur = cur.siguiente;
            i++;
        }
        return null;
    }

    // eliminar y devolver una carta aleatoria
    public Carta quitarAleatoria() {
        if (tam == 0) return null;
        int idx = rand.nextInt(tam);
        if (idx == 0) {
            Carta c = cabeza.carta;
            cabeza = cabeza.siguiente;
            if (cabeza == null) cola = null;
            tam--;
            return c;
        }
        NodoLista prev = cabeza;
        for (int i = 0; i < idx - 1; i++) prev = prev.siguiente;
        NodoLista target = prev.siguiente;
        prev.siguiente = target.siguiente;
        if (target == cola) cola = prev;
        tam--;
        return target.carta;
    }
}
