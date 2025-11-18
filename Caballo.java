public class Caballo extends Pieza {
    public Caballo(String color) {
        super(color, color.equals("blanco") ? "\u2658" : "\u265e", "Caballo"); // Símbolos Unicode
    }

    @Override
    public boolean esMovimientoLegal(int filaOrigen, int colOrigen, int filaDestino, int colDestino, Pieza[][] tablero) {
        // Validación básica de destino dentro del tablero
        if (filaDestino < 0 || filaDestino >= 8 || colDestino < 0 || colDestino >= 8) {
            return false;
        }
        
        // Los caballos se mueven en forma de "L"
        int dFila = Math.abs(filaDestino - filaOrigen);
        int dCol = Math.abs(colDestino - colOrigen);

        // Movimientos en L: (2,1) o (1,2)
        boolean esL = (dFila == 2 && dCol == 1) || (dFila == 1 && dCol == 2);

        if (esL) {
            // Los caballos pueden saltar sobre otras piezas, así que no se verifica hayPiezaEnMedio
            Pieza piezaDestino = tablero[filaDestino][colDestino];
            return piezaDestino == null || !piezaDestino.getColor().equals(this.getColor());
        }
        return false;
    }
}
