package deitelchapter9Ej8;

public class Paralelogramo extends Trapezoide {
    private double base;
    private double altura;

    public Paralelogramo(double base, double altura,
                         double x1, double y1, double x2, double y2,
                         double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
        this.base = base;
        this.altura = altura;
    }

    public double area() {
        return base * altura;
    }
}
