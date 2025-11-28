package Tabla_hash;

// implementacion simple con arreglos paralelos
public class TablaHash {
    private String[] claves;
    private String[] valores;
    private boolean[] ocupados;

    public TablaHash(int tam) {
        claves = new String[tam];
        valores = new String[tam];
        ocupados = new boolean[tam];
    }

    private int hash(String clave) {
        int suma = 0;
        for (int i = 0; i < clave.length(); i++) suma += clave.charAt(i);
        return Math.abs(suma) % claves.length;
    }

    public void guardar(String clave, String valor) {
        int pos = hash(clave);
        while (ocupados[pos]) {
            if (claves[pos].equals(clave)) {
                valores[pos] = valor;
                return;
            }
            pos = (pos + 1) % claves.length;
        }
        claves[pos] = clave;
        valores[pos] = valor;
        ocupados[pos] = true;
    }

    public String obtener(String clave) {
        int pos = hash(clave);
        int inicio = pos;
        while (ocupados[pos]) {
            if (claves[pos].equals(clave)) return valores[pos];
            pos = (pos + 1) % claves.length;
            if (pos == inicio) break;
        }
        return null;
    }
}
