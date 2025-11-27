package deitelchapter8Ej15;

public class PruebaConjuntoEnteros {
    public static void main(String[] args) {
        ConjuntoEnteros c1 = new ConjuntoEnteros();
        ConjuntoEnteros c2 = new ConjuntoEnteros();

        // Insertar elementos
        c1.insertarElemento(1);
        c1.insertarElemento(3);
        c1.insertarElemento(5);

        c2.insertarElemento(3);
        c2.insertarElemento(4);
        c2.insertarElemento(5);

        System.out.println("Conjunto 1: " + c1.aStringConjunto());
        System.out.println("Conjunto 2: " + c2.aStringConjunto());

        // Unión
        ConjuntoEnteros union = ConjuntoEnteros.union(c1, c2);
        System.out.println("Unión: " + union.aStringConjunto());

        // Intersección
        ConjuntoEnteros interseccion = ConjuntoEnteros.interseccion(c1, c2);
        System.out.println("Intersección: " + interseccion.aStringConjunto());

        // Eliminar elemento
        c1.eliminarElemento(1);
        System.out.println("Conjunto 1 después de eliminar 1: " + c1.aStringConjunto());

        // Comparar igualdad
        System.out.println("¿Conjunto 1 igual a Conjunto 2? " + c1.esIgualA(c2));

        // Conjunto vacío
        ConjuntoEnteros c3 = new ConjuntoEnteros();
        System.out.println("Conjunto vacío: " + c3.aStringConjunto());
    }
}
