package deitelchapter10Ej10;

public class PruebaFiguras {
    public static void main(String[] args) {
        Figura[] figuras = new Figura[6];
        figuras[0] = new Circulo(3.0);
        figuras[1] = new Cuadrado(4.0);
        figuras[2] = new Triangulo(5.0, 2.0);
        figuras[3] = new Esfera(2.5);
        figuras[4] = new Cubo(3.0);
        figuras[5] = new Tetraedro(2.0);

        for (Figura f : figuras) {
            System.out.println(f.toString());

            if (f instanceof FiguraBidimensional) {
                FiguraBidimensional fb = (FiguraBidimensional) f;
                System.out.printf("Área: %.2f\n\n", fb.obtenerArea());
            } else if (f instanceof FiguraTridimensional) {
                FiguraTridimensional ft = (FiguraTridimensional) f;
                System.out.printf("Área superficial: %.2f\n", ft.obtenerArea());
                System.out.printf("Volumen: %.2f\n\n", ft.obtenerVolumen());
            }
        }
    }
}
