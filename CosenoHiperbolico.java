// Archivo: src/main/java/CosenoHiperbolico.java

public class CosenoHiperbolico extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.cosh(valor);
    }
    
    @Override
    public String getNombre() {
        return "cosh";
    }
}
