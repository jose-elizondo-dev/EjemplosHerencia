package HerenciaEmpleado;

public class Empleado {
    protected String nombre;
    protected String apellidos;
    protected String puesto;

    protected final int HORAS_TRABAJADAS_DIA = 8;
    protected final double PAGO_HORA = 10.0;

    public Empleado(String nombre, String apellidos, String puesto) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
    }

    public void trabajar() {
        System.out.println(nombre + " " + apellidos + " está trabajando como " + puesto + ".");
    }

    public double calcularSalario() {
        int diasPorMes = 4 * 5;
        return HORAS_TRABAJADAS_DIA * PAGO_HORA * diasPorMes;
    }
}
