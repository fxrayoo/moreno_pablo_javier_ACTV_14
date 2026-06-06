public class Empleado extends Persona {
    private String fechaAlta;
    private double salario;

    public Empleado(String codigo, String nombre, String fechaNacimiento, String telefono,
            String fechaAlta, double salario) {
        super(codigo, nombre, fechaNacimiento, telefono);
        this.fechaAlta = fechaAlta;
        this.salario = salario;
    }
}
