package deitelchapter8Ej16;

public class PruebaFecha {
    public static void main(String[] args) {
        // Constructor con enteros
        Fecha f1 = new Fecha(6, 15, 1992);
        System.out.println("Formato numérico: " + f1.formatoNumerico());
        System.out.println("Formato texto: " + f1.formatoTexto());
        System.out.println("Formato día del año: " + f1.formatoDiaDelAnio());

        // Constructor con nombre de mes
        Fecha f2 = new Fecha("Junio", 15, 1992);
        System.out.println("\nFormato numérico: " + f2.formatoNumerico());
        System.out.println("Formato texto: " + f2.formatoTexto());
        System.out.println("Formato día del año: " + f2.formatoDiaDelAnio());

        // Constructor con día del año
        Fecha f3 = new Fecha(167, 1992); // 167º día del año
        System.out.println("\nFormato numérico: " + f3.formatoNumerico());
        System.out.println("Formato texto: " + f3.formatoTexto());
        System.out.println("Formato día del año: " + f3.formatoDiaDelAnio());
    }
}
