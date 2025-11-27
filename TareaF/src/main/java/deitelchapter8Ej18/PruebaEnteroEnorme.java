package deitelchapter8Ej18;

public class PruebaEnteroEnorme {
    public static void main(String[] args) {
        EnteroEnorme n1 = new EnteroEnorme("1234567890123456789012345678901234567890");
        EnteroEnorme n2 = new EnteroEnorme("987654321098765432109876543210987654321");

        System.out.println("Número 1: " + n1.salida());
        System.out.println("Número 2: " + n2.salida());

        EnteroEnorme suma = n1.sumar(n2);
        System.out.println("Suma: " + suma.salida());

        EnteroEnorme resta = n1.restar(n2);
        System.out.println("Resta: " + resta.salida());

        System.out.printf("¿n1 igual a n2? %b%n", n1.esIgualA(n2));
        System.out.printf("¿n1 mayor que n2? %b%n", n1.esMayorQue(n2));
        System.out.printf("¿n1 menor o igual a n2? %b%n", n1.esMenorOIgualA(n2));
        System.out.printf("¿n1 es cero? %b%n", n1.esCero());
    }
}
