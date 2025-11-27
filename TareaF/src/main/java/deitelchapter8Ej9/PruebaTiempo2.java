package deitelchapter8Ej9;

public class PruebaTiempo2 {
    public static void main(String[] args) {
        Tiempo2 tiempo = new Tiempo2();

        // Intento válido
        if (!tiempo.establecerHora(15))
            System.out.println("Error: hora inválida");
        if (!tiempo.establecerMinuto(45))
            System.out.println("Error: minuto inválido");
        if (!tiempo.establecerSegundo(30))
            System.out.println("Error: segundo inválido");

        System.out.println("Hora válida: " + tiempo.aStringUniversal());

        // Intento inválido
        if (!tiempo.establecerHora(25))
            System.out.println("Error: hora inválida");
        if (!tiempo.establecerMinuto(75))
            System.out.println("Error: minuto inválido");
        if (!tiempo.establecerSegundo(-5))
            System.out.println("Error: segundo inválido");

        System.out.println("Después de intentos inválidos: " + tiempo.aStringUniversal());
    }
}
