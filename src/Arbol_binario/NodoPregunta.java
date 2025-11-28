package Arbol_binario;

public class NodoPregunta {
    public String pregunta; 
    public NodoPregunta izquierda;
    public NodoPregunta derecha;

    public NodoPregunta(String pregunta) {
        this.pregunta = pregunta;
        this.izquierda = null;
        this.derecha = null;
    }
}
