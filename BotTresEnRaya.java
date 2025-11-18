import java.util.Random;
import java.util.ArrayList;

class BotTresEnRaya {
    private Random random;

    public BotTresEnRaya(Random random) {
        this.random = random;
    }

    public int obtenerMovimientoBot(char[][] tablero, int nivelDificultad) {
        switch (nivelDificultad) {
            case 1:
                // Nivel Normal: Aleatorio
                return obtenerMovimientoNormal(tablero);
            case 2:
                // Nivel Difícil: Bloquea al jugador
                return obtenerMovimientoDificil(tablero);
            case 3:
                // Nivel Extremo: Algoritmo minimax (simple)
                return obtenerMovimientoExtremo(tablero);
            default:
                return -1;
        }
    }

    private int obtenerMovimientoNormal(char[][] tablero) {
        ArrayList<Integer> movimientosDisponibles = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') {
                    movimientosDisponibles.add(i * 3 + j + 1);
                }
            }
        }
        return movimientosDisponibles.get(random.nextInt(movimientosDisponibles.size()));
    }

    private int obtenerMovimientoDificil(char[][] tablero) {
        // Bloquear al jugador (X) si está a punto de ganar
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') {
                    tablero[i][j] = 'X';
                    if (verificarGanador(tablero, 'X')) {
                        tablero[i][j] = ' ';
                        return i * 3 + j + 1;
                    }
                    tablero[i][j] = ' ';
                }
            }
        }

        // Si no hay que bloquear, tomar una esquina
        int[] esquinas = {1, 3, 7, 9};
        for (int esquina : esquinas) {
            if (tablero[(esquina - 1) / 3][(esquina - 1) % 3] == ' ') {
                return esquina;
            }
        }

        // Si no, tomar el centro
        if (tablero[1][1] == ' ') {
            return 5;
        }

        // Si no, cualquier otro movimiento aleatorio
        return obtenerMovimientoNormal(tablero);
    }

    private int obtenerMovimientoExtremo(char[][] tablero) {
        // Lógica del bot para ganar
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') {
                    tablero[i][j] = 'O';
                    if (verificarGanador(tablero, 'O')) {
                        tablero[i][j] = ' ';
                        return i * 3 + j + 1;
                    }
                    tablero[i][j] = ' ';
                }
            }
        }

        // Lógica para bloquear al jugador
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') {
                    tablero[i][j] = 'X';
                    if (verificarGanador(tablero, 'X')) {
                        tablero[i][j] = ' ';
                        return i * 3 + j + 1;
                    }
                    tablero[i][j] = ' ';
                }
            }
        }

        // Tomar el centro si está libre
        if (tablero[1][1] == ' ') {
            return 5;
        }

        // Tomar una esquina si está libre
        int[] esquinas = {1, 3, 7, 9};
        for (int esquina : esquinas) {
            if (tablero[(esquina - 1) / 3][(esquina - 1) % 3] == ' ') {
                return esquina;
            }
        }
        
        // Tomar un lado si está libre
        int[] lados = {2, 4, 6, 8};
        for (int lado : lados) {
            if (tablero[(lado - 1) / 3][(lado - 1) % 3] == ' ') {
                return lado;
            }
        }
        
        return -1;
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
}
