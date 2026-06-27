package ejercicio3;

public class MainEjercicio3 {

    public static void main(String[] args) {

        Empleado empleado = new EmpleadoGeneral(
                "Juan",
                "Perez",
                "Programador");

        EmpleadoRH recursosHumanos = new EmpleadoRH(
                "Maria",
                "Gomez");

        empleado.trabajar();

        System.out.println("Salario diario: ₡" + empleado.calcularSalario());

        System.out.println();

        recursosHumanos.contratarEmpleado(empleado);
    }
}
