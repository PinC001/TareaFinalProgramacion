package parsonschapter6Ej8;

public class CourseTest {

	public static void main(String[] args) {
		 // Prueba de primer constructor
		var course1 = new Course("Matematicas", 10, 25, 20);
		course1.printCourseInfo();
        System.out.println();
        System.out.println("Training company: " + Course.TRAINING_COMPANY);
        
        //Prueba del segundo constructor con maximunParticipants
        var course2 = new Course("Ciencias", 10, 25, 30);
        course2.printCourseInfo();
        System.out.println();
        System.out.println("Training company: " + Course.TRAINING_COMPANY);
        
        System.out.println("Actualizando numero maximo de participantes ");
        course2.setMaximumParticipants(40);
        course2.printCourseInfo();
        System.out.println();
        
        //Var para la variable local
        var discounted = course2.discountedpricePerPerson(5);
        System.out.println("Costo con descuento por persona: " + discounted);
        System.out.println("Training company: " + Course.TRAINING_COMPANY);
        
        var flatCost = Course.flatRateCostPerHead(1000.0, 10);
        System.out.println("Flat rate cost per head (1000 / 10): " + flatCost);
        System.out.println();
	}
}
