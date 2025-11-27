package deitelchapter10Ej10;

public class Triangulo extends FiguraBidimensional {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double obtenerArea() {
        return (base * altura) / 2.0;
    }

    @Override
    public String toString() {
        return String.format("Triángulo de base %.2f y altura %.2f", base, altura);
    }
}
