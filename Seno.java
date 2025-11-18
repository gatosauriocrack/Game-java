// Archivo: src/main/java/Seno.java

public class Seno extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.sin(Math.toRadians(valor));
    }
    
    @Override
    public String getNombre() {
        return "sen";
    }
}
