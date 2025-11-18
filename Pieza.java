public abstract class Pieza {
    protected String color;
    protected String simbolo; // Símbolo Unicode para imprimir en el tablero
    protected String tipo;    // Tipo de pieza (ej. "Peon", "Torre")

    public Pieza(String color, String simbolo, String tipo) {
        this.color = color;
        this.simbolo = simbolo;
        this.tipo = tipo;
    }

    public String getColor() {
        return color;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public String getTipo() {
        return tipo;
    }

    // Este método DEBE ser implementado por cada pieza específica (Peon, Torre, etc.)
    public abstract boolean esMovimientoLegal(int filaOrigen, int colOrigen, int filaDestino, int colDestino, Pieza[][] tablero);

    // Método auxiliar para verificar si hay obstáculos en una línea (útil para Torre, Alfil, Reina)
    protected boolean hayPiezaEnMedio(int filaOrigen, int colOrigen, int filaDestino, int colDestino, Pieza[][] tablero) {
        // Asegurarse de que el movimiento es recto (horizontal, vertical o diagonal)
        boolean esHorizontal = (filaOrigen == filaDestino);
        boolean esVertical = (colOrigen == colDestino);
        boolean esDiagonal = (Math.abs(filaDestino - filaOrigen) == Math.abs(colDestino - colOrigen));

        if (!esHorizontal && !esVertical && !esDiagonal) {
            // Esto no debería llamarse para movimientos no lineales (como caballo)
            // o movimientos inválidos, pero como precaución, si no es un movimiento recto, no hay "piezas en medio"
            return false;
        }

        int filaDir = 0;
        int colDir = 0;

        if (esHorizontal) {
            colDir = (colDestino > colOrigen) ? 1 : -1;
        } else if (esVertical) {
            filaDir = (filaDestino > filaOrigen) ? 1 : -1;
        } else if (esDiagonal) {
            filaDir = (filaDestino > filaOrigen) ? 1 : -1;
            colDir = (colDestino > colOrigen) ? 1 : -1;
        }

        int r = filaOrigen + filaDir;
        int c = colOrigen + colDir;

        // Recorrer las casillas intermedias hasta justo antes del destino
        while (r != filaDestino || c != colDestino) {
            // *** CORRECCIÓN CRÍTICA: Verificar límites antes de acceder al tablero ***
            if (r < 0 || r >= 8 || c < 0 || c >= 8) {
                // Si por alguna razón se sale del tablero, significa que no hay pieza válida en medio en ese camino.
                // Esto maneja casos borde donde el cálculo inicial podría llevar a un -1.
                return false;
            }

            if (tablero[r][c] != null) {
                return true; // Hay una pieza en el camino
            }
            r += filaDir;
            c += colDir;
        }
        return false; // No hay piezas en el camino
    }
}
