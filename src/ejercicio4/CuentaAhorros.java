package ejercicio4;

public class CuentaAhorros extends Cuenta {

    // Constructor
    public CuentaAhorros(double saldo) {
        super(saldo);
    }

    @Override
    public void retirar(double monto) {

        if ((saldo - monto) >= 100) {
            saldo -= monto;
            System.out.println("Retiro realizado correctamente.");
        } else {
            System.out.println("No se puede retirar ese monto.");
            System.out.println("La cuenta de ahorros debe mantener un saldo mínimo de ₡100.");
        }
    }
}
