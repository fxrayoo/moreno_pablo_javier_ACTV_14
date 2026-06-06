public class Circulo {
    private Punto centro;
    private float radio;

    public Circulo(float x, float y, float r) {
        this.centro = new Punto(x, y);
        this.radio = r;
    }

    public float getRadio() {
        return radio;
    }

    public void setRadio(float radio) {
        this.radio = radio;
    }

    public float area() {
        return (float) Math.PI * radio * radio;
    }

    public void imprimir() {
        centro.imprimir();
        System.out.print(" r=" + radio + " A=" + area());
    }
}
