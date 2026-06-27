package ejercicio2;

public class Circulo extends Figura {

    //Atributos
    private double radio;

    //Constructor
    public Circulo(double radio) {
        this.radio = radio;
    }

    //Metodos
    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}
