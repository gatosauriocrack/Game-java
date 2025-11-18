// Archivo: src/main/java/LogaritmoBase10.java

public class LogaritmoBase10 extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.log10(valor);
    }
    
    @Override
    public String getNombre() {
        return "log";
    }
}
