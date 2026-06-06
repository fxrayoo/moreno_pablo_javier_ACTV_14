import java.util.ArrayList;
import java.util.List;

public class Director extends Empleado {
    private double comisionDireccion;
    private List<Empleado> empleadosCargo = new ArrayList<>();

    public Director(String codigo, String nombre, String fechaNacimiento, String telefono,
            String fechaAlta, double salario, double comisionDireccion) {
        super(codigo, nombre, fechaNacimiento, telefono, fechaAlta, salario);
        this.comisionDireccion = comisionDireccion;
    }

    public void agregarEmpleado(Empleado empleado) {
        empleadosCargo.add(empleado);
    }

    public List<Empleado> getEmpleadosCargo() {
        return empleadosCargo;
    }
}
