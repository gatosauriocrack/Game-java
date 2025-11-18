// Archivo: src/main/java/ArcoTangente.java
public class ArcoTangente extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.toDegrees(Math.atan(valor));
    }
    @Override
    public String getNombre() {
        return "atan";
    }
}
