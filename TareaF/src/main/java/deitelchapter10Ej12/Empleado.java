package deitelchapter10Ej12;

	public abstract class Empleado implements PorPagar {
	    private String primerNombre;
	    private String apellidoPaterno;
	    private String numeroSeguroSocial;

	    public Empleado(String nombre, String apellido, String nss) {
	        primerNombre = nombre;
	        apellidoPaterno = apellido;
	        numeroSeguroSocial = nss;
	    }

	    public String obtenerPrimerNombre() { return primerNombre; }
	    public String obtenerApellidoPaterno() { return apellidoPaterno; }
	    public String obtenerNumeroSeguroSocial() { return numeroSeguroSocial; }

	    @Override
	    public String toString() {
	        return String.format("%s %s\nNSS: %s",
	            obtenerPrimerNombre(), obtenerApellidoPaterno(), obtenerNumeroSeguroSocial());
	    }
	}
