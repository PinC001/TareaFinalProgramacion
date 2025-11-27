package deitelchapter8Ej12;

public class PruebaComplejo {
    public static void main(String[] args) {
        // Crear dos números complejos
        Complejo c1 = new Complejo(3.5, 2.7);
        Complejo c2 = new Complejo(1.2, 4.8);

        // Mostrar los números originales
        System.out.println("Número complejo 1: " + c1);
        System.out.println("Número complejo 2: " + c2);

        // Suma
        Complejo suma = c1.sumar(c2);
        System.out.println("Suma: " + suma);

        // Resta
        Complejo resta = c1.restar(c2);
        System.out.println("Resta: " + resta);

        // Usando constructor sin argumentos
        Complejo c3 = new Complejo();
        System.out.println("Número complejo por defecto: " + c3);
    }
}
