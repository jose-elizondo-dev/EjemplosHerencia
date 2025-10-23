package HerenciaFigura;

public class Rectangulo extends Figura{

    private double largo;
    private double ancho;

    public Rectangulo(double largo, double ancho){
        this.ancho = ancho;
        this.largo = largo;
    }

    public double calcularArea() {
        return largo * ancho;
    }

    public double calcularPerimetro() {
        return (largo + ancho) * 2;
    }
}
