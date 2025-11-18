// Archivo: src/main/java/TangenteHiperbolica.java

public class TangenteHiperbolica extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.tanh(valor);
    }
    
    @Override
    public String getNombre() {
        return "tanh";
    }
}
