import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import static java.lang.Math.*;

// Clase Principal que contiene el menú y las constantes compartidas
public class Main {

    // Variables COMPARTIDAS para todas las aplicaciones
    public static Scanner scanner = new Scanner(System.in);
    public static Random random = new Random();
    public static Monedas monedas = new Monedas();

    // --- Códigos ANSI para colores ---
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_ORANGE = "\u001B[38;5;208m";
    public static final String ANSI_LIGHT_CYAN = "\u001B[96m";
    public static final String ANSI_LIGHT_RED = "\u001B[91m";
    public static final String ANSI_WHITE = "\u001B[37m";
    public static final String ANSI_BOLD = "\u001B[1m";
    public static final String ANSI_MAGENTA = "\u001B[35m";
    public static final String ANSI_BRIGHT_YELLOW = "\u001B[93m"; // Constante agregada

    // Nuevos colores para Batalla Naval
    public static final String ANSI_LIGHT_BLUE = "\u001B[94m"; // Para el agua
    public static final String ANSI_BRIGHT_RED = "\u001B[91m"; // Para impactos en barco
    public static final String ANSI_GREY = "\u001B[90m"; // Para barcos propios 

    // Mensajes de error y prompts comunes
    public static final String MSG_INVALID_INPUT_NUMBER = "Entrada inválida. Por favor, ingresa un número.";
    public static final String MSG_ENTER_OPTION = "Elige una opción: ";
    public static final String MSG_CASILLA_FUERA_RANGO = "Casilla fuera de rango. Elige un número entre 1 y 9.";
    public static final String MSG_CASILLA_OCUPADA = "Casilla ya ocupada. Elige otra.";

    // MÉTODO PRINCIPAL - Punto de entrada del programa
    public static void main(String[] args) {
        int opcionPrincipal;
        
        // Instancia de Monedas compartida
        Monedas monedas = new Monedas();

        // Instancia de las clases, pasándoles los objetos compartidos
        JuegoAjedrez juegoAjedrez = new JuegoAjedrez(scanner, monedas);
        InstruccionesManager instruccionesManager = new InstruccionesManager(scanner);
        Calculadora calculadora = new Calculadora(scanner);
        TresEnRaya tresEnRaya = new TresEnRaya(scanner, random, monedas);
        Dados dados = new Dados(scanner, random);
        BatallaNaval batallaNaval = new BatallaNaval(scanner, random, monedas); 
        Memorama memorama = new Memorama(scanner, random, monedas);
        Ahorcado ahorcado = new Ahorcado(scanner, random, monedas);

        do {
            System.out.println("\n--- Menú Principal de Aplicaciones ---");
            System.out.println("1. Usar " + ANSI_WHITE + ANSI_BOLD + "Calculadora" + ANSI_RESET);
            System.out.println("2. " + ANSI_GREEN + "Instrucciones Generales" + ANSI_RESET);
            System.out.println("3. " + ANSI_BRIGHT_YELLOW + "Ver Saldo de Monedas" + ANSI_RESET);
            System.out.println("4. Jugar " + ANSI_CYAN + "Tres en Raya" + ANSI_RESET);
            System.out.println("5. " + ANSI_PURPLE + "Tirar Dados" + ANSI_RESET);
            System.out.println("6. Jugar " + ANSI_LIGHT_BLUE + "Batalla Naval" + ANSI_RESET);
            System.out.println("7. Jugar " + ANSI_GREEN + "Memorama" + ANSI_RESET);
            System.out.println("8. Jugar " + ANSI_LIGHT_CYAN + "Ahorcado" + ANSI_RESET);
            System.out.println("9. Jugar " + ANSI_ORANGE + "Ajedrez" + ANSI_RESET);
            
            System.out.println(ANSI_RED + "10.  ¡¡SALIR!!" + ANSI_RESET); // Opción 10: Salir

            opcionPrincipal = getValidIntInput(MSG_INVALID_INPUT_NUMBER, MSG_ENTER_OPTION);

            try {
                switch (opcionPrincipal) {
                    case 1:
                        calculadora.iniciarCalculadora();
                        break;
                    case 2:
                        instruccionesManager.mostrarMenuInstrucciones();
                        break;
                    case 3: 
                        System.out.println(Main.ANSI_BRIGHT_YELLOW + "Tu saldo actual es: " + monedas.getSaldo() + " monedas." + Main.ANSI_RESET);
                        break;
                    case 4:
                        tresEnRaya.jugar();
                        break;
                    case 5:
                        dados.tirarDados();
                        break;
                    case 6:
                        batallaNaval.iniciarBatallaNaval();
                        break;
                    case 7:
                        memorama.mostrarMenuMemorama();
                        break;
                    case 8:
                        ahorcado.mostrarMenuAhorcado();
                        break;
                    case 9: 
                        juegoAjedrez.jugar(); 
                        break;
                    case 10:
                        System.out.println("Saliendo del programa. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println(ANSI_RED + "Opción no válida. Inténtalo de nuevo." + ANSI_RESET);
                        break;
                }
            } catch (Exception e) { 
                System.out.println(ANSI_RED + "Ha ocurrido un error inesperado: " + e.getMessage() + ANSI_RESET);
                e.printStackTrace();
                opcionPrincipal = -1;
            }

        } while (opcionPrincipal != 10);
       
        scanner.close();
    }

    public static int getValidIntInput(String invalidMsg, String promptMsg) {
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
