package deitelchapter8Ej13;

public class PruebaFechaYTiempo {
	
    public static void main(String[] args) {
        // Crear un objeto con fecha y hora cerca del cambio de día
        FechaYTiempo fyTiempo = new FechaYTiempo(23, 30, 0, 31, 12, 2025);
        System.out.println("Estado inicial:");
        System.out.println("Universal: " + fyTiempo.aStringUniversal());
        System.out.println("Estándar: " + fyTiempo.aStringEstandar());

        // Incrementar hora para pasar al siguiente día
        fyTiempo.incrementarHora();
        System.out.println("\nDespués de incrementar una hora:");
        System.out.println("Universal: " + fyTiempo.aStringUniversal());
        System.out.println("Estándar: " + fyTiempo.aStringEstandar());
    }
}
