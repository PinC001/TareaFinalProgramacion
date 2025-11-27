package deitelchapter10Ej12;

public class EmpleadoPorHoras extends Empleado {
    private double sueldo;
    private double horas;

    public EmpleadoPorHoras(String nombre, String apellido, String nss,
                            double sueldoPorHora, double horasTrabajadas) {
        super(nombre, apellido, nss);
        establecerSueldo(sueldoPorHora);
        establecerHoras(horasTrabajadas);
    }

    public void establecerSueldo(double sueldoPorHora) {
        sueldo = (sueldoPorHora < 0.0) ? 0.0 : sueldoPorHora;
    }

    public void establecerHoras(double horasTrabajadas) {
        horas = (horasTrabajadas >= 0.0 && horasTrabajadas <= 168.0) ? horasTrabajadas : 0.0;
    }

    public double obtenerSueldo() { return sueldo; }
    public double obtenerHoras() { return horas; }

    @Override
    public double obtenerMontoPago() {
        if (horas <= 40)
            return sueldo * horas;
        else
            return 40 * sueldo + (horas - 40) * sueldo * 1.5;
    }

    @Override
    public String toString() {
        return String.format("Empleado por horas: %s\nSueldo por hora: $%.2f; Horas trabajadas: %.2f",
                super.toString(), sueldo, horas);
    }
}
