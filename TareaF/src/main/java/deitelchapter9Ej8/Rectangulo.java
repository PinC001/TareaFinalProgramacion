package deitelchapter9Ej8;

public class Rectangulo extends Paralelogramo {
    private double longitud;
    private double anchura;

    public Rectangulo(double longitud, double anchura,
                      double x1, double y1, double x2, double y2,
                      double x3, double y3, double x4, double y4) {
        super(longitud, anchura, x1, y1, x2, y2, x3, y3, x4, y4);
        this.longitud = longitud;
        this.anchura = anchura;
    }

    @Override
    public double area() {
        return longitud * anchura;
    }
}
