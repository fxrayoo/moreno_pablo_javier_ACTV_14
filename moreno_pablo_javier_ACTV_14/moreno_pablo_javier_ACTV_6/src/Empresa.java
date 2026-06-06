import java.util.ArrayList;
import java.util.List;

public class Empresa {
    private String cif;
    private String razonSocial;
    private String direccion;
    private String telefono;
    private List<Cliente> clientes = new ArrayList<>();
    private List<Empleado> empleados = new ArrayList<>();

    public Empresa(String cif, String razonSocial, String direccion, String telefono) {
        this.cif = cif;
        this.razonSocial = razonSocial;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }
}
