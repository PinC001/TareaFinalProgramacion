package deitelchapter8Ej11;

public class PruebaLuzSemaforo {
    public static void main(String[] args) {
        System.out.println("Duraciones de las luces del semáforo:");

        for (LuzSemaforo luz : LuzSemaforo.values()) {
            System.out.printf("%s: %d segundos%n", luz, luz.obtenerDuracion());
        }
    }
}
