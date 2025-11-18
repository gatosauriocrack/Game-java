public class Reina extends Pieza {
    public Reina(String color) {
        super(color, color.equals("blanco") ? "\u2655" : "\u265b", "Reina"); // Símbolos Unicode
    }

    @Override
    public boolean esMovimientoLegal(int filaOrigen, int colOrigen, int filaDestino, int colDestino, Pieza[][] tablero) {
        // Validación básica de destino dentro del tablero
        if (filaDestino < 0 || filaDestino >= 8 || colDestino < 0 || colDestino >= 8) {
            return false;
        }

        // Las reinas se mueven en horizontal, vertical o diagonal (combinación de Torre y Alfil)
        boolean esHorizontalOVertical = (filaOrigen == filaDestino || colOrigen == colDestino);
        boolean esDiagonal = (Math.abs(filaDestino - filaOrigen) == Math.abs(colDestino - colOrigen));

        if (esHorizontalOVertical || esDiagonal) {
            // No puede haber piezas en medio
            if (hayPiezaEnMedio(filaOrigen, colOrigen, filaDestino, colDestino, tablero)) {
                return false;
            }
            // La casilla de destino debe estar vacía o tener una pieza enemiga
            Pieza piezaDestino = tablero[filaDestino][colDestino];
            return piezaDestino == null || !piezaDestino.getColor().equals(this.getColor());
        }
        return false;
    }
}
