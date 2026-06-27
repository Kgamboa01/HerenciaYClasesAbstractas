package ejercicio4;

public class MainEjercicio4 {

    public static void main(String[] args) {

        Cuenta cuenta = new CuentaCorriente(500);

        System.out.println("CUENTA NORMAL");
        cuenta.mostrarSaldo();

        cuenta.depositar(200);
        cuenta.mostrarSaldo();

        cuenta.retirar(400);
        cuenta.mostrarSaldo();

        System.out.println();

        CuentaAhorros ahorro = new CuentaAhorros(500);

        System.out.println("CUENTA DE AHORROS");
        ahorro.mostrarSaldo();

        ahorro.retirar(450);

        ahorro.mostrarSaldo();

        ahorro.retirar(300);

        ahorro.mostrarSaldo();
    }
}
