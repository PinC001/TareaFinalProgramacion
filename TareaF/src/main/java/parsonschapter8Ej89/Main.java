package parsonschapter8Ej89;

public class Main {

	public static void main(String[] args) {
        double[] testData = {10.5, 20.0, 15.5, 30.0, 24.0};
        Calculator calculator = new Calculator();
        double meanResult = calculator.getMean(testData);
        System.out.println("Datos: {10.5, 20.0, 15.5, 30.0, 24.0}");
        System.out.println("La media aritmética es: " + meanResult);
    }
}

