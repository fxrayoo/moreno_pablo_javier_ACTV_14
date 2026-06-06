public class Circulo extends Punto {
    protected float radio;

    public Circulo(float centroX, float centroY, float radio) {
        super(centroX, centroY);
        this.radio = radio;
    }

    public float area() {
        return (float) Math.PI * radio * radio;
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.print(" radio=" + radio + " area=" + area());
    }
}
