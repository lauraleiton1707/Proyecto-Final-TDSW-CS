package juego;

import java.util.Scanner;
import java.util.Random;

import CARTA.Carta;
import CARTA.GeneradoCartas;
import Lista.ListaEnlazada;
import colas.Colas;
import jugador.Jugador;
import Tabla_hash.TablaHash;
import pila.Pila;
import Arbol_binario.ArbolDecision;
import util.Combatidor;

/**
 * Juego.java
 * Clase principal que ejecuta Batalla de Poderes con:
 * - jugador que ve sus cartas y elige cual tirar
 * - CPU que decide usando ArbolDecision (estrategia)
 * - uso de Cola, Pila, ListaEnlazada, TablaHash
 *
 */
public class Juego {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Bienvenido a Batalla de Poderes");
        System.out.print("Ingrese su nombre: ");
        String nombre = teclado.nextLine().trim();
        if (nombre.isEmpty()) nombre = "Jugador";

        // crear baraja principal 
        ListaEnlazada baraja = GeneradoCartas.crearBarajaEstandar();

        // crear jugadores
        Jugador jugador = new Jugador(nombre);
        Jugador cpu = new Jugador("CPU");

        // repartir: 10 cartas cada uno 
        int cartasPorJugador = 10;
        for (int i = 0; i < cartasPorJugador; i++) {
            Carta c1 = baraja.quitarAleatoria();
            Carta c2 = baraja.quitarAleatoria();
            if (c1 != null) jugador.getMazo().encolar(c1);
            if (c2 != null) cpu.getMazo().encolar(c2);
        }

        System.out.println("\nSe reparten cartas...");
        System.out.println("Tu mazo tiene " + jugador.getMazo().tamano() + " cartas.");
        System.out.println("El oponente CPU tambien tiene " + cpu.getMazo().tamano() + " cartas.\n");

        // cementerios (pilas)
        Pila cementerioJugador = jugador.getCementerio();
        Pila cementerioCPU = cpu.getCementerio();
 
        // tabla hash para estado
        TablaHash tabla = new TablaHash(50);
        tabla.guardar(jugador.getNombre(), "cartasJugadas:0;cartasGanadas:0;poderAcumulado:0;rondasGanadas:0");
        tabla.guardar("CPU", "cartasJugadas:0;cartasGanadas:0;poderAcumulado:0;rondasGanadas:0");

        // arbol de decision para la CPU 
        ArbolDecision arbolCPU = new ArbolDecision();

        int ronda = 1;
        int maxRondas = 100; 
        while (ronda <= maxRondas && !jugador.getMazo().estaVacia() && !cpu.getMazo().estaVacia()) {
            System.out.println("--- Ronda " + ronda + " ---");

            // 1) El jugador puede ver sus cartas y elegir una por numero
            Carta cartaJugador = elegirCartaJugadorPorNumero(jugador, teclado);
            if (cartaJugador == null) {
                System.out.println("No se eligio ninguna carta. Fin del juego.");
                break;
            }
            System.out.println(jugador.getNombre() + " juega: \"" + cartaJugador.getNombre() + "\" " + cartaJugador.icono() + " - Poder: " + cartaJugador.getPoder());

            // 2) La CPU elige usando el arbol de decision (opcion A)
            Carta cartaCPU = arbolCPU.elegirCartaBasica(cartaJugador, cpu.getMazo());
            if (cartaCPU == null) {
                System.out.println("CPU no tiene cartas. Fin del juego.");
                break;
            }
            System.out.println("CPU juega: \"" + cartaCPU.getNombre() + "\" " + cartaCPU.icono() + " - Poder: " + cartaCPU.getPoder() + "\n");

            // 3) Resolver combate con Combatidor
            int resultado = Combatidor.resolver(cartaJugador, cartaCPU);
            if (resultado > 0) {
                System.out.println("Ganadora de la ronda: " + jugador.getNombre() + " 🎉\n");
                // mejora minima (+1 o +2 aleatorio) y volver al final del mazo
                int mejora = rand.nextInt(2) + 1; 
                cartaJugador.setPoder(Math.min(100, cartaJugador.getPoder() + mejora));
                jugador.getMazo().encolar(cartaJugador);

                // perdedora al cementerio
                cementerioCPU.apilar(cartaCPU);

                // anotar victoria en jugador
                jugador.anotarVictoria();

                // actualizar tabla: jugador gano la ronda
                actualizarRegistroCompleto(tabla, jugador.getNombre(), cartaJugador, true);

                // CPU registro 
                actualizarRegistroCompleto(tabla, "CPU", cartaCPU, false);

            } else if (resultado < 0) {
                System.out.println("Ganador de la ronda: CPU 💥\n");
                int mejora = rand.nextInt(2) + 1;
                cartaCPU.setPoder(Math.min(100, cartaCPU.getPoder() + mejora));
                cpu.getMazo().encolar(cartaCPU);

                cementerioJugador.apilar(cartaJugador);

                cpu.anotarVictoria();

                actualizarRegistroCompleto(tabla, "CPU", cartaCPU, true);
                actualizarRegistroCompleto(tabla, jugador.getNombre(), cartaJugador, false);

            } else {
                System.out.println("La ronda termina en empate. Ambas cartas van al cementerio.\n");
                cementerioJugador.apilar(cartaJugador);
                cementerioCPU.apilar(cartaCPU);

                // actualizar registros sin ganadores
                actualizarRegistroCompleto(tabla, jugador.getNombre(), cartaJugador, false);
                actualizarRegistroCompleto(tabla, "CPU", cartaCPU, false);
            }

            // Mostrar estado rapido
            System.out.println("Estado parcial: " + jugador.getNombre() + " rondas ganadas = " + jugador.getRondasGanadas() +
                                " | CPU rondas ganadas = " + cpu.getRondasGanadas());
            System.out.println();

            ronda++;
        }

        // Mostrar cementerio del jugador
        System.out.println("--- Cartas derrotadas de " + jugador.getNombre() + " ---");
        if (!cementerioJugador.estaVacia()) {
            System.out.println("Top: \"" + cementerioJugador.peek().getNombre() + "\"");
        } else {
            System.out.println("No hay cartas derrotadas.");
        }
        System.out.println();

        // Estadisticas finales
        System.out.println("--- Estadisticas Finales ---");
        System.out.println(jugador.getNombre() + ": " + jugador.getRondasGanadas() + " rondas ganadas");
        System.out.println("CPU: " + cpu.getRondasGanadas() + " rondas ganadas\n");

        // Mostrar registro de tabla hash 
        System.out.println("--- Registro (TablaHash) ---");
        System.out.println(jugador.getNombre() + " -> " + tabla.obtener(jugador.getNombre()));
        System.out.println("CPU -> " + tabla.obtener("CPU"));
        System.out.println();

        if (jugador.getRondasGanadas() > cpu.getRondasGanadas()) {
            System.out.println( jugador.getNombre() + " gana la partida");
        } else if (jugador.getRondasGanadas() < cpu.getRondasGanadas()) {
            System.out.println("CPU gana la partida");
        } else {
            System.out.println("La partida termina en empate");
        }
    }

    /**
     * Muestra las cartas que tiene el jugador en su cola y permite elegir por numero.
     * Usa Cola.toArray() y Cola.extraerEnIndex para mantener integridad de la cola.
     */
    private static Carta elegirCartaJugadorPorNumero(Jugador jugador, Scanner teclado) {
        Colas mazo = jugador.getMazo();

        if (mazo.estaVacia()) return null;

        // convertir cola a array para mostrar enumerado
        Carta[] arr = mazo.toArray();
        System.out.println("=== Tus cartas ===");
        for (int i = 0; i < arr.length; i++) {
            Carta c = arr[i];
            System.out.println((i + 1) + ". " + c.getNombre() + " | Tipo: " + c.getTipo() + " | Poder: " + c.getPoder());
        }

        int opcion = -1;
        while (true) {
            System.out.print("Elige el numero de la carta que quieres jugar (1-" + arr.length + "): ");
            try {
                opcion = Integer.parseInt(teclado.nextLine().trim());
            } catch (Exception e) {
                opcion = -1;
            }
            if (opcion >= 1 && opcion <= arr.length) break;
            System.out.println("Opcion invalida. Intenta otra vez");
        }

        // extraer la carta elegida de la cola (extraerEnIndex usa 0-based)
        Carta elegida = mazo.extraerEnIndex(opcion - 1);
        return elegida;
    }

    /**
     * Actualiza el registro en la tabla hash con los campos:
     * cartasJugadas, cartasGanadas, poderAcumulado, rondasGanadas
     * formato texto: cartasJugadas:x;cartasGanadas:y;poderAcumulado:z;rondasGanadas:w
     *
     * Si gano==true, incrementa cartasGanadas y rondasGanadas (rondasGanadas se suma 1 por victoria).
     * Siempre incrementa cartasJugadas y suma poderAcumulado con el poder de la carta.
     */
    private static void actualizarRegistroCompleto(TablaHash tabla, String clave, Carta carta, boolean gano) {
        String registro = tabla.obtener(clave);
        int cartasJugadas = 0;
        int cartasGanadas = 0;
        int poderAcumulado = 0;
        int rondasGanadas = 0;

        if (registro != null && registro.contains("cartasJugadas:")) {
            try {
                String[] partes = registro.split(";");
                for (String p : partes) {
                    if (p.startsWith("cartasJugadas:")) cartasJugadas = Integer.parseInt(p.substring("cartasJugadas:".length()));
                    if (p.startsWith("cartasGanadas:")) cartasGanadas = Integer.parseInt(p.substring("cartasGanadas:".length()));
                    if (p.startsWith("poderAcumulado:")) poderAcumulado = Integer.parseInt(p.substring("poderAcumulado:".length()));
                    if (p.startsWith("rondasGanadas:")) rondasGanadas = Integer.parseInt(p.substring("rondasGanadas:".length()));
                }
            } catch (Exception e) {
                cartasJugadas = cartasGanadas = poderAcumulado = rondasGanadas = 0;
            }
        }

        cartasJugadas++;
        if (gano) {
            cartasGanadas++;
            rondasGanadas++; // asumimos 1 ronda ganada por victoria en la ronda actual
        }
        if (carta != null) poderAcumulado += carta.getPoder();

        String nuevo = "cartasJugadas:" + cartasJugadas +
                       ";cartasGanadas:" + cartasGanadas +
                       ";poderAcumulado:" + poderAcumulado +
                       ";rondasGanadas:" + rondasGanadas;
        tabla.guardar(clave, nuevo);
    }
}
