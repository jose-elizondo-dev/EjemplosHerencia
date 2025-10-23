package HerenciaFigura;

public class Circulo extends Figura {

    private double radio;

    public Circulo(double radio){
        this.radio = radio;
    }

    public double calcularPerimetro() {
        return 2 * 3.14 * radio;
    }

    public double calcularArea() {
        return 3.14 * (radio * radio);
    }
}
