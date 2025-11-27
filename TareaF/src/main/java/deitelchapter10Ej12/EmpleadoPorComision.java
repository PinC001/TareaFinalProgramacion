package deitelchapter10Ej12;

public class EmpleadoPorComision extends Empleado {
    private double ventasBrutas;
    private double tarifaComision;

    public EmpleadoPorComision(String nombre, String apellido, String nss,
                               double ventas, double tarifa) {
        super(nombre, apellido, nss);
        establecerVentasBrutas(ventas);
        establecerTarifaComision(tarifa);
    }

    public void establecerVentasBrutas(double ventas) {
        ventasBrutas = (ventas < 0.0) ? 0.0 : ventas;
    }

    public void establecerTarifaComision(double tarifa) {
        tarifaComision = (tarifa > 0.0 && tarifa < 1.0) ? tarifa : 0.0;
    }

    public double obtenerVentasBrutas() { return ventasBrutas; }
    public double obtenerTarifaComision() { return tarifaComision; }

    @Override
    public double obtenerMontoPago() {
        return tarifaComision * ventasBrutas;
    }

    @Override
    public String toString() {
        return String.format("Empleado por comisión: %s\nVentas brutas: $%.2f; Tarifa comisión: %.2f",
                super.toString(), ventasBrutas, tarifaComision);
    }
}
