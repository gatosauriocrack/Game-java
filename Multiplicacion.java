// Archivo: src/main/java/Multiplicacion.java
import java.util.Stack;
public class Multiplicacion extends Operador {
    @Override
    public double aplicar(Stack<Double> operandos) {
        double operando2 = operandos.pop();
        double operando1 = operandos.pop();
        return operando1 * operando2;
    }
    @Override
    public int getPrecedencia() {
        return 2;
    }
    @Override
    public String toString() {
        return "*";
    }
}
