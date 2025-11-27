package deitelchapter8Ej5;

public class Tiempo2
{
    private int totalSegundos;

    // Constante para el total de segundos en una hora y un minuto
    private static final int SEGUNDOS_POR_HORA = 3600;
    private static final int SEGUNDOS_POR_MINUTO = 60;

 	// Constructor por defecto
 	public Tiempo2() {
	 	this(0, 0, 0);
 	}
 	// Constructor que recibe la hora
 	public Tiempo2(int h) {
 		this(h, 0, 0);
 	}
 	// Constructor que recibe hora y minuto
 	public Tiempo2(int h, int m) {
 		this(h, m, 0);
 	}
 	// Constructor que recibe hora, minuto y segundo
 	public Tiempo2(int h, int m, int s) {
 		establecerTiempo(h, m, s);
 	}
 	// Constructor de copia
 	public Tiempo2(Tiempo2 tiempo) {
 		// Usamos el campo interno directamente para mayor eficiencia
 		this.totalSegundos = tiempo.totalSegundos;
 	}
 	public void establecerTiempo(int h, int m, int s) {
 		// Validar y normalizar los valores de tiempo
 		int horaValida = (h >= 0 && h < 24) ? h : 0;
        int minutoValido = (m >= 0 && m < 60) ? m : 0;
        int segundoValido = (s >= 0 && s < 60) ? s : 0;
        
        // Calcular y establecer el total de segundos
 		totalSegundos = horaValida * SEGUNDOS_POR_HORA + 
                        minutoValido * SEGUNDOS_POR_MINUTO + 
                        segundoValido;
 	}
 	
 	// Mantiene la interfaz pública: Llama a establecerTiempo para actualizar el estado interno
 	public void establecerHora(int h) {
 		establecerTiempo(h, obtenerMinuto(), obtenerSegundo());
 	}
 	
 	// Mantiene la interfaz pública: Llama a establecerTiempo para actualizar el estado interno
 	public void establecerMinuto(int m) {
 		establecerTiempo(obtenerHora(), m, obtenerSegundo());
 	}
 	
 	// Mantiene la interfaz pública: Llama a establecerTiempo para actualizar el estado interno
 	public void establecerSegundo(int s) {
 		establecerTiempo(obtenerHora(), obtenerMinuto(), s);
 	}

 	// Métodos obtener que calculan el valor a partir de totalSegundos
 	public int obtenerHora() {
 		return totalSegundos / SEGUNDOS_POR_HORA;
 	}
 	public int obtenerMinuto() {
 		// Segundos restantes después de calcular las horas, dividido por 60
 		return (totalSegundos % SEGUNDOS_POR_HORA) / SEGUNDOS_POR_MINUTO;
 	}
 	public int obtenerSegundo() {
 		// Segundos restantes
 		return totalSegundos % SEGUNDOS_POR_MINUTO;
 	}

 	// Mantiene la interfaz pública
 	public String aStringUniversal() {
 		return String.format(
 				"%02d:%02d:%02d", obtenerHora(), obtenerMinuto(), obtenerSegundo());
 	}
 	
 	// Mantiene la interfaz pública
 	public String toString() {
 		return String.format( "%d:%02d:%02d %s",
 				((obtenerHora()==0 || obtenerHora()==12) ? 12: obtenerHora() % 12),
 				obtenerMinuto(), obtenerSegundo(), (obtenerHora()< 12 ? "AM" : "PM"));
 	}
}