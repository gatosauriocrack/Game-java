// Archivo: src/main/java/ArcoSeno.java

public class ArcoSeno extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.toDegrees(Math.asin(valor));
    }
    
    @Override
    public String getNombre() {
        return "asin";
    }
}
