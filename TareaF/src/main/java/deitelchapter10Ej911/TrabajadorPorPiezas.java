package deitelchapter10Ej911;

public class TrabajadorPorPiezas extends Empleado {
    private double sueldo; // sueldo por pieza
    private int piezas;    // número de piezas producidas

    public TrabajadorPorPiezas(String nombre, String apellido, String nss,
                               double sueldoPorPieza, int piezasProducidas, Fecha fechaNacimiento) {
        super(nombre, apellido, nss, fechaNacimiento);
        establecerSueldo(sueldoPorPieza);
        establecerPiezas(piezasProducidas);
    }

    public void establecerSueldo(double sueldoPorPieza) {
        sueldo = (sueldoPorPieza < 0.0) ? 0.0 : sueldoPorPieza;
    }

    public void establecerPiezas(int piezasProducidas) {
        piezas = (piezasProducidas < 0) ? 0 : piezasProducidas;
    }

    public double obtenerSueldo() {
        return sueldo;
    }

    public int obtenerPiezas() {
        return piezas;
    }

    @Override
    public double ingresos() {
        return sueldo * piezas;
    }

    @Override
    public String toString() {
        return String.format("Trabajador por piezas: %s\nSueldo por pieza: $%.2f; Piezas producidas: %d",
                super.toString(), sueldo, piezas);
    }
}
