package deitelchapter10Ej12;

public class EmpleadoBaseMasComision extends EmpleadoPorComision {
    private double salarioBase;

    public EmpleadoBaseMasComision(String nombre, String apellido, String nss,
                                   double ventas, double tarifa, double salarioBase) {
        super(nombre, apellido, nss, ventas, tarifa);
        establecerSalarioBase(salarioBase);
    }

    public void establecerSalarioBase(double salario) {
        salarioBase = (salario < 0.0) ? 0.0 : salario;
    }

    public double obtenerSalarioBase() { return salarioBase; }

    @Override
    public double obtenerMontoPago() {
        return obtenerSalarioBase() + super.obtenerMontoPago();
    }

    @Override
    public String toString() {
        return String.format("Empleado base + comisión: %s\nSalario base: $%.2f",
                super.toString(), obtenerSalarioBase());
    }
}
