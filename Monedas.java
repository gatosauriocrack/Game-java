public class Monedas {

    private int saldo;

    public Monedas() {
        this.saldo = 0;
    }
    public void agregarMonedas(int cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
            System.out.println("¡Has ganado " + cantidad + " monedas! Saldo actual: " + this.saldo);
        }
    }
    public boolean gastarMonedas(int cantidad) {
        if (cantidad > 0 && this.saldo >= cantidad) {
            this.saldo -= cantidad;
            System.out.println("Has gastado " + cantidad + " monedas. Saldo actual: " + this.saldo);
            return true;
        } else {
            System.out.println("No tienes suficientes monedas para realizar esta acción. Saldo: " + this.saldo);
            return false;
        }
    }

    public int getSaldo() {
        return this.saldo;
    }
}
