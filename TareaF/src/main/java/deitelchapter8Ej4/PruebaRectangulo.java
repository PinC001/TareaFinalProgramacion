package deitelchapter8Ej4;

public class PruebaRectangulo {
    public static void main(String[] args) {
        
        // --- PRUEBA 1: Rectángulo Predeterminado ---
        System.out.println("--- PRUEBA 1: Rectángulo Predeterminado (1.0x1.0) ---");
        Rectangulo rectangulo1 = new Rectangulo();
        
        System.out.println("Longitud: " + rectangulo1.getLongitud());
        System.out.println("Anchura: " + rectangulo1.getAnchura());
        System.out.println("Perímetro: " + rectangulo1.calcularPerimetro());
        System.out.println("Área: " + rectangulo1.calcularArea());
        System.out.println();
        
        // --- PRUEBA 2: Rectángulo Válido
        System.out.println("--- PRUEBA 2: Rectángulo Válido (Constructor 5.5x8.0) ---");
        Rectangulo rectangulo2 = new Rectangulo(5.5, 8.0);
        
        System.out.println("Longitud: " + rectangulo2.getLongitud());
        System.out.println("Anchura: " + rectangulo2.getAnchura());
        System.out.println("Perímetro: " + rectangulo2.calcularPerimetro());
        System.out.println("Área: " + rectangulo2.calcularArea());
        System.out.println();

        // --- PRUEBA 3: Validación de Establecer
        System.out.println("--- PRUEBA 3: Validación de Establecer ---");
        
        // Intentar establecer una longitud no válida
        System.out.println("Intentando establecer Longitud a 25.0...");
        rectangulo2.setLongitud(25.0); 
        System.out.println("Nueva Longitud (debe ser 5.5): " + rectangulo2.getLongitud());
        
        // Intentar establecer una anchura no válida
        System.out.println("Intentando establecer Anchura a 0.0...");
        rectangulo2.setAnchura(0.0); 
        System.out.println("Nueva Anchura (debe ser 8.0): " + rectangulo2.getAnchura());
        
        // Establecer un valor válido
        System.out.println("Intentando establecer Longitud a 15.0...");
        rectangulo2.setLongitud(15.0); 
        System.out.println("Nueva Longitud: " + rectangulo2.getLongitud());
        
        // Recalcular después de un cambio válido
        System.out.println("Recálculo con 15.0x8.0:");
        System.out.println("Perímetro: " + rectangulo2.calcularPerimetro());
        System.out.println("Área: " + rectangulo2.calcularArea());
    }
}