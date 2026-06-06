public class Punto {
    protected float centroX;

    protected float centroY;

    public Punto(float centroX, float centroY) {
        this.centroX = centroX;
        this.centroY = centroY;
    }

    public void imprimir() {
        System.out.print("centroX=" + centroX + " centroY=" + centroY);
    }
}
