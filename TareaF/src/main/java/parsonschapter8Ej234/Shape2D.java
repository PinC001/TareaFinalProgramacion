package parsonschapter8Ej234;
import java.awt.Point;

public class Shape2D {
public static void main(String[] args) {
        
        //Definir la ubicación y las dimensiones iniciales
        Point corner = new Point(50, 75);
        int initialHeight = 10;
        int initialWidth = 20;

        //Crear una instancia de Rectangle
        System.out.println("--- Creando el Objeto Rectángulo ---");
        System.out.println("Ubicación inicial: (" + corner.getX() + ", " + corner.getY() + ")");
        
        Rectangle myRectangle = new Rectangle(corner, initialHeight, initialWidth);
        
        //Usar los métodos heredados
        System.out.println("Altura inicial (getHeight): " + myRectangle.getHeight());
        System.out.println("Anchura inicial (getWidth): " + myRectangle.getWidth());
        
        //Usar el método herredado
        int newHeight = 35;
        int newWidth = 45;
        
        System.out.println("\n--- Intentando cambiar las dimensiones a: Altura=" + newHeight + ", Anchura=" + newWidth + " ---");
        int[] newDim = {newHeight, newWidth}; 
        myRectangle.setDimensions(newDim);
        System.out.println("Nueva Altura verificada: " + myRectangle.getHeight());
        System.out.println("Nueva Anchura verificada: " + myRectangle.getWidth());
    }
}