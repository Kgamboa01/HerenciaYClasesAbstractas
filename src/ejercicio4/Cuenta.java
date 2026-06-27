package ejercicio4;

public abstract class Cuenta {

    // Atributo
    protected double saldo;

    // Constructor
    public Cuenta(double saldo) {
        this.saldo = saldo;
    }

    // Metodos
    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Depósito realizado correctamente.");
    }

    public void retirar(double monto) {

        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro realizado correctamente.");
        } else {
            System.out.println("Fondos insuficientes.");
        }

    }

    public void mostrarSaldo() {
        System.out.println("Saldo actual: ₡" + saldo);
    }
}