package deitelchapter8Ej7;

public class Tiempo2 {
    // Atributo privado para representar el tiempo como el número de segundos
    private int totalSegundos;

    // Constantes
    private static final int SEGUNDOS_POR_HORA = 3600;
    private static final int SEGUNDOS_POR_MINUTO = 60;
    private static final int SEGUNDOS_POR_DIA = 24 * SEGUNDOS_POR_HORA;

    // Constructores
    public Tiempo2() { this(0, 0, 0); }
    public Tiempo2(int h) { this(h, 0, 0); }
    public Tiempo2(int h, int m) { this(h, m, 0); }
    public Tiempo2(int h, int m, int s) { establecerTiempo(h, m, s); }
    public Tiempo2(Tiempo2 tiempo) { this.totalSegundos = tiempo.totalSegundos; }

    // Establecer tiempo validando
    public void establecerTiempo(int h, int m, int s) {
        int horaValida = (h >= 0 && h < 24) ? h : 0;
        int minutoValido = (m >= 0 && m < 60) ? m : 0;
        int segundoValido = (s >= 0 && s < 60) ? s : 0;

        totalSegundos = horaValida * SEGUNDOS_POR_HORA +
                        minutoValido * SEGUNDOS_POR_MINUTO +
                        segundoValido;
    }

    // Métodos establecer
    public void establecerHora(int h) { establecerTiempo(h, obtenerMinuto(), obtenerSegundo()); }
    public void establecerMinuto(int m) { establecerTiempo(obtenerHora(), m, obtenerSegundo()); }
    public void establecerSegundo(int s) { establecerTiempo(obtenerHora(), obtenerMinuto(), s); }

    // Métodos obtener
    public int obtenerHora() { return totalSegundos / SEGUNDOS_POR_HORA; }
    public int obtenerMinuto() { return (totalSegundos % SEGUNDOS_POR_HORA) / SEGUNDOS_POR_MINUTO; }
    public int obtenerSegundo() { return totalSegundos % SEGUNDOS_POR_MINUTO; }

    // Métodos nuevos
    public void tictac() {
        totalSegundos = (totalSegundos + 1) % SEGUNDOS_POR_DIA;
    }

    public void incrementarMinuto() {
        totalSegundos = (totalSegundos + SEGUNDOS_POR_MINUTO) % SEGUNDOS_POR_DIA;
    }

    public void incrementarHora() {
        totalSegundos = (totalSegundos + SEGUNDOS_POR_HORA) % SEGUNDOS_POR_DIA;
    }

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
