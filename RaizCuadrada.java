// Archivo: src/main/java/RaizCuadrada.java

public class RaizCuadrada extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.sqrt(valor);
    }

    @Override
    public String getNombre() {
        return "sqrt";
    }
}
