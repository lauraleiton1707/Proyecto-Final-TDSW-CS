package cpu;

import CARTA.Carta;
import colas.Colas;
import util.Combatidor;

/*
 Minimax simplificado:
 - Para cada carta posible en el mazo CPU, simulamos el enfrentamiento contra la carta del jugador.
 - Calculamos una heuristica:
     heur = valor_inmediato + (valor_conservacion)
 - valor_inmediato: +10 si gana, 0 empate, -10 si pierde
 - valor_conservacion: penaliza usar cartas muy fuertes (porque las pierdes para rondas futuras)
 - tambien considera la mejora que obtendria la carta CPU si gana (+1/+2),
   y calcula un pequeno beneficio futuro por eso.
 - selecciona la carta con mayor heuristica.
 Nota: la extraccion de la carta seleccionada modifica la cola (se retira esa carta).
*/
public class CPU {

    public static Carta elegirCartaMinimax(Carta cartaJugador, Colas mazoCPU) {
        if (mazoCPU.estaVacia()) return null;

        // si mazo muy pequeño, devolver frente
        if (mazoCPU.tamano() <= 2) return mazoCPU.desencolar();

        Carta[] arr = mazoCPU.toArray();
        double mejorScore = Double.NEGATIVE_INFINITY;
        int mejorIndex = 0;

        for (int i = 0; i < arr.length; i++) {
            Carta candidato = arr[i];
            int resultado = Combatidor.resolver(candidato, cartaJugador); // 1 gana, -1 pierde, 0 empate

            double valorInmediato = 0;
            if (resultado > 0) valorInmediato = 10;
            else if (resultado < 0) valorInmediato = -10;
            else valorInmediato = 0;

            // beneficio por posible mejora despues de victoria
            int mejora = (candidato.getPoder() < 70) ? 1 : 2;
            double beneficioMejora = (resultado > 0) ? (mejora * 0.5) : 0;

            // penalizar usar carta muy fuerte 
            double penalizacionConservacion = candidato.getPoder() * 0.05; // cuanto mayor, mayor la penalizacion

            // small bonus si cand tiene ventaja de tipo
            double bonusTipo = Combatidor.esMasFuerte(candidato.getTipo(), cartaJugador.getTipo()) ? 2 : 0;

            double heur = valorInmediato + beneficioMejora + bonusTipo - penalizacionConservacion;

            // ligera consideracion del promedio del mazo: preferir usar cartas levemente por encima del promedio si se espera ganar
            double promedio = promedioPoder(arr);
            double ajustePromedio = (candidato.getPoder() - promedio) * 0.02;
            heur += ajustePromedio;

            if (heur > mejorScore) {
                mejorScore = heur;
                mejorIndex = i;
            }
        }

        // Extraer la carta en mejorIndex de la cola 
        Carta elegida = mazoCPU.extraerEnIndex(mejorIndex);
        return elegida;
    }

    private static double promedioPoder(Carta[] arr) {
        if (arr.length == 0) return 0;
        double s = 0;
        for (Carta c : arr) s += c.getPoder();
        return s / arr.length;
    }
}
