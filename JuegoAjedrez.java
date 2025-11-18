import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.HashMap;
import java.util.Map;
import static java.lang.Math.*;

public class JuegoAjedrez {
    private Tablero tablero;
    private String turnoActual;
    private Scanner scanner;
    private boolean running;
    private String modoJuego;
    private String colorBot;
    private Monedas monedas; // <-- NUEVA VARIABLE DE INSTANCIA
    
    private static final int POS_INFINITY = Integer.MAX_VALUE;
    private static final int NEG_INFINITY = Integer.MIN_VALUE;

    public JuegoAjedrez(Scanner sharedScanner, Monedas monedas) { // <-- CONSTRUCTOR MODIFICADO
        tablero = new Tablero();
        turnoActual = "blanco";
        this.scanner = sharedScanner;
        this.monedas = monedas; // <-- ASIGNACIÓN DE LA VARIABLE
        running = true;
        colorBot = "";
    }

    public void jugar() {
        System.out.println("¡Bienvenido al Ajedrez de Consola!");

        int opcionModo = -1;
        while (opcionModo != 1 && opcionModo != 2 && opcionModo != 3) {
            System.out.println("\n--- Selecciona el modo de juego ---");
            System.out.println("1. Jugar contra un amigo (2 jugadores local)");
            System.out.println("2. Jugar contra la IA");
            System.out.println("3. Volver al Menú Principal");
            System.out.print("Elige una opción (1, 2 o 3): ");

            try {
                opcionModo = Integer.parseInt(scanner.nextLine().trim());
                if (opcionModo == 1) {
                    modoJuego = "amigos";
                    System.out.println("Modo seleccionado: Jugar contra un amigo.");
                } else if (opcionModo == 2) {
                    modoJuego = "ia";
                    System.out.println("Modo seleccionado: Jugar contra la IA.");
                    
                    System.out.println("¿Qué color quieres jugar? (blanco/negro)");
                    String colorJugadorHumano = "";
                    while (!colorJugadorHumano.equals("blanco") && !colorJugadorHumano.equals("negro")) {
                        System.out.print("Tu color (blanco/negro): ");
                        colorJugadorHumano = scanner.nextLine().trim().toLowerCase();
                        if (!colorJugadorHumano.equals("blanco") && !colorJugadorHumano.equals("negro")) {
                            System.out.println("Color no válido. Por favor, ingresa 'blanco' o 'negro'.");
                        }
                    }
        
                    colorBot = colorJugadorHumano.equals("blanco") ? "negro" : "blanco";
                    System.out.println("Jugarás como " + colorJugadorHumano + ", la IA jugará como " + colorBot + ".");

                } else if (opcionModo == 3) {
                    System.out.println("Volviendo al Menú Principal...");
                    return;
                } else {
                    System.out.println("Opción no válida. Por favor, ingresa 1, 2 o 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
            }
        }

        System.out.println("\nTurno de las " + turnoActual + ".");
        tablero.imprimirTablero();

        while (running) {
            if (modoJuego.equals("ia")) {
                
                if (turnoActual.equals(colorBot)) {
                    System.out.println("Turno de la IA (" + colorBot + "). La IA está pensando profundamente...");
                    ejecutarMovimientoIA(colorBot);
                } else {
 
                    System.out.print("Ingresa tu movimiento (ej. P,e4 o C,g1) o 'salir': ");
                    String comando = scanner.nextLine().trim();
                    procesarComando(comando);
                }
            } else {
                System.out.print("Ingresa tu movimiento (ej. P,e4 o C,g1) o 'salir': ");
                String comando = scanner.nextLine().trim();
                procesarComando(comando);
            }
    
        }
        
        System.out.print("\n¿Quieres jugar otra partida? (sí/no): ");
        String respuesta = scanner.nextLine().trim().toLowerCase();
        if (respuesta.equals("si") || respuesta.equals("sí") || respuesta.equals("s")) {
            jugar(); // Iniciar una nueva partida
        } else {
            System.out.println("Volviendo al menú principal.");
        }
    }

    private void procesarComando(String comando) {
        if (comando.equalsIgnoreCase("salir")) {
            System.out.println("Saliendo del juego. ¡Hasta pronto!");
            running = false;
            return;
        }

        String[] partes = comando.split(",");
        if (partes.length == 2) {
            String tipoCharStr = partes[0].trim().toUpperCase(); // "P", "T", "C", "A", "R", "Q"
            String destinoStr = partes[1].trim().toLowerCase();

            String tipoPiezaEsperado = "";
            switch (tipoCharStr) {
                case "P": tipoPiezaEsperado = "Peon"; break;
                case "T": tipoPiezaEsperado = "Torre"; break;
                case "C": tipoPiezaEsperado = "Caballo"; break;
                case "A": tipoPiezaEsperado = "Alfil"; break;
                case "R": tipoPiezaEsperado = "Rey"; break;   // 'R' para rey
                case "Q": tipoPiezaEsperado = "Reina"; break; // 'Q' para Reina
                default:
                    System.out.println("Tipo de pieza no reconocido. Usa P, T, C, A, R, Q.");
                    System.out.println("Inténtalo de nuevo con el formato [Tipo],[Destino] (ej. P,e4).");
                    return;
            }

            if (destinoStr.length() != 2) {
                System.out.println("Destino inválido. Debe ser una casilla (ej. e4).");
                return;
            }
            int colDestino = destinoStr.charAt(0) - 'a';
            int filaDestino = 8 - (destinoStr.charAt(1) - '0');

            if (filaDestino < 0 || filaDestino > 7 || colDestino < 0 || colDestino > 7) {
                System.out.println("Coordenadas de destino inválidas. Inténtalo de nuevo.");
                return;
            }

            int filaOrigen = -1, colOrigen = -1;
            Pieza piezaAMover = null;
            int posiblesMovimientos = 0;

            for (int r = 0; r < 8; r++) {
                for (int c = 0; c < 8; c++) {
                    Pieza p = tablero.getPieza(r, c);

                    if (p != null && p.getColor().equals(turnoActual) && p.getTipo().equals(tipoPiezaEsperado)) {
                    	
                        if (p.esMovimientoLegal(r, c, filaDestino, colDestino, tablero.getTableroArray())) {
     
                            Pieza destinoOcupado = tablero.getPieza(filaDestino, colDestino);
                            if (destinoOcupado != null && destinoOcupado.getColor().equals(turnoActual)) {
                                continue;
                            }
                            posiblesMovimientos++;
                            filaOrigen = r;
                            colOrigen = c;
                            piezaAMover = p;
                        }
                    }
                }
            }

            if (posiblesMovimientos == 1) {
                tablero.setPieza(filaDestino, colDestino, piezaAMover);
                tablero.setPieza(filaOrigen, colOrigen, null);
                tablero.imprimirTablero();
                System.out.println("Movimiento '" + comando + "' realizado.");

                // Cambiar turno
                turnoActual = (turnoActual.equals("blanco")) ? "negro" : "blanco";
                System.out.println("Turno de las " + turnoActual + ".");
            } else if (posiblesMovimientos > 1) {
     
                System.out.println("Movimiento ambiguo. Varias piezas de ese tipo pueden moverse a " + destinoStr + ".");
                System.out.println("Por ahora, intente movimientos no ambiguos. (Implementar desambiguación es más avanzado).");
            } else {
 
                System.out.println("Movimiento inválido para la pieza " + tipoCharStr + " a " + destinoStr + ". Inténtalo de nuevo.");
            }
        } else {

            System.out.println("Formato de movimiento inválido. Usa [Tipo],[Destino] (ej. P,e4).");
        }
    }

    private List<int[]> obtenerTodosLosMovimientosLegales(String colorJugador, Pieza[][] tableroActual) {
        List<int[]> movimientos = new ArrayList<>();
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Pieza p = tableroActual[r][c];
                if (p != null && p.getColor().equals(colorJugador)) {
                    for (int dr = 0; dr < 8; dr++) {
                        for (int dc = 0; dc < 8; dc++) {
 
                            if (p.esMovimientoLegal(r, c, dr, dc, tableroActual)) {
  
                                Pieza destinoOcupado = tableroActual[dr][dc];
                                if (destinoOcupado != null && destinoOcupado.getColor().equals(colorJugador)) {
                                    continue;
                                }
                                movimientos.add(new int[]{r, c, dr, dc});
                            }
                        }
                    }
                }
            }
        }
        return movimientos;
    }

    private int evaluarTablero(Pieza[][] tableroParaEvaluar) {
        int score = 0;

        Map<String, Integer> valoresPieza = new HashMap<>();
        valoresPieza.put("Peon", 100);
        valoresPieza.put("Caballo", 320);
        valoresPieza.put("Alfil", 330);
        valoresPieza.put("Torre", 500);
        valoresPieza.put("Reina", 900);
        valoresPieza.put("Rey", 20000);

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Pieza p = tableroParaEvaluar[r][c];
                if (p != null) {
                    int valor = valoresPieza.getOrDefault(p.getTipo(), 0);
                    if (p.getColor().equals("blanco")) {
                        score += valor;
                    } else {
                        score -= valor;
                    }
                }
            }
        }
        return score;
    }
 
    private Pieza[][] copiarTablero(Pieza[][] originalBoard) {
        Pieza[][] copia = new Pieza[8][8];
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                copia[r][c] = originalBoard[r][c];
            }
        }
        return copia;
    }

    private void ejecutarMovimientoIA(String botColor) {
        System.out.println("Turno de la IA (" + botColor + "). La IA está pensando profundamente...");

        int profundidadMaxima = 3;

        List<int[]> movimientosLegales = obtenerTodosLosMovimientosLegales(botColor, tablero.getTableroArray());
        
        int mejorPuntuacion = botColor.equals("blanco") ? NEG_INFINITY : POS_INFINITY;
        int[] mejorMovimiento = null;

        if (movimientosLegales.isEmpty()) {
            System.out.println("La IA no tiene movimientos legales. ¡Fin del juego!");
            running = false;
            return;
        }

        int alpha = NEG_INFINITY;
        int beta = POS_INFINITY;

        String oponenteColor = botColor.equals("blanco") ? "negro" : "blanco";
        
        for (int[] move : movimientosLegales) {
            int filaOrigen = move[0];
            int colOrigen = move[1];
            int filaDestino = move[2];
            int colDestino = move[3];

            Pieza[][] tempTablero = tablero.copiarTableroArray();
            Pieza piezaAMover = tempTablero[filaOrigen][colOrigen];
            
            tempTablero[filaDestino][colDestino] = piezaAMover;
            tempTablero[filaOrigen][colOrigen] = null;

            int puntuacionActual = minimaxAlphaBeta(tempTablero, profundidadMaxima - 1, alpha, beta, oponenteColor);

            if (botColor.equals("blanco")) {
                if (puntuacionActual > mejorPuntuacion) {
                    mejorPuntuacion = puntuacionActual;
                    mejorMovimiento = move;
                }
                alpha = Math.max(alpha, puntuacionActual);
            } else {
                if (puntuacionActual < mejorPuntuacion) {
                    mejorPuntuacion = puntuacionActual;
                    mejorMovimiento = move;
                }
                beta = Math.min(beta, puntuacionActual);
            }
            
            if (beta <= alpha) {
                break;
            }
        }

        if (mejorMovimiento != null) {
            int filaOrigen = mejorMovimiento[0];
            int colOrigen = mejorMovimiento[1];
            int filaDestino = mejorMovimiento[2];
            int colDestino = mejorMovimiento[3];

            Pieza piezaAMover = tablero.getPieza(filaOrigen, colOrigen);
            
            tablero.setPieza(filaDestino, colDestino, piezaAMover);
            tablero.setPieza(filaOrigen, colOrigen, null);
            tablero.imprimirTablero();

            System.out.println("La IA movió " + piezaAMover.getTipo() + " de " + (char)('a' + colOrigen) + (8 - filaOrigen) +
                               " a " + (char)('a' + colDestino) + (8 - filaDestino) + ". (Puntuación calculada: " + mejorPuntuacion + ")");
            
            turnoActual = oponenteColor;
            System.out.println("Turno de las " + turnoActual + ".");
        } else {
            
            System.err.println("Error interno: La IA no pudo determinar el mejor movimiento. ¡Fin inesperado!");
            running = false;
        }
    }

    private int minimaxAlphaBeta(Pieza[][] currentBoard, int depth, int alpha, int beta, String currentPlayerColor) {
        
        if (depth == 0) {
            return evaluarTablero(currentBoard);
        }

        List<int[]> movimientosLegales = obtenerTodosLosMovimientosLegales(currentPlayerColor, currentBoard);

        if (movimientosLegales.isEmpty()) {
            
            return evaluarTablero(currentBoard);
        }

        String nextPlayerColor = currentPlayerColor.equals("blanco") ? "negro" : "blanco";

        if (currentPlayerColor.equals("blanco")) {
            int maxEval = NEG_INFINITY;
            for (int[] move : movimientosLegales) {
                
                Pieza[][] tempBoard = copiarTablero(currentBoard);
                
                Pieza piezaAMover = tempBoard[move[0]][move[1]];
                tempBoard[move[2]][move[3]] = piezaAMover;
                tempBoard[move[0]][move[1]] = null;

                int eval = minimaxAlphaBeta(tempBoard, depth - 1, alpha, beta, nextPlayerColor);
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);

                if (beta <= alpha) {
                    break;
                }
            }
            return maxEval;
        }

        else {
            int minEval = POS_INFINITY;
            for (int[] move : movimientosLegales) {
            	
                Pieza[][] tempBoard = copiarTablero(currentBoard);

                Pieza piezaAMover = tempBoard[move[0]][move[1]];
                tempBoard[move[2]][move[3]] = piezaAMover;
                tempBoard[move[0]][move[1]] = null;

                int eval = minimaxAlphaBeta(tempBoard, depth - 1, alpha, beta, nextPlayerColor);
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);

                if (beta <= alpha) {
                    break;
                }
            }
            return minEval;
        }
    }
}
