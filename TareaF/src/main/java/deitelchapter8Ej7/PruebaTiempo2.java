package deitelchapter8Ej7;

public class PruebaTiempo2 {
	
    public static void main(String[] args) {
        // Caso a: Incrementar el minuto
        Tiempo2 tiempo1 = new Tiempo2(10, 59, 30);
        System.out.println("Antes de incrementar minuto: " + tiempo1.aStringUniversal());
        tiempo1.incrementarMinuto();
        System.out.println("Después de incrementar minuto: " + tiempo1.aStringUniversal());

        // Caso b: Incrementar la hora
        Tiempo2 tiempo2 = new Tiempo2(5, 30, 45);
        System.out.println("\nAntes de incrementar hora: " + tiempo2.aStringUniversal());
        tiempo2.incrementarHora();
        System.out.println("Después de incrementar hora: " + tiempo2.aStringUniversal());

        // Caso c: Incrementar el tiempo al siguiente día
        Tiempo2 tiempo3 = new Tiempo2(23, 59, 59);
        System.out.println("\nAntes de tictac: " + tiempo3.toString());
        tiempo3.tictac();
        System.out.println("Después de tictac: " + tiempo3.toString());
    }
}
