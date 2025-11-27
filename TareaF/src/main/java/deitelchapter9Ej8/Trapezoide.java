package deitelchapter9Ej8;

public class Trapezoide extends Cuadrilatero {
    public Trapezoide(double x1, double y1, double x2, double y2,
                      double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
    }

    // Área aproximada usando fórmula del trapecio
    public double area(double baseMayor, double baseMenor, double altura) {
        return (baseMayor + baseMenor) * altura / 2.0;
    }
}
