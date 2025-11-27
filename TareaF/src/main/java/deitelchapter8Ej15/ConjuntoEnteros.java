package deitelchapter8Ej15;

public class ConjuntoEnteros {
    private static final int MAX = 101; // rango 0 a 100
    private boolean[] conjunto;

    // Constructor: conjunto vacío
    public ConjuntoEnteros() {
        conjunto = new boolean[MAX];
        // por defecto todos son false
    }

    // Insertar elemento
    public void insertarElemento(int k) {
        if (k >= 0 && k < MAX) {
            conjunto[k] = true;
        } else {
            System.out.println("Elemento fuera de rango (0-100): " + k);
        }
    }

    // Eliminar elemento
    public void eliminarElemento(int m) {
        if (m >= 0 && m < MAX) {
            conjunto[m] = false;
        } else {
            System.out.println("Elemento fuera de rango (0-100): " + m);
        }
    }

    // Unión de dos conjuntos
    public static ConjuntoEnteros union(ConjuntoEnteros c1, ConjuntoEnteros c2) {
        ConjuntoEnteros resultado = new ConjuntoEnteros();
        for (int i = 0; i < MAX; i++) {
            resultado.conjunto[i] = c1.conjunto[i] || c2.conjunto[i];
        }
        return resultado;
    }

    // Intersección de dos conjuntos
    public static ConjuntoEnteros interseccion(ConjuntoEnteros c1, ConjuntoEnteros c2) {
        ConjuntoEnteros resultado = new ConjuntoEnteros();
        for (int i = 0; i < MAX; i++) {
            resultado.conjunto[i] = c1.conjunto[i] && c2.conjunto[i];
        }
        return resultado;
    }

    // Comparar igualdad
    public boolean esIgualA(ConjuntoEnteros otro) {
        for (int i = 0; i < MAX; i++) {
            if (this.conjunto[i] != otro.conjunto[i]) {
                return false;
            }
        }
        return true;
    }

    // Representación como cadena
    public String aStringConjunto() {
        StringBuilder sb = new StringBuilder();
        boolean vacio = true;
        for (int i = 0; i < MAX; i++) {
            if (conjunto[i]) {
                sb.append(i).append(" ");
                vacio = false;
            }
        }
        return vacio ? "---" : sb.toString().trim();
    }
}
