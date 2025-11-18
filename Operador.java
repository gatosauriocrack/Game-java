// Archivo: src/main/java/Operador.java

import java.util.Stack;

public abstract class Operador {

    public abstract double aplicar(Stack<Double> operandos);

    public int getAridad() {
        return 2;
    }

    public int getPrecedencia() {
        return 0;
    }

    public String asociatividad() {
        return "izquierda";
    }

    @Override
    public String toString() {
        return "Operador";
    }
}
