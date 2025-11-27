package deitelchapter8Ej17;

public class Racional {
    private int numerador;
    private int denominador;

    // Constructor sin argumentos: fracción por defecto 0/1
    public Racional() {
        this(0, 1);
    }

    // Constructor con argumentos: reduce automáticamente la fracción
    public Racional(int numerador, int denominador) {
        if (denominador == 0) {
            throw new IllegalArgumentException("El denominador no puede ser cero.");
        }

        // Normalizar signo: denominador siempre positivo
        if (denominador < 0) {
            numerador = -numerador;
            denominador = -denominador;
        }

        int mcd = mcd(Math.abs(numerador), Math.abs(denominador));
        this.numerador = numerador / mcd;
        this.denominador = denominador / mcd;
    }

    // Método para calcular el máximo común divisor (Euclides)
    private int mcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // a) Sumar
    public Racional sumar(Racional otro) {
        int nuevoNum = this.numerador * otro.denominador + otro.numerador * this.denominador;
        int nuevoDen = this.denominador * otro.denominador;
        return new Racional(nuevoNum, nuevoDen);
    }

    // b) Restar
    public Racional restar(Racional otro) {
        int nuevoNum = this.numerador * otro.denominador - otro.numerador * this.denominador;
        int nuevoDen = this.denominador * otro.denominador;
        return new Racional(nuevoNum, nuevoDen);
    }

    // c) Multiplicar
    public Racional multiplicar(Racional otro) {
        int nuevoNum = this.numerador * otro.numerador;
        int nuevoDen = this.denominador * otro.denominador;
        return new Racional(nuevoNum, nuevoDen);
    }

    // d) Dividir
    public Racional dividir(Racional otro) {
        if (otro.numerador == 0) {
            throw new ArithmeticException("No se puede dividir por cero.");
        }
        int nuevoNum = this.numerador * otro.denominador;
        int nuevoDen = this.denominador * otro.numerador;
        return new Racional(nuevoNum, nuevoDen);
    }

    // e) Imprimir en forma a/b
    @Override
    public String toString() {
        return numerador + "/" + denominador;
    }

    // f) Imprimir en formato decimal con precisión configurable
    public String toDecimal(int precision) {
        return String.format("%." + precision + "f", (double) numerador / denominador);
    }
}

