package deitelchapter8Ej12;

public class Complejo {
    // Variables privadas para la parte real e imaginaria
    private double parteReal;
    private double parteImaginaria;

    // Constructor sin argumentos
    public Complejo() {
        this(0.0, 0.0);
    }

    // Constructor con argumentos
    public Complejo(double parteReal, double parteImaginaria) {
        this.parteReal = parteReal;
        this.parteImaginaria = parteImaginaria;
    }

    // Método para sumar dos números complejos
    public Complejo sumar(Complejo otro) {
        return new Complejo(
            this.parteReal + otro.parteReal,
            this.parteImaginaria + otro.parteImaginaria
        );
    }

    // Método para restar dos números complejos
    public Complejo restar(Complejo otro) {
        return new Complejo(
            this.parteReal - otro.parteReal,
            this.parteImaginaria - otro.parteImaginaria
        );
    }

    // Método para imprimir el número complejo en la forma (a, b)
    @Override
    public String toString() {
        return String.format("(%.2f, %.2f)", parteReal, parteImaginaria);
    }
}
