// Archivo: src/main/java/ArcoCoseno.java

public class ArcoCoseno extends Funcion {
    @Override
    public double evaluar(double valor) {
        return Math.toDegrees(Math.acos(valor));
    }

    @Override
    public String getNombre() {
        return "acos";
    }
}
