package deitelchapter8Ej13;

import deitelchapter8Ej7.Tiempo2;
import deitelchapter8Ej8.Fecha;

public class FechaYTiempo {
    private Fecha fecha;
    private Tiempo2 tiempo;

    // Constructor
    public FechaYTiempo(int h, int m, int s, int dia, int mes, int anio) {
        tiempo = new Tiempo2(h, m, s);
        fecha = new Fecha(mes, dia, anio);
    }

    // Incrementar hora: si se pasa al siguiente día, llamar a siguienteDia()
    public void incrementarHora() {
        int horaAntes = tiempo.obtenerHora();
        tiempo.incrementarHora();
        int horaDespues = tiempo.obtenerHora();

        // Si al incrementar la hora volvemos a 0, significa que cambió el día
        if (horaDespues == 0 && horaAntes == 23) {
            fecha.siguienteDia();
        }
    }

    // Métodos de representación
    public String aStringUniversal() {
        return String.format("%s %s", fecha.toString(), tiempo.aStringUniversal());
    }

    public String aStringEstandar() {
        return String.format("%s %s", fecha.toString(), tiempo.toString());
    }
}
