package CARTA;

public class Carta {
    private String nombre;
    private String tipo; 
    private int poder;   

    public Carta(String nombre, String tipo, int poder) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.poder = poder;
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getPoder() { return poder; }

    public void setPoder(int poder) {
        this.poder = Math.max(1, Math.min(100, poder));
    }

    // mejora leve cuando gana 
    public void mejorarDespuesDeVictoria() {
        int p = this.poder;
        if (p < 70) p += 1;
        else p += 2;
        if (p > 100) p = 100;
        setPoder(p);
    }

    public String icono() {
        String t = tipo.toLowerCase();
        if (t.equals("fuego")) return "🔥";
        if (t.equals("agua")) return "💧";
        if (t.equals("tierra")) return "🌲";
        if (t.equals("aire")) return "🌪️️";
        return "";
    }

    @Override
    public String toString() {
        return nombre + " - Tipo: " + tipo + " - Poder: " + poder;
    }
}
