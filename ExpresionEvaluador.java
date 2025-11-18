import java.util.Stack;
import java.util.StringTokenizer;

public class ExpresionEvaluador {

    // Método principal que evalúa la expresión
    public double evaluar(String expresion) throws ExpresionException {
        if (expresion == null || expresion.isEmpty()) {
            throw new ExpresionException("La expresión no puede estar vacía.");
        }

        // Se usa StringTokenizer para separar la expresión en tokens
        StringTokenizer st = new StringTokenizer(expresion, "+-*/()", true);
        Stack<Double> values = new Stack<>();
        Stack<String> ops = new Stack<>();

        while (st.hasMoreTokens()) {
            String token = st.nextToken().trim();
            if (token.isEmpty()) {
                continue;
            }

            if (Character.isDigit(token.charAt(0))) {
                values.push(Double.parseDouble(token));
            } else if (token.equals("(")) {
                ops.push(token);
            } else if (token.equals(")")) {
                while (!ops.isEmpty() && !ops.peek().equals("(")) {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                if (ops.isEmpty() || !ops.peek().equals("(")) {
                    throw new ExpresionException("Paréntesis no balanceados.");
                }
                ops.pop(); // Sacar el '('
            } else { // Es un operador
                while (!ops.isEmpty() && hasPrecedence(token, ops.peek())) {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                ops.push(token);
            }
        }

        while (!ops.isEmpty()) {
            if (ops.peek().equals("(")) {
                throw new ExpresionException("Paréntesis no balanceados.");
            }
            values.push(applyOp(ops.pop(), values.pop(), values.pop()));
        }

        if (values.size() != 1 || !ops.isEmpty()) {
            throw new ExpresionException("Expresión no válida. Formato incorrecto.");
        }

        return values.pop();
    }

    // Aplica el operador a los operandos
    private double applyOp(String op, double b, double a) throws ExpresionException {
        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    throw new ExpresionException("No se puede dividir por cero.");
                }
                return a / b;
        }
        return 0;
    }

    // Verifica la precedencia de los operadores
    private boolean hasPrecedence(String op1, String op2) {
        if (op2.equals("(") || op2.equals(")")) {
            return false;
        }
        if ((op1.equals("*") || op1.equals("/")) && (op2.equals("+") || op2.equals("-"))) {
            return false;
        }
        return true;
    }
}
