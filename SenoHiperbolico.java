// Archivo: src/main/java/SenoHiperbolico.java

public class SenoHiperbolico extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.sinh(valor);
    }

    @Override
    public String getNombre() {
        return "sinh";
    }
}
