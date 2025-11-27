package deitelchapter10Ej12;

public class PruebaInterfazPorPagar {
    public static void main(String[] args) {
        PorPagar[] objetosPorPagar = new PorPagar[6];

        objetosPorPagar[0] = new Factura("01234", "asiento", 2, 375.00);
        objetosPorPagar[1] = new Factura("56789", "llanta", 4, 79.95);
        objetosPorPagar[2] = new EmpleadoAsalariado("Ana", "Gómez", "111-11-1111", 800.00);
        objetosPorPagar[3] = new EmpleadoPorHoras("Luis", "Martínez", "222-22-2222", 20.0, 42.0);
        objetosPorPagar[4] = new EmpleadoPorComision("Carla", "Ríos", "333-33-3333", 5000.0, 0.06);
        objetosPorPagar[5] = new EmpleadoBaseMasComision("Pablo", "Vera", "444-44-4444", 4000.0, 0.04, 300.0);

        System.out.println("Facturas y Empleados procesados en forma polimórfica:\n");

        for (PorPagar porPagarActual : objetosPorPagar) {
            System.out.println(porPagarActual.toString());

            if (porPagarActual instanceof EmpleadoBaseMasComision) {
                EmpleadoBaseMasComision empleado = (EmpleadoBaseMasComision) porPagarActual;
                double nuevoSalario = empleado.obtenerSalarioBase() * 1.10;
                empleado.establecerSalarioBase(nuevoSalario);
                System.out.println("Salario base incrementado en 10%");
            }

            System.out.printf("Monto de pago: $%,.2f\n\n", porPagarActual.obtenerMontoPago());
        }
    }
}
