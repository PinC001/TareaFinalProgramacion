package deitelchapter8Ej18;

import java.util.Arrays;

public class EnteroEnorme {
    private static final int MAX_DIGITOS = 40;
    private int[] digitos; // cada posición almacena un dígito (0-9)

    // Constructor: inicializa en cero
    public EnteroEnorme() {
        digitos = new int[MAX_DIGITOS];
    }

    // Constructor con cadena de entrada
    public EnteroEnorme(String numero) {
        this();
        entrada(numero);
    }

    // Método entrada: convierte String en arreglo de dígitos
    public void entrada(String numero) {
        Arrays.fill(digitos, 0);
        numero = numero.replaceAll("\\s+", ""); // quitar espacios
        if (numero.length() > MAX_DIGITOS) {
            throw new IllegalArgumentException("Número demasiado grande (máx. 40 dígitos).");
        }
        int inicio = MAX_DIGITOS - numero.length();
        for (int i = 0; i < numero.length(); i++) {
            char c = numero.charAt(i);
            if (!Character.isDigit(c)) {
                throw new IllegalArgumentException("Entrada inválida: solo dígitos.");
            }
            digitos[inicio + i] = c - '0';
        }
    }

    // Método salida: devuelve el número como String
    public String salida() {
        StringBuilder sb = new StringBuilder();
        boolean leadingZero = true;
        for (int d : digitos) {
            if (d != 0) leadingZero = false;
            if (!leadingZero) sb.append(d);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }

    // Método sumar
    public EnteroEnorme sumar(EnteroEnorme otro) {
        EnteroEnorme resultado = new EnteroEnorme();
        int acarreo = 0;
        for (int i = MAX_DIGITOS - 1; i >= 0; i--) {
            int suma = this.digitos[i] + otro.digitos[i] + acarreo;
            resultado.digitos[i] = suma % 10;
            acarreo = suma / 10;
        }
        return resultado;
    }

    // Método restar (asume que this >= otro)
    public EnteroEnorme restar(EnteroEnorme otro) {
        if (this.esMenorQue(otro)) {
            throw new IllegalArgumentException("Resultado negativo no soportado.");
        }
        EnteroEnorme resultado = new EnteroEnorme();
        int prestamo = 0;
        for (int i = MAX_DIGITOS - 1; i >= 0; i--) {
            int resta = this.digitos[i] - otro.digitos[i] - prestamo;
            if (resta < 0) {
                resta += 10;
                prestamo = 1;
            } else {
                prestamo = 0;
            }
            resultado.digitos[i] = resta;
        }
        return resultado;
    }

    // Comparaciones
    public boolean esIgualA(EnteroEnorme otro) {
        return Arrays.equals(this.digitos, otro.digitos);
    }

    public boolean noEsIgualA(EnteroEnorme otro) {
        return !esIgualA(otro);
    }

    public boolean esMayorQue(EnteroEnorme otro) {
        for (int i = 0; i < MAX_DIGITOS; i++) {
            if (this.digitos[i] > otro.digitos[i]) return true;
            if (this.digitos[i] < otro.digitos[i]) return false;
        }
        return false;
    }

    public boolean esMenorQue(EnteroEnorme otro) {
        for (int i = 0; i < MAX_DIGITOS; i++) {
            if (this.digitos[i] < otro.digitos[i]) return true;
            if (this.digitos[i] > otro.digitos[i]) return false;
        }
        return false;
    }

    public boolean esMayorOIgualA(EnteroEnorme otro) {
        return esMayorQue(otro) || esIgualA(otro);
    }

    public boolean esMenorOIgualA(EnteroEnorme otro) {
        return esMenorQue(otro) || esIgualA(otro);
    }

    public boolean esCero() {
        for (int d : digitos) {
            if (d != 0) return false;
        }
        return true;
    }

    // Métodos opcionales: multiplicar, dividir, residuo (implementación básica)
    public EnteroEnorme multiplicar(EnteroEnorme otro) {
        EnteroEnorme resultado = new EnteroEnorme();
        for (int i = MAX_DIGITOS - 1; i >= 0; i--) {
            int acarreo = 0;
            for (int j = MAX_DIGITOS - 1; j >= 0; j--) {
                int pos = i + j - (MAX_DIGITOS - 1);
                if (pos >= 0) {
                    int producto = this.digitos[i] * otro.digitos[j] + resultado.digitos[pos] + acarreo;
                    resultado.digitos[pos] = producto % 10;
                    acarreo = producto / 10;
                }
            }
        }
        return resultado;
    }
}
