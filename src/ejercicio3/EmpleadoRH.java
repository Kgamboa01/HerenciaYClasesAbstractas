package ejercicio3;

public class EmpleadoRH extends Empleado {

    //Constructor
    public EmpleadoRH(String nombre, String apellidos) {
        super(nombre, apellidos, "Recursos Humanos");
    }

    //Metodos
    public void contratarEmpleado(Empleado empleado) {

        System.out.println("Empleado contratado:");
        System.out.println("Nombre: " + empleado.nombre + " " + empleado.apellidos);
        System.out.println("Puesto: " + empleado.puesto);

    }
}
