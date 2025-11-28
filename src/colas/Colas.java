package colas;

import CARTA.Carta;

public class Colas {
    private NodoCola frente;
    private NodoCola fin;
    private int tam;

    public Colas() {
        frente = null;
        fin = null;
        tam = 0;
    }

    public void encolar(Carta c) {
        NodoCola n = new NodoCola(c);
        if (frente == null) {
            frente = fin = n;
        } else {
            fin.siguiente = n;
            fin = n;
        }
        tam++;
    }

    public Carta desencolar() {
        if (frente == null) return null;
        Carta c = frente.carta;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        tam--;
        return c;
    }

    public Carta peek() {
        return frente != null ? frente.carta : null;
    }

    public boolean estaVacia() { return frente == null; }

    public int tamano() { return tam; }

    // extrae y devuelve la carta en la posicion 
    public Carta extraerEnIndex(int index) {
        if (index < 0 || index >= tam || frente == null) return null;
        if (index == 0) return desencolar();
        NodoCola cur = frente;
        NodoCola prev = null;
        int i = 0;
        while (cur != null && i < index) {
            prev = cur;
            cur = cur.siguiente;
            i++;
        }
        if (cur == null) return null;
        prev.siguiente = cur.siguiente;
        if (cur == fin) fin = prev;
        tam--;
        return cur.carta;
    }

    // buscar y extraer la carta de mayor poder; si max==true busca mayor, si false busca menor
    public Carta extraerMejorPorPoder(boolean max) {
        if (frente == null) return null;
        NodoCola cur = frente;
        NodoCola prev = null;
        NodoCola bestPrev = null;
        NodoCola bestNode = frente;
        while (cur != null) {
            if (max) {
                if (cur.carta.getPoder() > bestNode.carta.getPoder()) {
                    bestNode = cur;
                    bestPrev = prev;
                }
            } else {
                if (cur.carta.getPoder() < bestNode.carta.getPoder()) {
                    bestNode = cur;
                    bestPrev = prev;
                }
            }
            prev = cur;
            cur = cur.siguiente;
        }
        // extraer bestNode
        if (bestPrev == null) { 
            return desencolar();
        } else {
            bestPrev.siguiente = bestNode.siguiente;
            if (bestNode == fin) fin = bestPrev;
            tam--;
            return bestNode.carta;
        }
    }

    // convierte a array simple de cartas sin modificar 
    public Carta[] toArray() {
        Carta[] arr = new Carta[tam];
        NodoCola cur = frente;
        int i = 0;
        while (cur != null) {
            arr[i++] = cur.carta;
            cur = cur.siguiente;
        }
        return arr;
    }
}
