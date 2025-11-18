public class Torre extends Pieza {
    public Torre(String color) {
        super(color, color.equals("blanco") ? "\u2656" : "\u265c", "Torre"); // Símbolos Unicode
    }

    @Override
    public boolean esMovimientoLegal(int filaOrigen, int colOrigen, int filaDestino, int colDestino, Pieza[][] tablero) {
        // Validación básica de destino dentro del tablero
        if (filaDestino < 0 || filaDestino >= 8 || colDestino < 0 || colDestino >= 8) {
            return false;
        }

        // Las torres se mueven en horizontal o vertical
        if (filaOrigen == filaDestino || colOrigen == colDestino) {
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
