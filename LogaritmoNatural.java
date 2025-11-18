// Archivo: src/main/java/LogaritmoNatural.java

public class LogaritmoNatural extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.log(valor);
    }

    @Override
    public String getNombre() {
        return "ln";
    }
}
