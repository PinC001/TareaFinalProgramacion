package deitelchapter8Ej19;
import java.util.Scanner;

public class PruebaTresEnRaya {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    TresEnRaya juego = new TresEnRaya();

    System.out.println("Bienvenido a Tres en Raya!");
    juego.mostrarTablero();

    while (true) {
        System.out.println("Turno del jugador " + juego.getJugadorActual() + " (X=1, O=2)");
        System.out.print("Ingrese fila (0-2): ");
        int fila = sc.nextInt();
        System.out.print("Ingrese columna (0-2): ");
        int columna = sc.nextInt();

        if (juego.hacerMovimiento(fila, columna)) {
            juego.mostrarTablero();

            int ganador = juego.verificarGanador();
            if (ganador != 0) {
                System.out.println("¡Jugador " + ganador + " gana!");
                break;
            } else if (juego.esEmpate()) {
                System.out.println("¡Empate!");
                break;
            }
            juego.cambiarTurno();
        	}
    	}
    	sc.close();
	}
}