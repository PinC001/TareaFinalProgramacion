package deitelchapter8Ej19;

public class TresEnRaya {
    private int[][] tablero; // 3x3
    private int jugadorActual; // 1 o 2

    // Constructor: inicializa tablero vacío
    public TresEnRaya() {
        tablero = new int[3][3];
        jugadorActual = 1; // empieza jugador 1
    }

    // Mostrar tablero
    public void mostrarTablero() {
        System.out.println("Tablero:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                char simbolo;
                if (tablero[i][j] == 0) simbolo = '-';
                else if (tablero[i][j] == 1) simbolo = 'X';
                else simbolo = 'O';
                System.out.print(simbolo + " ");
            }
            System.out.println();
        }
    }

    // Intentar movimiento
    public boolean hacerMovimiento(int fila, int columna) {
        if (fila < 0 || fila >= 3 || columna < 0 || columna >= 3) {
            System.out.println("Movimiento fuera de rango.");
            return false;
        }
        if (tablero[fila][columna] != 0) {
            System.out.println("Casilla ocupada.");
            return false;
        }
        tablero[fila][columna] = jugadorActual;
        return true;
    }

    // Cambiar turno
    public void cambiarTurno() {
        jugadorActual = (jugadorActual == 1) ? 2 : 1;
    }

    // Verificar ganador
    public int verificarGanador() {
        // Filas
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] != 0 && tablero[i][0] == tablero[i][1] && tablero[i][1] == tablero[i][2]) {
                return tablero[i][0];
            }
        }
        // Columnas
        for (int j = 0; j < 3; j++) {
            if (tablero[0][j] != 0 && tablero[0][j] == tablero[1][j] && tablero[1][j] == tablero[2][j]) {
                return tablero[0][j];
            }
        }
        // Diagonales
        if (tablero[0][0] != 0 && tablero[0][0] == tablero[1][1] && tablero[1][1] == tablero[2][2]) {
            return tablero[0][0];
        }
        if (tablero[0][2] != 0 && tablero[0][2] == tablero[1][1] && tablero[1][1] == tablero[2][0]) {
            return tablero[0][2];
        }
        return 0; // sin ganador
    }

    // Verificar empate
    public boolean esEmpate() {
        if (verificarGanador() != 0) return false;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == 0) return false;
            }
        }
        return true;
    }

    // Obtener jugador actual
    public int getJugadorActual() {
        return jugadorActual;
    }
}