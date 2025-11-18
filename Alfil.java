public class Alfil extends Pieza {
    public Alfil(String color) {
        super(color, color.equals("blanco") ? "\u2657" : "\u265d", "Alfil"); // Símbolos Unicode
    }

    @Override
    public boolean esMovimientoLegal(int filaOrigen, int colOrigen, int filaDestino, int colDestino, Pieza[][] tablero) {
        // Validación básica de destino dentro del tablero
        if (filaDestino < 0 || filaDestino >= 8 || colDestino < 0 || colDestino >= 8) {
            return false;
        }

        // Los alfiles se mueven en diagonal
        if (Math.abs(filaDestino - filaOrigen) == Math.abs(colDestino - colOrigen)) {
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
