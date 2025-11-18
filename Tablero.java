import java.lang.Math;

public class Tablero {
    private Pieza[][] tablero;

    public Tablero() {
        tablero = new Pieza[8][8];
        inicializarTablero();
    }

    private void inicializarTablero() {
        // Inicializar con null para casillas vacías
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                tablero[r][c] = null;
            }
        }

        // Colocar Peones
        for (int c = 0; c < 8; c++) {
            tablero[1][c] = new Peon("negro");
            tablero[6][c] = new Peon("blanco");
        }

        // Colocar Piezas Negras
        tablero[0][0] = new Torre("negro");
        tablero[0][7] = new Torre("negro");
        tablero[0][1] = new Caballo("negro");
        tablero[0][6] = new Caballo("negro");
        tablero[0][2] = new Alfil("negro");
        tablero[0][5] = new Alfil("negro");
        tablero[0][3] = new Reina("negro");
        tablero[0][4] = new Rey("negro");

        // Colocar Piezas Blancas
        tablero[7][0] = new Torre("blanco");
        tablero[7][7] = new Torre("blanco");
        tablero[7][1] = new Caballo("blanco");
        tablero[7][6] = new Caballo("blanco");
        tablero[7][2] = new Alfil("blanco");
        tablero[7][5] = new Alfil("blanco");
        tablero[7][3] = new Reina("blanco");
        tablero[7][4] = new Rey("blanco");
    }

    // Método para imprimir el tablero con símbolos Unicode, pero SIN colores de fondo.
    public void imprimirTablero() {
        // Encabezado de columnas (a-h)
        System.out.println("   a   b   c   d   e   f   g   h");

        for (int r = 0; r < 8; r++) {
            // Línea superior de cada casilla (ej. "+---+")
            System.out.println("  +---+---+---+---+---+---+---+---+");

            // Número de fila (8-1)
            System.out.print((8 - r) + " "); 
            for (int c = 0; c < 8; c++) {
                System.out.print("|"); // Borde izquierdo de la casilla

                if (tablero[r][c] == null) {
                    System.out.print("   "); // Casilla vacía: 3 espacios
                } else {
                    // Casilla con pieza: imprimir espacio, símbolo de la pieza, espacio
                    System.out.print(" " + tablero[r][c].getSimbolo() + " "); 
                }
            }
            System.out.println("| " + (8 - r)); // Borde derecho y número de fila al final
        }
        
        // Línea inferior final del tablero
        System.out.println("  +---+---+---+---+---+---+---+---+");
        // Pie de columnas (a-h)
        System.out.println("   a   b   c   d   e   f   g   h");
    }

    public Pieza getPieza(int fila, int columna) {
        if (fila >= 0 && fila < 8 && columna >= 0 && columna < 8) {
            return tablero[fila][columna];
        }
        return null;
    }

    public void setPieza(int fila, int columna, Pieza pieza) {
        if (fila >= 0 && fila < 8 && columna >= 0 && columna < 8) {
            tablero[fila][columna] = pieza;
        }
    }

    public Pieza[][] getTableroArray() {
        return tablero;
    }

    public Pieza[][] copiarTableroArray() {
        Pieza[][] copia = new Pieza[8][8];
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                // Asegurarse de que se copia la referencia a la pieza, no un objeto nuevo
                copia[r][c] = this.tablero[r][c];
            }
        }
        return copia;
    }
}
