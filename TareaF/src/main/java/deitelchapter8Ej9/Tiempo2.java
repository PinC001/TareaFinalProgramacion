package deitelchapter8Ej9;

public class Tiempo2 {
    private int totalSegundos;

    private static final int SEGUNDOS_POR_HORA = 3600;
    private static final int SEGUNDOS_POR_MINUTO = 60;

    // Constructores
    public Tiempo2() { this(0, 0, 0); }
    public Tiempo2(int h) { this(h, 0, 0); }
    public Tiempo2(int h, int m) { this(h, m, 0); }
    public Tiempo2(int h, int m, int s) { establecerTiempo(h, m, s); }

    // Establecer tiempo completo con validación interna
    public void establecerTiempo(int h, int m, int s) {
        if (h >= 0 && h < 24 && m >= 0 && m < 60 && s >= 0 && s < 60) {
            totalSegundos = h * SEGUNDOS_POR_HORA + m * SEGUNDOS_POR_MINUTO + s;
        } else {
            totalSegundos = 0; // estado consistente por defecto
        }
    }

    // Métodos establecer individuales con retorno booleano
    public boolean establecerHora(int h) {
        if (h >= 0 && h < 24) {
            establecerTiempo(h, obtenerMinuto(), obtenerSegundo());
            return true;
        }
        return false;
    }

    public boolean establecerMinuto(int m) {
        if (m >= 0 && m < 60) {
            establecerTiempo(obtenerHora(), m, obtenerSegundo());
            return true;
        }
        return false;
    }

    public boolean establecerSegundo(int s) {
        if (s >= 0 && s < 60) {
            establecerTiempo(obtenerHora(), obtenerMinuto(), s);
            return true;
        }
        return false;
    }

    // Métodos obtener
    public int obtenerHora() { return totalSegundos / SEGUNDOS_POR_HORA; }
    public int obtenerMinuto() { return (totalSegundos % SEGUNDOS_POR_HORA) / SEGUNDOS_POR_MINUTO; }
    public int obtenerSegundo() { return totalSegundos % SEGUNDOS_POR_MINUTO; }

    // Representaciones
    public String aStringUniversal() {
        return String.format("%02d:%02d:%02d", obtenerHora(), obtenerMinuto(), obtenerSegundo());
    }

    public String toString() {
        return String.format("%d:%02d:%02d %s",
                ((obtenerHora() == 0 || obtenerHora() == 12) ? 12 : obtenerHora() % 12),
                obtenerMinuto(), obtenerSegundo(),
                (obtenerHora() < 12 ? "AM" : "PM"));
    }
}
