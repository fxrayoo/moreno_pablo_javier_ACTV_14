public abstract class Persona {
    protected String codigo;

    protected String nombre;

    protected String fechaNacimiento;

    protected String telefono;

    protected Persona(String codigo, String nombre, String fechaNacimiento, String telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
    }
}
