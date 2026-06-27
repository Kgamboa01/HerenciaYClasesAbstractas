package ejercicio3;

public abstract class Empleado {

    //Atributos
    protected String nombre;
    protected String apellidos;
    protected String puesto;

    //Constantes
    public static final int HORAS_TRABAJADAS_DIA = 8;
    public static final double PAGO_HORA = 2500;

    //Constructor
    public Empleado(String nombre, String apellidos, String puesto) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
    }

    //Metodos
    public void trabajar() {
        System.out.println(nombre + " esta trabajando como " + puesto + ".");
    }

    public double calcularSalario() {
        return HORAS_TRABAJADAS_DIA * PAGO_HORA;
    }
}
