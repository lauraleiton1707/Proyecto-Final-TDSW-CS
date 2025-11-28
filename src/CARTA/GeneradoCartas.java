package CARTA;

import Lista.ListaEnlazada;
import java.util.Random;

public class GeneradoCartas {
    // crea una baraja de 40 cartas 
    public static ListaEnlazada crearBarajaEstandar() {
        ListaEnlazada lista = new ListaEnlazada();
        String[] tipos = {"Fuego","Agua","Tierra","Aire"};
        Random r = new Random(1234);
        int total = 40;
        for (int i = 0; i < total; i++) {
            String tipo = tipos[i % tipos.length];
            String nombre = tipo + " " + (i+1);
            int poder = 30 + r.nextInt(71);
            Carta c = new Carta(nombre, tipo, poder);
            lista.agregar(c);
        }
        return lista;
    }
}
