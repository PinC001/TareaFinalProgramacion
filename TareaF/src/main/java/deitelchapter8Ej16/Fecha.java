package deitelchapter8Ej16;

public class Fecha {
    private int dia;
    private int mes;
    private int anio;

    // Arreglo de nombres de meses
    private static final String[] nombresMeses = {
        "", "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    };

    // Días por mes (no considera bisiesto aquí, se ajusta en constructor si es necesario)
    private static final int[] diasPorMes = {
        0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
    };

    // Constructor 1: recibe tres enteros (mes, día, año)
    public Fecha(int mes, int dia, int anio) {
        this.anio = anio;
        this.mes = (mes >= 1 && mes <= 12) ? mes : 1;
        this.dia = (dia >= 1 && dia <= diasEnMes(this.mes, anio)) ? dia : 1;
    }

    // Constructor 2: recibe un String con el nombre del mes, más día y año
    public Fecha(String nombreMes, int dia, int anio) {
        this.anio = anio;
        this.mes = convertirMes(nombreMes);
        this.dia = (dia >= 1 && dia <= diasEnMes(this.mes, anio)) ? dia : 1;
    }

    // Constructor 3: recibe día del año (DDD) y año
    public Fecha(int diaDelAnio, int anio) {
        this.anio = anio;
        int acumulado = diaDelAnio;
        int m = 1;
        while (acumulado > diasEnMes(m, anio)) {
            acumulado -= diasEnMes(m, anio);
            m++;
        }
        this.mes = m;
        this.dia = acumulado;
    }

    // Método auxiliar: convertir nombre de mes a número
    private int convertirMes(String nombreMes) {
        for (int i = 1; i <= 12; i++) {
            if (nombresMeses[i].equalsIgnoreCase(nombreMes)) {
                return i;
            }
        }
        return 1; // valor por defecto
    }

    // Método auxiliar: días en un mes considerando año bisiesto
    private int diasEnMes(int mes, int anio) {
        if (mes == 2 && esBisiesto(anio)) {
            return 29;
        }
        return diasPorMes[mes];
    }

    // Verificar si es año bisiesto
    private boolean esBisiesto(int anio) {
        return (anio % 400 == 0 || (anio % 4 == 0 && anio % 100 != 0));
    }

    // Formato 1: MM/DD/AAAA
    public String formatoNumerico() {
        return String.format("%02d/%02d/%04d", mes, dia, anio);
    }

    // Formato 2: NombreMes DD, AAAA
    public String formatoTexto() {
        return String.format("%s %d, %d", nombresMeses[mes], dia, anio);
    }

    // Formato 3: DDD AAAA (día del año y año)
    public String formatoDiaDelAnio() {
        int diaDelAnio = calcularDiaDelAnio();
        return String.format("%03d %d", diaDelAnio, anio);
    }

    // Calcular día del año
    private int calcularDiaDelAnio() {
        int total = 0;
        for (int i = 1; i < mes; i++) {
            total += diasEnMes(i, anio);
        }
        total += dia;
        return total;
    }
}
