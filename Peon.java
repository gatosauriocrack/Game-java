public class Peon extends Pieza {
    public Peon(String color) {
        super(color, color.equals("blanco") ? "\u2659" : "\u265f", "Peon"); // Símbolos Unicode
    }

    @Override
    public boolean esMovimientoLegal(int filaOrigen, int colOrigen, int filaDestino, int colDestino, Pieza[][] tablero) {
        // Validación básica de destino dentro del tablero
        if (filaDestino < 0 || filaDestino >= 8 || colDestino < 0 || colDestino >= 8) {
            return false;
        }
        
        int direccion = (this.getColor().equals("blanco")) ? -1 : 1; // Blanco: -1 (hacia arriba), Negro: +1 (hacia abajo)

        // Movimiento hacia adelante (1 casilla)
        if (colOrigen == colDestino && filaDestino == filaOrigen + direccion) {
            return tablero[filaDestino][colDestino] == null; // Casilla de destino debe estar vacía
        }

        // Primer movimiento (2 casillas)
        if (colOrigen == colDestino && filaDestino == filaOrigen + 2 * direccion) {
            if ((this.getColor().equals("blanco") && filaOrigen == 6) || // Peón blanco en su fila inicial
                (this.getColor().equals("negro") && filaOrigen == 1)) { // Peón negro en su fila inicial
                // Ambas casillas adelante deben estar vacías
                return tablero[filaDestino][colDestino] == null && tablero[filaOrigen + direccion][colDestino] == null;
            }
        }

        // Captura diagonal
        if (Math.abs(colDestino - colOrigen) == 1 && filaDestino == filaOrigen + direccion) {
            return tablero[filaDestino][colDestino] != null && !tablero[filaDestino][colDestino].getColor().equals(this.getColor()); // Debe haber una pieza enemiga
        }

        // TODO: Implementar En Passant si es necesario (es un movimiento avanzado)
        
        return false;
    }
}
