package ejercicio2;

public class MainEjercicio2 {

    public static void main(String[] args) {
        Rectangulo rectangulo = new Rectangulo(8, 5);
        Circulo circulo = new Circulo(4);

        System.out.println("RECTÁNGULO");
        System.out.println("Área: " + rectangulo.calcularArea());
        System.out.println("Perímetro: " + rectangulo.calcularPerimetro());

        System.out.println();

        System.out.println("CÍRCULO");
        System.out.println("Área: " + circulo.calcularArea());
        System.out.println("Perímetro: " + circulo.calcularPerimetro());
    }
}
