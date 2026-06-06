public class Cono extends Circulo {
    private float altura;
    private String color;

    public Cono(float centroX, float centroY, float radio, float altura, String color) {
        super(centroX, centroY, radio);
        this.altura = altura;
        this.color = color;
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println(" altura=" + altura + " color=" + color);
    }
}
