package deitelchapter8Ej11;

public enum LuzSemaforo {
	ROJO(60), VERDE(45), AMARILLO(5);
	private final int duracion;
	
	LuzSemaforo(int duracion) {
		this.duracion = duracion;
	}
	public int obtenerDuracion() {
		return duracion;
	}
}
