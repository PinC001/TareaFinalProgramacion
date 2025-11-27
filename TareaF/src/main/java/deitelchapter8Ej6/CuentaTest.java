package deitelchapter8Ej6;

public class CuentaTest {
	
public static void main(String[] args) {
    // Crear dos cuentas con saldos iniciales
    CuentaDeAhorros ahorrador1 = new CuentaDeAhorros(2000.00);
    CuentaDeAhorros ahorrador2 = new CuentaDeAhorros(3000.00);

    // Establecer tasa de interés anual en 4% (0.04)
    CuentaDeAhorros.modificarTasaInteres(0.04);

    // Calcular interés mensual para ambos
    ahorrador1.calcularInteresMensual();
    ahorrador2.calcularInteresMensual();

    System.out.println("Saldos después de aplicar 4% anual:");
    System.out.printf("Ahorrador 1: $%.2f%n", ahorrador1.getSaldoAhorros());
    System.out.printf("Ahorrador 2: $%.2f%n", ahorrador2.getSaldoAhorros());

    // Establecer tasa de interés anual en 5% (0.05)
    CuentaDeAhorros.modificarTasaInteres(0.05);

    // Calcular interés mensual para ambos
    ahorrador1.calcularInteresMensual();
    ahorrador2.calcularInteresMensual();

    System.out.println("\nSaldos después de aplicar 5% anual:");
    System.out.printf("Ahorrador 1: $%.2f%n", ahorrador1.getSaldoAhorros());
    System.out.printf("Ahorrador 2: $%.2f%n", ahorrador2.getSaldoAhorros());
	}
}
