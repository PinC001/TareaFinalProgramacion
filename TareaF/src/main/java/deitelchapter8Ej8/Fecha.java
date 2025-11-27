package deitelchapter8Ej8;

public class Fecha {
    private int mes;    // 1-12
    private int dia;    // 1-31 según el mes
    private int anio;   // año válido

    // Constructor con validación completa
    public Fecha(int elMes, int elDia, int elAnio) {
        anio = comprobarAnio(elAnio);
        mes = comprobarMes(elMes);
        dia = comprobarDia(elDia);
    }

    // Validación del año
    private int comprobarAnio(int anioPrueba) {
        return (anioPrueba > 0) ? anioPrueba : 2000;
    }

    // Validación del mes
    private int comprobarMes(int mesPrueba) {
        if (mesPrueba >= 1 && mesPrueba <= 12)
            return mesPrueba;
        else {
            System.out.printf("Mes inválido (%d). Se establece en 1.\n", mesPrueba);
            return 1;
        }
    }

    // Validación del día considerando año bisiesto
    private int comprobarDia(int diaPrueba) {
        int[] diasPorMes = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

        if (mes == 2 && esBisiesto(anio))
            diasPorMes[2] = 29;

        if (diaPrueba >= 1 && diaPrueba <= diasPorMes[mes])
            return diaPrueba;
        else {
            System.out.printf("Día inválido (%d). Se establece en 1.\n", diaPrueba);
            return 1;
        }
    }

    // Verifica si el año es bisiesto
    private boolean esBisiesto(int anio) {
        return (anio % 400 == 0 || (anio % 4 == 0 && anio % 100 != 0));
    }

    // Incrementa la fecha en un día
    public void siguienteDia() {
        int[] diasPorMes = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

        if (mes == 2 && esBisiesto(anio))
            diasPorMes[2] = 29;

        dia++;

        if (dia > diasPorMes[mes]) {
            dia = 1;
            mes++;
            if (mes > 12) {
                mes = 1;
                anio++;
            }
        }
    }
    // Representación en cadena
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, anio);
    }
}
