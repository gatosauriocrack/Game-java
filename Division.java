// Archivo: src/main/java/Division.java
import java.util.Stack;
public class Division extends Operador {
    @Override
    public double aplicar(Stack<Double> operandos) {
        double operando2 = operandos.pop();
        double operando1 = operandos.pop();
        if (operando2 == 0) {
            throw new ArithmeticException("División por cero.");
        }
        return operando1 / operando2;
    }
    @Override
    public int getPrecedencia() {
        return 2;
    }
    @Override
    public String toString() {
        return "/";
    }
}
