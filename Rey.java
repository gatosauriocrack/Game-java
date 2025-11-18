public class Rey extends Pieza {
    public Rey(String color) {
        super(color, color.equals("blanco") ? "\u2654" : "\u265a", "Rey"); // Símbolos Unicode
    }

    @Override
    public boolean esMovimientoLegal(int filaOrigen, int colOrigen, int filaDestino, int colDestino, Pieza[][] tablero) {
        // Validación básica de destino dentro del tablero
        if (filaDestino < 0 || filaDestino >= 8 || colDestino < 0 || colDestino >= 8) {
            return false;
        }
        
        // Los reyes se mueven una casilla en cualquier dirección (horizontal, vertical o diagonal)
        int dFila = Math.abs(filaDestino - filaOrigen);
        int dCol = Math.abs(colDestino - colOrigen);

        boolean esUnaCasilla = (dFila <= 1 && dCol <= 1 && (dFila > 0 || dCol > 0)); // Asegura que se mueva al menos una casilla

        if (esUnaCasilla) {
            // La casilla de destino debe estar vacía o tener una pieza enemiga
            Pieza piezaDestino = tablero[filaDestino][colDestino];
            // TODO: Implementar validación de Jaque (el rey no puede moverse a una casilla amenazada)
            // Esto es más complejo y generalmente se maneja a nivel del JuegoAjedrez o una clase de reglas.
            return piezaDestino == null || !piezaDestino.getColor().equals(this.getColor());
        }
        // TODO: Implementar Enroque si es necesario (movimiento especial del rey)
        
        return false;
    }
}
