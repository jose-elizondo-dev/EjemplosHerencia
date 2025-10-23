package HerenciaEmpleado;

public class EmpleadoRH extends Empleado {
    public EmpleadoRH(String nombre, String apellidos, String puesto) {
        super(nombre, apellidos, puesto);
    }

    public void contratarEmpleado(String nuevoEmpleado) {
        System.out.println("El empleado " + nombre + " contrata a " + nuevoEmpleado + ".");
    }
}
