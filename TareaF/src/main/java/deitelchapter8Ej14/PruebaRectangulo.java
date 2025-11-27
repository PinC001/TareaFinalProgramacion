package deitelchapter8Ej14;

public class PruebaRectangulo {
    public static void main(String[] args) {
        try {
            // Rectángulo válido
            Rectangulo r1 = new Rectangulo(0, 0, 4, 0, 4, 3, 0, 3);
            System.out.println("Rectángulo 1: " + r1);

            // Cuadrado válido
            Rectangulo r2 = new Rectangulo(0, 0, 5, 0, 5, 5, 0, 5);
            System.out.println("Rectángulo 2: " + r2);

            // Caso inválido
            Rectangulo r3 = new Rectangulo(0, 0, 25, 0, 25, 5, 0, 5);
            System.out.println("Rectángulo 3: " + r3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear rectángulo: " + e.getMessage());
        }
    }
}
