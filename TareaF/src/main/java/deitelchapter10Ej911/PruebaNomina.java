package deitelchapter10Ej911;

import java.util.Calendar;

public class PruebaNomina {
    public static void main(String[] args) {
        int mesActual = Calendar.getInstance().get(Calendar.MONTH) + 1;

        Empleado[] empleados = new Empleado[5];
        empleados[0] = new EmpleadoAsalariado("Ana", "Gómez", "111-11-1111", 800.0,
                        new Fecha(15, mesActual, 1990));
        empleados[1] = new EmpleadoPorHoras("Luis", "Martínez", "222-22-2222", 20.0, 42.0,
                        new Fecha(10, 5, 1985));
        empleados[2] = new EmpleadoPorComision("Carla", "Ríos", "333-33-3333", 5000.0, 0.06,
                        new Fecha(25, mesActual, 1992));
        empleados[3] = new EmpleadoBaseMasComision("Pablo", "Vera", "444-44-4444", 4000.0, 0.04, 300.0,
                        new Fecha(5, mesActual, 1988));
        empleados[4] = new TrabajadorPorPiezas("Diana", "López", "555-55-5555", 2.5, 350,
                        new Fecha(22, mesActual, 1995));

        for (Empleado emp : empleados) {
            System.out.println(emp);

            double pago = emp.ingresos();
            if (emp.obtenerFechaNacimiento().getMes() == mesActual) {
                pago += 100.0;
                System.out.println("¡Bonificación de cumpleaños aplicada!");
            }

            System.out.printf("Pago mensual: $%,.2f\n\n", pago);
        }
    }
}
