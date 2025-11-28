package util;

import CARTA.Carta;

public class Combatidor {
    // compara dos cartas: retorna 1 si a gana -1 si b gana 0 empate
    public static int resolver(Carta a, Carta b) {
        int scoreA = a.getPoder();
        int scoreB = b.getPoder();

        if (esMasFuerte(a.getTipo(), b.getTipo())) scoreA += 10;
        if (esMasFuerte(b.getTipo(), a.getTipo())) scoreB += 10;

        if (scoreA > scoreB) return 1;
        if (scoreB > scoreA) return -1;
        return 0;
    }

    public static boolean esMasFuerte(String t1, String t2) {
        t1 = t1.toLowerCase();
        t2 = t2.toLowerCase();
        if (t1.equals("fuego") && t2.equals("tierra")) return true;
        if (t1.equals("tierra") && t2.equals("aire")) return true;
        if (t1.equals("aire") && t2.equals("agua")) return true;
        if (t1.equals("agua") && t2.equals("fuego")) return true;
        return false;
    }
}
