package deitelchapter10Ej12;

public class Factura implements PorPagar {
 private String numeroPieza;
 private String descripcionPieza;
 private int cantidad;
 private double precioPorArticulo;

 // constructor con cuatro argumentos
 public Factura(String pieza, String descripcion, int cuenta, double precio) {
     numeroPieza = pieza;
     descripcionPieza = descripcion;
     establecerCantidad(cuenta); // valida y almacena la cantidad
     establecerPrecioPorArticulo(precio); // valida y almacena el precio por artículo
 }

 // establece el número de pieza
 public void establecerNumeroPieza(String pieza) {
     numeroPieza = pieza;
 }

 // obtiene el número de pieza
 public String obtenerNumeroPieza() {
     return numeroPieza;
 }

 // establece la descripción
 public void establecerDescripcionPieza(String descripcion) {
     descripcionPieza = descripcion;
 }

 // obtiene la descripción
 public String obtenerDescripcionPieza() {
     return descripcionPieza;
 }

 // establece la cantidad
 public void establecerCantidad(int cuenta) {
     cantidad = (cuenta < 0) ? 0 : cuenta; // cantidad no puede ser negativa
 }

 // obtiene la cantidad
 public int obtenerCantidad() {
     return cantidad;
 }

 // establece el precio por artículo
 public void establecerPrecioPorArticulo(double precio) {
     precioPorArticulo = (precio < 0.0) ? 0.0 : precio; // valida el precio
 }

 // obtiene el precio por artículo
 public double obtenerPrecioPorArticulo() {
     return precioPorArticulo;
 }

 // devuelve representación String de un objeto Factura
 @Override
 public String toString() {
     return String.format("%s:\n%s: %s (%s)\n%s: %d\n%s: $%.2f",
         "Factura", "Número de pieza", obtenerNumeroPieza(), obtenerDescripcionPieza(),
         "Cantidad", obtenerCantidad(), "Precio por artículo", obtenerPrecioPorArticulo());
 }

 // método requerido para realizar el contrato con la interfaz PorPagar
 @Override
 public double obtenerMontoPago() {
     return obtenerCantidad() * obtenerPrecioPorArticulo(); // calcula el costo total
 }
}
