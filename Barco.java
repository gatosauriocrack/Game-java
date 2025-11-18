import java.util.ArrayList;

class Barco {
    private ArrayList<int[]> posiciones;
    private int tamano;
    private boolean hundidoNotificado;

    public Barco(int tamano) {
        this.tamano = tamano;
        this.posiciones = new ArrayList<>();
        this.hundidoNotificado = false;
    }

    public void addParte(int fila, int columna) {
        posiciones.add(new int[]{fila, columna, 0});
    }

    public boolean esImpactado(int fila, int columna) {
        for (int[] parte : posiciones) {
            if (parte[0] == fila && parte[1] == columna) {
                parte[2] = 1;
                return true;
            }
        }
        return false;
    }

    public boolean estaHundido() {
        for (int[] parte : posiciones) {
            if (parte[2] == 0) {
                return false;
            }
        }
        return true;
    }

    public void marcarComoHundidoNotificado() {
        for (int[] parte : posiciones) {
            parte[2] = 2;
        }
        hundidoNotificado = true;
    }

    public boolean fueHundidoNotificado() {
        return hundidoNotificado;
    }

    public ArrayList<int[]> getPosiciones() {
        return posiciones;
    }

    // --- NUEVO MÉTODO AGREGADO ---
    public int getTamano() {
        return tamano;
    }
}
