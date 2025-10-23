package HerenciaFigura;

public class Main {
    public static void main(String[] args) {
        Rectangulo rect = new Rectangulo(5, 3);
        Circulo circ = new Circulo(4);

        System.out.println("Área del rectángulo: " + rect.calcularArea());
        System.out.println("Perímetro del rectángulo: " + rect.calcularPerimetro());

        System.out.println("Área del círculo: " + circ.calcularArea());
        System.out.println("Perímetro del círculo: " + circ.calcularPerimetro());
    }
}
