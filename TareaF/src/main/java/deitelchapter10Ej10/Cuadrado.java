package deitelchapter10Ej10;

public class Cuadrado extends FiguraBidimensional {
    private double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double obtenerArea() {
        return lado * lado;
    }

    @Override
    public String toString() {
        return String.format("Cuadrado de lado %.2f", lado);
    }
}
