public class Cliente extends Persona {
    private String empresaTrabajo;
    private double comision;

    public Cliente(String codigo, String nombre, String fechaNacimiento, String telefono,
            String empresaTrabajo, double comision) {
        super(codigo, nombre, fechaNacimiento, telefono);
        this.empresaTrabajo = empresaTrabajo;
        this.comision = comision;
    }
}
