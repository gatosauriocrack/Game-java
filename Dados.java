import java.util.Scanner;
import java.util.Random;

class Dados {

    private Scanner scanner;
    private Random random;

    public Dados(Scanner scanner, Random random) {
        this.scanner = scanner;
        this.random = random;
    }

    public void tirarDados() {
        System.out.println("\n--- Tirar Dados ---");
        int numDados;
        do {
            numDados = getValidIntInput(Main.MSG_INVALID_INPUT_NUMBER, "¿Cuántos dados quieres tirar? (1-6): ");
            if (numDados < 1 || numDados > 6) {
                System.out.println("Número de dados no válido. Por favor, elige entre 1 y 6.");
            }
        } while (numDados < 1 || numDados > 6); // Corregido el loop condicional aquí

        System.out.print("Resultados: ");
        int sumaTotal = 0;
        for (int i = 0; i < numDados; i++) {
            int resultadoDado = random.nextInt(6) + 1;
            System.out.print(resultadoDado + (i == numDados - 1 ? "" : ", "));
            sumaTotal += resultadoDado;
        }
        System.out.println("\nSuma total: " + sumaTotal);

        System.out.println("\nPresiona Enter para volver al Menú Principal...");
        scanner.nextLine();
    }

    private int getValidIntInput(String invalidMsg, String promptMsg) {
        while (true) {
            System.out.print(promptMsg);
            String inputLine = scanner.nextLine();
            try {
                return Integer.parseInt(inputLine);
            } catch (NumberFormatException e) {
                System.out.println(invalidMsg);
            }
        }
    }
}
