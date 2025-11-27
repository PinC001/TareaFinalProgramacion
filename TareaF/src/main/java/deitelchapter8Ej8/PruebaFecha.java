package deitelchapter8Ej8;

public class PruebaFecha {
    public static void main(String[] args) {
        // Caso a: Cambio de mes
        Fecha fecha1 = new Fecha(1, 31, 2025);
        System.out.println("Caso a: Cambio de mes");
        for (int i = 0; i < 2; i++) {
            System.out.println(fecha1);
            fecha1.siguienteDia();
        }
        // Caso b: Cambio de año
        Fecha fecha2 = new Fecha(12, 31, 2025);
        System.out.println("\nCaso b: Cambio de año");
        for (int i = 0; i < 2; i++) {
            System.out.println(fecha2);
            fecha2.siguienteDia();
        }
    }
}
