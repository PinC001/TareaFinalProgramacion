package parsonschapter8Ej234;

import java.awt.Point;

public class ShapeTest {
	
public static void main(String[] args) {
        Point center = new Point(10, 20);
        int initialRadius = 5;

        //Crear una instancia de Circle
        System.out.println("--- Creando el Objeto Círculo ---");
        Circle myCircle = new Circle(center, initialRadius);
        System.out.println("Círculo creado en: (" + myCircle.getLocation().getX() + ", " + myCircle.getLocation().getY() + ")");
        
        //Usar el método heredado getDimension()
        System.out.println("Radio inicial: " + myCircle.getDimension()); // De OneDimensionalShape
        
        //Usar el método heredado setDimensions() 
        int newRadius = 15;
        System.out.println("\n--- Intentando cambiar la dimensión (Radio) a: " + newRadius + " ---");
        int[] newDim = {newRadius}; 
        myCircle.setDimensions(newDim);
        
        //Verificar el nuevo radio
        System.out.println("Nuevo radio verificado: " + myCircle.getDimension());
        
        //Demostrar la limitación a una dimensión
        System.out.println("\n--- Intentando establecer dos dimensiones ---");
        int[] invalidDim = {10, 20};
        myCircle.setDimensions(invalidDim);
        
        System.out.println("Radio actual después del intento fallido: " + myCircle.getDimension());
    }
}