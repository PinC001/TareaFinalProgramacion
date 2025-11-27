package deitelchapter8Ej14;

public class Rectangulo {
    // Coordenadas de las cuatro esquinas
    private double x1, y1; // esquina inferior izquierda
    private double x2, y2; // esquina inferior derecha
    private double x3, y3; // esquina superior derecha
    private double x4, y4; // esquina superior izquierda

    // Constructor
    public Rectangulo(double x1, double y1, double x2, double y2,
                      double x3, double y3, double x4, double y4) {
        establecer(x1, y1, x2, y2, x3, y3, x4, y4);
    }

    // Método establecer con validaciones
    public void establecer(double x1, double y1, double x2, double y2,
                           double x3, double y3, double x4, double y4) {
        // Validar que todas las coordenadas estén en el primer cuadrante y <= 20
        if (!validarCoordenada(x1, y1) || !validarCoordenada(x2, y2) ||
            !validarCoordenada(x3, y3) || !validarCoordenada(x4, y4)) {
            throw new IllegalArgumentException("Todas las coordenadas deben estar en el primer cuadrante y <= 20.0");
        }

        // Asignar coordenadas
        this.x1 = x1; this.y1 = y1;
        this.x2 = x2; this.y2 = y2;
        this.x3 = x3; this.y3 = y3;
        this.x4 = x4; this.y4 = y4;

        // Validar que formen un rectángulo (simplificación: lados paralelos a ejes)
        if (!esRectangulo()) {
            throw new IllegalArgumentException("Las coordenadas no forman un rectángulo válido.");
        }
    }

    // Validar coordenada
    private boolean validarCoordenada(double x, double y) {
        return x >= 0.0 && x <= 20.0 && y >= 0.0 && y <= 20.0;
    }

    // Verificar si las coordenadas forman un rectángulo
    private boolean esRectangulo() {
        // Verificamos que lados opuestos sean paralelos y tengan misma longitud
        double ladoInferior = distancia(x1, y1, x2, y2);
        double ladoSuperior = distancia(x4, y4, x3, y3);
        double ladoIzquierdo = distancia(x1, y1, x4, y4);
        double ladoDerecho = distancia(x2, y2, x3, y3);

        return (Math.abs(ladoInferior - ladoSuperior) < 1e-6 &&
                Math.abs(ladoIzquierdo - ladoDerecho) < 1e-6);
    }

    // Calcular distancia entre dos puntos
    private double distancia(double xA, double yA, double xB, double yB) {
        return Math.sqrt(Math.pow(xB - xA, 2) + Math.pow(yB - yA, 2));
    }

    // Métodos para calcular dimensiones
    public double getLongitud() {
        double lado1 = distancia(x1, y1, x2, y2);
        double lado2 = distancia(x1, y1, x4, y4);
        return Math.max(lado1, lado2);
    }

    public double getAnchura() {
        double lado1 = distancia(x1, y1, x2, y2);
        double lado2 = distancia(x1, y1, x4, y4);
        return Math.min(lado1, lado2);
    }

    public double calcularPerimetro() {
        return 2 * (getLongitud() + getAnchura());
    }

    public double calcularArea() {
        return getLongitud() * getAnchura();
    }

    // Método predicado para verificar si es cuadrado
    public boolean esCuadrado() {
        return Math.abs(getLongitud() - getAnchura()) < 1e-6;
    }

    @Override
    public String toString() {
        return String.format("Rectángulo [Longitud=%.2f, Anchura=%.2f, Área=%.2f, Perímetro=%.2f, Cuadrado=%b]",
                getLongitud(), getAnchura(), calcularArea(), calcularPerimetro(), esCuadrado());
    }
}
