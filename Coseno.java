// Archivo: src/main/java/Coseno.java

public class Coseno extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.cos(Math.toRadians(valor));
    }

    @Override
    public String getNombre() {
        return "cos";
    }
}
