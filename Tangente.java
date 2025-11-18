// Archivo: src/main/java/Tangente.java
public class Tangente extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.tan(Math.toRadians(valor));
    }
    @Override
    public String getNombre() {
        return "tan";
    }
}
