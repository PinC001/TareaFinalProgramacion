package deitelchapter9Ej8;

public class Cuadrado extends Rectangulo {
    private double lado;

    public Cuadrado(double lado,
                    double x1, double y1, double x2, double y2,
                    double x3, double y3, double x4, double y4) {
        super(lado, lado, x1, y1, x2, y2, x3, y3, x4, y4);
        this.lado = lado;
    }

    @Override
    public double area() {
        return lado * lado;
    }
}
