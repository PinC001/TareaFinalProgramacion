package deitelchapter8Ej4;

public class Rectangulo {
	private double longitud = 1.0;
	private double anchura = 1.0;
	
	public Rectangulo() {
		
	}

	public Rectangulo(double longitud, double anchura) {
		this.longitud = longitud;
		this.anchura = anchura;
	}
	
	public double calcularPerimetro() {
		return 2 * (longitud + anchura);
	}
	
	public double calcularArea() {
		return longitud * anchura;
	}
	
	public void setLongitud(double longitud) {
        if (longitud > 0.0 && longitud < 20.0) {
            this.longitud = longitud;
        } else {
            System.out.println("ADVERTENCIA: La longitud (" + longitud + 
                               ") debe estar entre 0.0 y 20.0. Valor no modificado.");
        }
    }
	 public void setAnchura(double anchura) {
	        if (anchura > 0.0 && anchura < 20.0) {
	            this.anchura = anchura;
	        } else {
	            System.out.println("ADVERTENCIA: La anchura (" + anchura + 
	                               ") debe estar entre 0.0 y 20.0. Valor no modificado.");
	        }
	    }
	 public double getLongitud() {
		 return longitud;
	 }
	 public double getAnchura() {
		 return anchura;
	 }

}
