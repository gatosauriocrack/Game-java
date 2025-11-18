// Archivo: src/main/java/Calculadora.java

import java.util.Scanner;
// import com.example.ExpresionEvaluador; // Descomenta si tu proyecto usa paquetes
// Asegúrate de que Main.java esté en el mismo paquete o importado si usas sus constantes ANSI
// Si no están en el mismo paquete y no los tienes en Main.java, quita las referencias a Main.ANSI_RED y Main.ANSI_RESET

public class Calculadora {
    private Scanner scanner;
    private ExpresionEvaluador evaluador;

    public Calculadora(Scanner scanner) {
        this.scanner = scanner;
        this.evaluador = new ExpresionEvaluador();
    }

    /**
     * Inicia el modo calculadora, permitiendo al usuario ingresar expresiones.
     */
    public void iniciarCalculadora() {
        System.out.println("\n--- Calculadora de Expresiones ---");
        System.out.println("Ingresa una expresión matemática. Escribe 'salir' para volver al menú principal.");
        System.out.println("Puedes usar PI y E para las constantes.");

        while (true) {
            System.out.print("Operación: ");
            String expresion = this.scanner.nextLine();

            if (expresion.equalsIgnoreCase("salir")) {
                System.out.println("Volviendo al menú principal.");
                break;
            }

            try {
                // Aquí ya no es necesario reemplazar PI y E porque ExpresionEvaluador los manejará como tokens
                // Solo si el usuario los escribe como "PI" o "E"
                // No obstante, si el evaluador no los maneja como tokens y solo espera números,
                // las líneas de reemplazo aquí abajo serían necesarias.
                // Con la versión nueva del evaluador que te di arriba, no es estrictamente necesario,
                // ya que ExpresionEvaluador tiene un 'constantes' set.
                // Pero no hace daño dejarlas por robustez si en el futuro cambias el evaluador.

                double resultado = evaluador.evaluar(expresion);
      System.out.println(Main.ANSI_BLUE + "Resultado: " + Main.ANSI_RESET + resultado);
      
            } catch (IllegalArgumentException | ArithmeticException e) {
                // Asumo que Main.ANSI_RED y Main.ANSI_RESET son accesibles. Si no, quita el color.
                System.out.println(Main.ANSI_RED + "Error en la expresión: " + e.getMessage() + Main.ANSI_RESET);
            } catch (Exception e) {
                System.out.println(Main.ANSI_RED + "Error inesperado: " + e.getMessage() + Main.ANSI_RESET);
                e.printStackTrace(); // Esto es muy útil para depurar
            }
        }
    }
}
