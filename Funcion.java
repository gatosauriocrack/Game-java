// Archivo: src/main/java/Funcion.java

public abstract class Funcion {

    public abstract double evaluar(double valor);

    public int getAridad() {
        return 1;
    }

    public int getPrecedencia() {
        return 5;
    }

    public String asociatividad() {
        return "izquierda";
    }

    public String getNombre() {
        return "Funcion";
    }

    @Override
    public String toString() {
        return getNombre();
    }
}
