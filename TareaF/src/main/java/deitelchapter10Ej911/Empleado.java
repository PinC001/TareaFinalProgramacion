package deitelchapter10Ej911;

public abstract class Empleado {
    private String primerNombre;
    private String apellidoPaterno;
    private String numeroSeguroSocial;
    private Fecha fechaNacimiento;

    public Empleado(String nombre, String apellido, String nss, Fecha fechaNacimiento) {
        primerNombre = nombre;
        apellidoPaterno = apellido;
        numeroSeguroSocial = nss;
        this.fechaNacimiento = fechaNacimiento;
    }

    public void establecerPrimerNombre(String nombre) {
        primerNombre = nombre;
    }

    public String obtenerPrimerNombre() {
        return primerNombre;
    }

    public void establecerApellidoPaterno(String apellido) {
        apellidoPaterno = apellido;
    }

    public String obtenerApellidoPaterno() {
        return apellidoPaterno;
    }

    public void establecerNumeroSeguroSocial(String nss) {
        numeroSeguroSocial = nss;
    }

    public String obtenerNumeroSeguroSocial() {
        return numeroSeguroSocial;
    }
    public void establecerFechaNacimiento(Fecha fechaNacimiento) {
    	this.fechaNacimiento = fechaNacimiento; 
    }
    
    public Fecha obtenerFechaNacimiento() {
    	return fechaNacimiento;
    }

    public String toString() {
        return String.format("%s %s\nNSS: %s\nCumpleaños: %s",
            obtenerPrimerNombre(), obtenerApellidoPaterno(), obtenerNumeroSeguroSocial(),
            obtenerFechaNacimiento());
    }

    public abstract double ingresos();
}
