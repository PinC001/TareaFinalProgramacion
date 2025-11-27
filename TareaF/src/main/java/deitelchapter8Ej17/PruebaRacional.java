package deitelchapter8Ej17;

public class PruebaRacional {
    public static void main(String[] args) {
        Racional r1 = new Racional(2, 4);   // se reducirá a 1/2
        Racional r2 = new Racional(3, 9);   // se reducirá a 1/3
        Racional r3 = new Racional();       // por defecto 0/1

        System.out.println("Fracción r1: " + r1 + " = " + r1.toDecimal(3));
        System.out.println("Fracción r2: " + r2 + " = " + r2.toDecimal(3));
        System.out.println("Fracción r3 (por defecto): " + r3 + " = " + r3.toDecimal(2));

        // Suma
        Racional suma = r1.sumar(r2);
        System.out.println("Suma: " + suma + " = " + suma.toDecimal(4));

        // Resta
        Racional resta = r1.restar(r2);
        System.out.println("Resta: " + resta + " = " + resta.toDecimal(4));

        // Multiplicación
        Racional producto = r1.multiplicar(r2);
        System.out.println("Multiplicación: " + producto + " = " + producto.toDecimal(4));

        // División
        Racional division = r1.dividir(r2);
        System.out.println("División: " + division + " = " + division.toDecimal(4));
    }
}
