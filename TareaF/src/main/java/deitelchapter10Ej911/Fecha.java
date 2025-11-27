package deitelchapter10Ej911;

public class Fecha {
    private int mes;  // 1-12
    private int dia;  // 1-31 según el mes
    private int anio; // cualquier año

    public Fecha(int elMes, int elDia, int elAnio) {
        mes = comprobarMes(elMes);
        anio = elAnio;
        dia = comprobarDia(elDia);
        System.out.printf("Constructor de Fecha: %s%n", this);
    }

    private int comprobarMes(int mesPrueba) {
        if (mesPrueba > 0 && mesPrueba <= 12)
            return mesPrueba;
        else {
            System.out.printf("Mes inválido (%d), se establece en 1.%n", mesPrueba);
            return 1;
        }
    }

    private int comprobarDia(int diaPrueba) {
        int[] diasPorMes = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

        if (diaPrueba > 0 && diaPrueba <= diasPorMes[mes])
            return diaPrueba;

        if (mes == 2 && diaPrueba == 29 && (anio % 400 == 0 || (anio % 4 == 0 && anio % 100 != 0)))
            return diaPrueba;

        System.out.printf("Día inválido (%d), se establece en 1.%n", diaPrueba);
        return 1;
    }

    public int getMes() { return mes; }
    public int getDia() { return dia; }
    public int getAnio() { return anio; }

    @Override
    public String toString() {
        return String.format("%d/%d/%d", mes, dia, anio);
    }
}
