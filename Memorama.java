import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;

class Memorama {

    private Scanner scanner;
    private Random random;
    private Monedas monedas; // <-- NUEVA VARIABLE DE INSTANCIA
    

    public static final int FILAS_MEMORAMA = 6;
    public static final int COLUMNAS_MEMORAMA = 5;
    public static final String CARTA_OCULTA = "##";
    public static final String[] UTILES_ESCOLARES = {
            "Lápiz", "Cuaderno", "Goma", "Regla", "Tijeras", "Pegamento", "Mochila",
            "Colores", "Pluma", "Sacapuntas", "Compás", "Calculadora", "Marcador",
            "Carpeta", "Pincel"
    };
    
    // Se elimina la línea "public static Monedas monedas = new Monedas();"
    
    private String[][] tableroValoresMemorama;
    private boolean[][] tableroReveladoMemorama;
    private int paresEncontradosMemorama;

    public Memorama(Scanner scanner, Random random, Monedas monedas) { // <-- CONSTRUCTOR MODIFICADO
        this.scanner = scanner;
        this.random = random;
        this.monedas = monedas; // <-- ASIGNACIÓN DE LA VARIABLE
        this.tableroValoresMemorama = new String[FILAS_MEMORAMA][COLUMNAS_MEMORAMA];
        this.tableroReveladoMemorama = new boolean[FILAS_MEMORAMA][COLUMNAS_MEMORAMA];
    }

    public void mostrarMenuMemorama() {
        System.out.println("\n--- Memorama ---");
        int opcion;
        do {
            System.out.println("1. Jugar (Modo Clásico)");
            System.out.println("2. Ver Saldo de Monedas");
            System.out.println("3. Volver al Menú Principal");
            opcion = getValidIntInput("Entrada inválida. Por favor, introduce un número.", "Ingresa una opción: ");

            switch (opcion) {
                case 1:
                    iniciarMemorama();
                    break;
                case 2:
                    System.out.println(Main.ANSI_BRIGHT_YELLOW + "Tu saldo actual es: " + monedas.getSaldo() + " monedas." + Main.ANSI_RESET);
                    break;
                case 3:
                    System.out.println("Volviendo al Menú Principal...");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        } while (opcion != 3);
    }

    private void iniciarMemorama() {
        System.out.println("El objetivo es encontrar todos los pares de útiles escolares.");
        System.out.println("Tablero: " + FILAS_MEMORAMA + " filas x " + COLUMNAS_MEMORAMA + " columnas.");
        System.out.println("Presiona Enter para iniciar el juego...");
        scanner.nextLine();
        
        inicializarTableroMemorama();
        paresEncontradosMemorama = 0;
        int intentos = 0;
        boolean juegoTerminado = false;

        while (!juegoTerminado) {
            imprimirTableroMemorama(false);
            System.out.println("Intentos: " + intentos + " | Pares encontrados: " + paresEncontradosMemorama + "/" + (FILAS_MEMORAMA * COLUMNAS_MEMORAMA / 2));

            System.out.println("\nElige la primera carta (fila columna, ej. 1 A):");
            int[] carta1 = obtenerCoordenadasCartaMemorama();
            if (carta1[0] == -1) {
                System.out.println("Saliendo del Memorama. Volviendo al Menú Principal.");
                return;
            }

            if (tableroReveladoMemorama[carta1[0]][carta1[1]]) {
                System.out.println("Esa carta ya está revelada. Elige otra.");
                continue;
            }

            tableroReveladoMemorama[carta1[0]][carta1[1]] = true;
            imprimirTableroMemorama(false);

            System.out.println("\nElige la segunda carta (fila columna, ej. 1 A):");
            int[] carta2 = obtenerCoordenadasCartaMemorama();
            if (carta2[0] == -1) {
                System.out.println("Saliendo del Memorama. Volviendo al Menú Principal.");
                tableroReveladoMemorama[carta1[0]][carta1[1]] = false;
                return;
            }

            if (carta1[0] == carta2[0] && carta1[1] == carta2[1]) {
                System.out.println("No puedes elegir la misma carta dos veces. Elige otra.");
                tableroReveladoMemorama[carta1[0]][carta1[1]] = false;
                continue;
            }

            if (tableroReveladoMemorama[carta2[0]][carta2[1]]) {
                System.out.println("Esa carta ya está revelada. Elige otra.");
                tableroReveladoMemorama[carta1[0]][carta1[1]] = false;
                continue;
            }

            tableroReveladoMemorama[carta2[0]][carta2[1]] = true;
            imprimirTableroMemorama(false);
            intentos++;

            if (tableroValoresMemorama[carta1[0]][carta1[1]].equals(tableroValoresMemorama[carta2[0]][carta2[1]])) {
                System.out.println(Main.ANSI_GREEN + "¡MATCH! Has encontrado un par." + Main.ANSI_RESET);
                paresEncontradosMemorama++;
            } else {
                System.out.println(Main.ANSI_RED + "No es un par. Inténtalo de nuevo." + Main.ANSI_RESET);
                System.out.println("Presiona Enter para continuar...");
                scanner.nextLine();
                tableroReveladoMemorama[carta1[0]][carta1[1]] = false;
                tableroReveladoMemorama[carta2[0]][carta2[1]] = false;
            }

            if (paresEncontradosMemorama == (FILAS_MEMORAMA * COLUMNAS_MEMORAMA / 2)) {
                juegoTerminado = true;
                imprimirTableroMemorama(true);
                System.out.println(Main.ANSI_YELLOW + "\n¡Felicidades! ¡Has encontrado todos los pares en " + intentos + " intentos!" + Main.ANSI_RESET);
                // Recompensa de monedas
                monedas.agregarMonedas(20);
                System.out.println("Has ganado " + Main.ANSI_BRIGHT_YELLOW + "20 monedas" + Main.ANSI_RESET + " por tu victoria. Tu saldo actual es: " + Main.ANSI_BRIGHT_YELLOW + monedas.getSaldo() + " monedas." + Main.ANSI_RESET);
            }
        }
        System.out.println("Presiona Enter para volver al Menú Principal...");
        scanner.nextLine();
    }

    private void inicializarTableroMemorama() {
        ArrayList<String> todasLasCartas = new ArrayList<>();
        for (String util : UTILES_ESCOLARES) {
            todasLasCartas.add(util);
            todasLasCartas.add(util);
        }
        Collections.shuffle(todasLasCartas, random);

        int k = 0;
        for (int i = 0; i < FILAS_MEMORAMA; i++) {
            for (int j = 0; j < COLUMNAS_MEMORAMA; j++) {
                tableroValoresMemorama[i][j] = todasLasCartas.get(k++);
                tableroReveladoMemorama[i][j] = false;
            }
        }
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

    private void imprimirTableroMemorama(boolean mostrarTodo) {
        System.out.print("   ");
        for (int j = 0; j < COLUMNAS_MEMORAMA; j++) {
            System.out.printf("%-7s", (char) ('A' + j));
        }
        System.out.println();

        for (int i = 0; i < FILAS_MEMORAMA; i++) {
            System.out.printf("%-3d", (i + 1));
            for (int j = 0; j < COLUMNAS_MEMORAMA; j++) {
                if (tableroReveladoMemorama[i][j] || mostrarTodo) {
                    System.out.printf("%-7s", tableroValoresMemorama[i][j]);
                } else {
                    System.out.printf("%-7s", CARTA_OCULTA);
                }
            }
            System.out.println();
        }
    }

    private int[] obtenerCoordenadasCartaMemorama() {
        while (true) {
            System.out.print("Introduce fila y columna (ej. 1 A) o 'salir': ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("salir")) {
                return new int[]{-1, -1};
            }

            String[] parts = input.split(" ");
            if (parts.length == 2) {
                try {
                    int fila = Integer.parseInt(parts[0]) - 1;
                    int columna = parts[1].toUpperCase().charAt(0) - 'A';

                    if (fila >= 0 && fila < FILAS_MEMORAMA && columna >= 0 && columna < COLUMNAS_MEMORAMA) {
                        return new int[]{fila, columna};
                    } else {
                        System.out.println("Coordenadas fuera de rango. Inténtalo de nuevo.");
                    }
                } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                    System.out.println("Formato inválido. Usa 'fila columna' (ej. 1 A).");
                }
            } else {
                System.out.println("Formato inválido. Usa 'fila columna' (ej. 1 A).");
            }
        }
    }
}
