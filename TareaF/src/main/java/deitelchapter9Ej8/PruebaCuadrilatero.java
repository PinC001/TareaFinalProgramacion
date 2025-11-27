package deitelchapter9Ej8;

public class PruebaCuadrilatero {
    public static void main(String[] args) {
        Trapezoide t = new Trapezoide(0,0, 4,0, 3,3, 1,3);
        System.out.println("Área del trapezoide: " + t.area(4, 2, 3));

        Paralelogramo p = new Paralelogramo(5, 3, 0,0, 5,0, 6,3, 1,3);
        System.out.println("Área del paralelogramo: " + p.area());

        Rectangulo r = new Rectangulo(4, 6, 0,0, 4,0, 4,6, 0,6);
        System.out.println("Área del rectángulo: " + r.area());

        Cuadrado c = new Cuadrado(5, 0,0, 5,0, 5,5, 0,5);
        System.out.println("Área del cuadrado: " + c.area());
    }
}
