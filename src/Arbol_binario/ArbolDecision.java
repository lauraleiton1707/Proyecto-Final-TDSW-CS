package Arbol_binario;

import CARTA.Carta;
import colas.Colas;



public class ArbolDecision {
    public NodoPregunta raiz;

    public ArbolDecision() {
        raiz = null;
    }

    public void setRaiz(NodoPregunta nodo) {
        raiz = nodo;
    }

    // ejemplo de evaluacion simple 
    public boolean evaluarPregunta(Carta carta, String pregunta) {
        // preguntas simples: "poder>80", "tipoDebil"
        if (pregunta.equals("poder>80")) return carta.getPoder() > 80;
        if (pregunta.equals("tipoDebil")) {
            String t = carta.getTipo().toLowerCase();
            return t.equals("agua") || t.equals("tierra");
        }
        return false;
    }

    // metodo demo para elegir carta 
    public Carta elegirCartaBasica(Carta cartaOponente, Colas mazoCPU) {
        // si carta oponente >80, sacrificar debil
        if (cartaOponente.getPoder() > 80) {
            Carta c = mazoCPU.extraerMejorPorPoder(false);
            if (c != null) return c;
        }
        // si no, jugar fuerte
        Carta fuerte = mazoCPU.extraerMejorPorPoder(true);
        if (fuerte != null) return fuerte;
        return mazoCPU.desencolar();
    }
}
