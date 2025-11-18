// Archivo: src/main/java/Potencia.java
import java.util.Stack;
public class Potencia extends Operador {
    @Override
    public double aplicar(Stack<Double> operandos) {
        double operando2 = operandos.pop();
        double operando1 = operandos.pop();
        return Math.pow(operando1, operando2);
    }
    @Override
    public int getPrecedencia() {
        return 3;
    }
    @Override
    public String toString() {
        return "^";
    }
}
