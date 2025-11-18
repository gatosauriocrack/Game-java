import java.util.Scanner;
import java.util.Random;
public class BatallaNaval {
    private static final int TABLERO_FILAS = 8;
    private static final int TABLERO_COLUMNAS = 8;
    private char[][] tableroJugador1;
    private char[][] tableroJugador2;
    private Barco[] barcosJugador1;
    private Barco[] barcosJugador2;
    private Scanner scanner;
    private Random random;
    private Monedas monedas; // <-- NUEVA VARIABLE DE INSTANCIA
    
    // Se elimina la línea "public static Monedas monedas = new Monedas();"

    public BatallaNaval(Scanner sharedScanner, Random sharedRandom, Monedas monedas) { // <-- CONSTRUCTOR MODIFICADO
        this.scanner = sharedScanner;
        this.random = sharedRandom;
        this.monedas = monedas; // <-- ASIGNACIÓN DE LA VARIABLE
        this.tableroJugador1 = new char[TABLERO_FILAS][TABLERO_COLUMNAS];
        this.tableroJugador2 = new char[TABLERO_FILAS][TABLERO_COLUMNAS];
        this.barcosJugador1 = new Barco[5];
        this.barcosJugador2 = new Barco[5];
        inicializarBarcos();
        inicializarTableros();
    }

    private void inicializarBarcos() {
        int[] tamaños = {4, 3, 3, 2, 2};
        for (int i = 0; i < 5; i++) {
            barcosJugador1[i] = new Barco(tamaños[i]);
            barcosJugador2[i] = new Barco(tamaños[i]);
        }
    }

    private void inicializarTableros() {
        for (int i = 0; i < TABLERO_FILAS; i++) {
            for (int j = 0; j < TABLERO_COLUMNAS; j++) {
                tableroJugador1[i][j] = '~'; // Agua
                tableroJugador2[i][j] = '~'; // Agua
            }
        }
    }

    public void iniciarBatallaNaval() {
        System.out.println(Main.ANSI_BOLD + Main.ANSI_LIGHT_BLUE + "\n--- ¡Batalla Naval! ---" + Main.ANSI_RESET);

        // Colocación de barcos del Jugador 1
        System.out.println("\n--- Turno de " + Main.ANSI_GREEN + "Jugador 1" + Main.ANSI_RESET + " para colocar sus barcos ---");
        System.out.println("El tablero es de 8x8. Ingresa coordenadas del 1 al 8 para filas y de 'A' a 'H' para columnas.");
        System.out.println("Los barcos tienen tamaños: 4, 3, 3, 2, 2.");
        imprimirTablero(tableroJugador1, true); // Mostrar el tablero propio
        colocarBarcosJugador(tableroJugador1, barcosJugador1, Main.ANSI_GREEN);

        // Colocación de barcos del Jugador 2
        System.out.println("\n--- Turno de " + Main.ANSI_YELLOW + "Jugador 2" + Main.ANSI_RESET + " para colocar sus barcos ---");
        System.out.println("¡Jugador 1, no mires!");
        imprimirTablero(tableroJugador2, true); // Mostrar el tablero propio
        colocarBarcosJugador(tableroJugador2, barcosJugador2, Main.ANSI_YELLOW);

        // Bucle principal del juego
        boolean juegoTerminado = false;
        String turnoActual = "Jugador 1";

        while (!juegoTerminado) {
            System.out.println("\n--- Turno de " + (turnoActual.equals("Jugador 1") ? Main.ANSI_GREEN : Main.ANSI_YELLOW) + turnoActual + Main.ANSI_RESET + " ---");

            // Mostrar tablero del oponente (ocultando barcos)
            if (turnoActual.equals("Jugador 1")) {
                System.out.println("\nTu tablero (Jugador 1):");
                imprimirTablero(tableroJugador1, true);
                System.out.println("\nTablero de disparos (Jugador 2):");
                imprimirTablero(tableroJugador2, false);
                juegoTerminado = realizarDisparo(tableroJugador2, barcosJugador2, "Jugador 2");
            } else {
                System.out.println("\nTu tablero (Jugador 2):");
                imprimirTablero(tableroJugador2, true);
                System.out.println("\nTablero de disparos (Jugador 1):");
                imprimirTablero(tableroJugador1, false);
                juegoTerminado = realizarDisparo(tableroJugador1, barcosJugador1, "Jugador 1");
            }

            if (!juegoTerminado) {
                turnoActual = (turnoActual.equals("Jugador 1")) ? "Jugador 2" : "Jugador 1";
            }
        }

        System.out.println("\n¡Felicidades, " + turnoActual + ", has ganado la partida!");
        
        // Recompensa por victoria
        monedas.agregarMonedas(50);
        System.out.println("Has ganado " + Main.ANSI_BRIGHT_YELLOW + "50 monedas" + Main.ANSI_RESET + " por tu victoria. Tu saldo actual es: " + Main.ANSI_BRIGHT_YELLOW + monedas.getSaldo() + " monedas." + Main.ANSI_RESET);

    }

    private void colocarBarcosJugador(char[][] tablero, Barco[] barcos, String color) {
        for (Barco barco : barcos) {
            boolean barcoColocado = false;
            while (!barcoColocado) {
                System.out.print("Ingresa las coordenadas de inicio para el barco de tamaño " + barco.getTamano() + " (ej. 1A): ");
                String inicioStr = scanner.nextLine().trim().toUpperCase();

                if (inicioStr.length() < 2 || inicioStr.length() > 3) {
                    System.out.println(Main.ANSI_RED + "Coordenadas no válidas. Formato incorrecto. Ej: 1A." + Main.ANSI_RESET);
                    continue;
                }

                int filaInicio = Character.getNumericValue(inicioStr.charAt(0)) - 1;
                int colInicio = inicioStr.charAt(1) - 'A';

                System.out.print("Ingresa la orientación (H para horizontal, V para vertical): ");
                String orientacionStr = scanner.nextLine().trim().toUpperCase();
                char orientacion = orientacionStr.charAt(0);

                // --- VALIDACIÓN CRÍTICA AÑADIDA AQUÍ ---
                if (validarColocacion(tablero, barco, filaInicio, colInicio, orientacion)) {
                    colocarBarco(tablero, barco, filaInicio, colInicio, orientacion, color);
                    System.out.println(Main.ANSI_GREEN + "Barco colocado correctamente." + Main.ANSI_RESET);
                    imprimirTablero(tablero, true);
                    barcoColocado = true;
                } else {
                    System.out.println(Main.ANSI_RED + "ERROR: No se puede colocar el barco ahí. Intenta de nuevo." + Main.ANSI_RESET);
                }
            }
        }
    }

    // --- NUEVO MÉTODO DE VALIDACIÓN ---
    private boolean validarColocacion(char[][] tablero, Barco barco, int filaInicio, int colInicio, char orientacion) {
        int tamaño = barco.getTamano();
        // 1. Validar que las coordenadas de inicio estén dentro del tablero
        if (filaInicio < 0 || filaInicio >= TABLERO_FILAS || colInicio < 0 || colInicio >= TABLERO_COLUMNAS) {
            System.out.println("ERROR: La posición de inicio está fuera del tablero.");
            return false;
        }

        if (orientacion == 'H') {
            // 2. Validar que el barco no se salga del tablero horizontalmente
            if (colInicio + tamaño > TABLERO_COLUMNAS) {
                System.out.println("ERROR: El barco se sale del tablero en orientación horizontal.");
                return false;
            }
            // 3. Validar que no se superponga con otro barco
            for (int i = 0; i < tamaño; i++) {
                if (tablero[filaInicio][colInicio + i] != '~') {
                    System.out.println("ERROR: Hay un barco o parte de un barco en el camino.");
                    return false;
                }
            }
        } else if (orientacion == 'V') {
            // 2. Validar que el barco no se salga del tablero verticalmente
            if (filaInicio + tamaño > TABLERO_FILAS) {
                System.out.println("ERROR: El barco se sale del tablero en orientación vertical.");
                return false;
            }
            // 3. Validar que no se superponga con otro barco
            for (int i = 0; i < tamaño; i++) {
                if (tablero[filaInicio + i][colInicio] != '~') {
                    System.out.println("ERROR: Hay un barco o parte de un barco en el camino.");
                    return false;
                }
            }
        } else {
            System.out.println("ERROR: Orientación no válida.");
            return false;
        }

        return true;
    }

    private void colocarBarco(char[][] tablero, Barco barco, int filaInicio, int colInicio, char orientacion, String color) {
        if (orientacion == 'H') {
            for (int i = 0; i < barco.getTamano(); i++) {
                tablero[filaInicio][colInicio + i] = 'B';
            }
        } else { // Vertical
            for (int i = 0; i < barco.getTamano(); i++) {
                tablero[filaInicio + i][colInicio] = 'B';
            }
        }
    }

    private boolean realizarDisparo(char[][] tableroEnemigo, Barco[] barcosEnemigos, String nombreEnemigo) {
        boolean disparoValido = false;
        while (!disparoValido) {
            System.out.print("Ingresa las coordenadas para disparar (ej. 1A) o 'salir': ");
            String disparoStr = scanner.nextLine().trim().toUpperCase();

            if (disparoStr.equalsIgnoreCase("salir")) {
                System.out.println("Saliendo del juego...");
                System.exit(0);
            }

            if (disparoStr.length() < 2 || disparoStr.length() > 3) {
                System.out.println(Main.ANSI_RED + "Coordenadas no válidas. Formato incorrecto. Ej: 1A." + Main.ANSI_RESET);
                continue;
            }

            int fila = Character.getNumericValue(disparoStr.charAt(0)) - 1;
            int columna = disparoStr.charAt(1) - 'A';

            if (fila < 0 || fila >= TABLERO_FILAS || columna < 0 || columna >= TABLERO_COLUMNAS) {
                System.out.println(Main.ANSI_RED + "Coordenadas fuera del tablero. Intenta de nuevo." + Main.ANSI_RESET);
                continue;
            }

            if (tableroEnemigo[fila][columna] == 'X' || tableroEnemigo[fila][columna] == 'O') {
                System.out.println(Main.ANSI_RED + "Ya disparaste a esta casilla. Intenta de nuevo." + Main.ANSI_RESET);
                continue;
            }

            if (tableroEnemigo[fila][columna] == 'B') {
                System.out.println(Main.ANSI_BRIGHT_RED + "¡Impacto!" + Main.ANSI_RESET);
                tableroEnemigo[fila][columna] = 'X';

                // Verificar si se hundió un barco
                for (Barco barco : barcosEnemigos) {
                    if (barco.estaHundido()) {
                        System.out.println(Main.ANSI_RED + "¡Has hundido un barco de " + nombreEnemigo + "!" + Main.ANSI_RESET);
                    }
                }
            } else {
                System.out.println(Main.ANSI_LIGHT_BLUE + "Agua." + Main.ANSI_RESET);
                tableroEnemigo[fila][columna] = 'O';
            }
            disparoValido = true;
        }

        // Verificar si el jugador actual ha hundido todos los barcos del enemigo
        boolean todosHundidos = true;
        for (Barco barco : barcosEnemigos) {
            if (!barco.estaHundido()) {
                todosHundidos = false;
                break;
            }
        }
        return todosHundidos;
    }

    private void imprimirTablero(char[][] tablero, boolean mostrarBarcos) {
        System.out.println("  A B C D E F G H");
        for (int i = 0; i < TABLERO_FILAS; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < TABLERO_COLUMNAS; j++) {
                if (!mostrarBarcos && tablero[i][j] == 'B') {
                    System.out.print('~' + " ");
                } else {
                    System.out.print(tablero[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
