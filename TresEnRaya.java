import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.Arrays;

class TresEnRaya {
    private Scanner scanner;
    private Random random;
    private Monedas monedas; // <-- NUEVA VARIABLE DE INSTANCIA
    private char[][] tablero;
    private BotTresEnRaya bot;
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_RESET = "\u001B[0m";
    
    // No es necesario crear una instancia de Monedas aquí, Main.java la proporcionará.

    public TresEnRaya(Scanner scanner, Random random, Monedas monedas) { // <-- CONSTRUCTOR MODIFICADO
        this.scanner = scanner;
        this.random = random;
        this.monedas = monedas; // <-- ASIGNACIÓN DE LA VARIABLE
        this.tablero = new char[3][3];
        this.bot = new BotTresEnRaya(random);
    }

    public void jugar() {
        System.out.println("\n--- Tres En Raya ---");
        int opcion;
        do {
            System.out.println("1. Jugar contra otro jugador");
            System.out.println("2. Jugar contra el bot");
            System.out.println("3. Volver al Menú Principal");

            opcion = getValidIntInput("Entrada inválida. Por favor, introduce un número.", "Ingresa una opción: ");

            switch (opcion) {
                case 1:
                    jugarPartida(false, 0);
                    break;
                case 2:
                    mostrarMenuBot();
                    break;
                case 3:
                    System.out.println("Volviendo al Menú Principal...");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        } while (opcion != 3);
    }
    
    private void mostrarMenuBot() {
        System.out.println("\n--- Selecciona la dificultad del bot ---");
        int opcionBot;
        do {
            System.out.println("1. Normal- Gana 10 monedas");
            System.out.println("2. Difícil - Gana 20 monedas");
            System.out.println("3. Extremo - Gana 30 monedas");
            System.out.println("4. Ver Saldo de Monedas"); // Nueva opción
            System.out.println("5. Volver al menú anterior");

            opcionBot = getValidIntInput("Entrada inválida. Por favor, introduce un número.", "Ingresa una opción: ");

            switch (opcionBot) {
                case 1:
                case 2:
                case 3:
                    jugarPartida(true, opcionBot);
                    break;
                case 4:
                    System.out.println(Main.ANSI_BRIGHT_YELLOW + "Tu saldo actual es: " + monedas.getSaldo() + " monedas." + Main.ANSI_RESET);
                    break;
                case 5:
                    System.out.println("Volviendo al menú de juego...");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        } while (opcionBot != 5);
    }

    private void jugarPartida(boolean contraBot, int nivelDificultad) {
        inicializarTablero();
        char jugadorActual = 'X';
        boolean juegoTerminado = false;
        
        System.out.println("Aquí está el tablero de referencia para las posiciones:");
        imprimirTableroReferencia();

        while (!juegoTerminado) {
            imprimirTablero();
            if (jugadorActual == 'X') {
                System.out.println("Turno del " + ANSI_RED + "jugador X" + ANSI_RESET);
                
                if (contraBot && nivelDificultad > 0) {
                    System.out.println("1. Hacer movimiento");
                    System.out.println("2. " + Main.ANSI_BRIGHT_YELLOW + "Pista (Costo: 5 monedas)" + Main.ANSI_RESET);
                    int opcionJugador = getValidIntInput("Entrada inválida.", "Elige una opción: ");
                    if (opcionJugador == 2) {
                        if (monedas.gastarMonedas(5)) {
                            int movimientoPista = bot.obtenerMovimientoBot(tablero, nivelDificultad);
                            System.out.println("El movimiento recomendado es la casilla: " + movimientoPista);
                        }
                    }
                }
                
                int movimiento = getMovimientoJugador();
                if (realizarMovimiento(movimiento, jugadorActual)) {
                    jugadorActual = 'O';
                }
            } else {
                if (contraBot) {
                    System.out.println("Turno del " + ANSI_BLUE + "bot (O)" + ANSI_RESET);
                    int movimientoBot = bot.obtenerMovimientoBot(tablero, nivelDificultad);
                    System.out.println("El bot ha movido a la posición " + movimientoBot);
                    realizarMovimiento(movimientoBot, jugadorActual);
                    jugadorActual = 'X';
                } else {
                    System.out.println("Turno del " + ANSI_BLUE + "jugador O" + ANSI_RESET);
                    int movimiento = getMovimientoJugador();
                    if (realizarMovimiento(movimiento, jugadorActual)) {
                        jugadorActual = 'X';
                    }
                }
            }

            if (verificarGanador(tablero, 'X')) {
                imprimirTablero();
                System.out.println("¡" + ANSI_RED + "Jugador X" + ANSI_RESET + " gana!");
                if (contraBot) {
                    int recompensa = 0;
                    switch (nivelDificultad) {
                        case 1: recompensa = 10; break;
                        case 2: recompensa = 20; break;
                        case 3: recompensa = 30; break;
                    }
                    if (recompensa > 0) {
                        monedas.agregarMonedas(recompensa);
                    }
                }
                juegoTerminado = true;
            } else if (verificarGanador(tablero, 'O')) {
                imprimirTablero();
                System.out.println("¡" + ANSI_BLUE + "Jugador O" + ANSI_RESET + " gana!");
                juegoTerminado = true;
            } else if (verificarEmpate()) {
                imprimirTablero();
                System.out.println("¡" + Main.ANSI_YELLOW + "Empate!" + Main.ANSI_RESET);
                juegoTerminado = true;
            }
        }

        while (true) {
            System.out.print("\n¿Quieres jugar de nuevo? (sí/no): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            if (respuesta.equals("no")) {
                break;
            } else if (respuesta.equals("si") || respuesta.equals("sí")) {
                System.out.println("\nPreparando nueva partida...");
                jugarPartida(contraBot, nivelDificultad);
                break;
            } else {
                System.out.println("Respuesta no válida. Por favor, introduce 'sí' o 'no'.");
            }
        }
    }
    
    private void inicializarTablero() {
        tablero = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = ' ';
            }
        }
    }

    private void imprimirTablero() {
        System.out.println("\n-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("|");
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == 'X') {
                    System.out.print(" " + ANSI_RED + "X" + ANSI_RESET + " |");
                } else if (tablero[i][j] == 'O') {
                    System.out.print(" " + ANSI_BLUE + "O" + ANSI_RESET + " |");
                } else {
                    System.out.print("   |");
                }
            }
            System.out.println("\n-------------");
        }
    }

    private void imprimirTableroReferencia() {
        System.out.println("\n-------------");
        System.out.println("| 1 | 2 | 3 |");
        System.out.println("-------------");
        System.out.println("| 4 | 5 | 6 |");
        System.out.println("-------------");
        System.out.println("| 7 | 8 | 9 |");
        System.out.println("-------------");
    }

    private int getMovimientoJugador() {
        int movimiento = -1;
        while (movimiento < 1 || movimiento > 9) {
            System.out.print("Ingresa tu movimiento (1-9): ");
            String input = scanner.nextLine();
            try {
                movimiento = Integer.parseInt(input);
                if (movimiento < 1 || movimiento > 9) {
                    System.out.println("Movimiento inválido. Por favor, ingresa un número del 1 al 9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
                movimiento = -1;
            }
        }
        return movimiento;
    }

    private boolean realizarMovimiento(int movimiento, char jugador) {
        int fila = (movimiento - 1) / 3;
        int col = (movimiento - 1) % 3;
        if (tablero[fila][col] == ' ') {
            tablero[fila][col] = jugador;
            return true;
        } else {
            System.out.println("Esa casilla ya está ocupada. Intenta de nuevo.");
            return false;
        }
    }

    private boolean verificarGanador(char[][] tablero, char jugador) {
        // Filas
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] == jugador && tablero[i][1] == jugador && tablero[i][2] == jugador) {
                return true;
            }
        }
        // Columnas
        for (int j = 0; j < 3; j++) {
            if (tablero[0][j] == jugador && tablero[1][j] == jugador && tablero[2][j] == jugador) {
                return true;
            }
        }
        // Diagonales
        if (tablero[0][0] == jugador && tablero[1][1] == jugador && tablero[2][2] == jugador) {
            return true;
        }
        if (tablero[0][2] == jugador && tablero[1][1] == jugador && tablero[2][0] == jugador) {
            return true;
        }
        return false;
    }

    private boolean verificarEmpate() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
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
