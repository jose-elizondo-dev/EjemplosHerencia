package HerenciaEmpleado;

public class Main {
    public static void main(String[] args) {
        Empleado emp = new Empleado("Carlos", "González", "Analista");
        EmpleadoRH rh = new EmpleadoRH("Ana", "Ramírez", "Recursos Humanos");

        emp.trabajar();
        System.out.println("Salario mensual de " + emp.nombre + ": $" + emp.calcularSalario());

        rh.trabajar();
        rh.contratarEmpleado("José López");
        System.out.println("Salario mensual de " + rh.nombre + ": $" + rh.calcularSalario());
    }
}
