package parsosnchapter8Ej1;

public class Main {

	public static void main(String[] args) {
		        Course javaCourse = new Course("Java Basics", 5, 200.0, 10, 15);
		        Course anotherJavaCourse = new Course("Java Basics", 5, 200.0, 10, 15);
		        Course pythonCourse = new Course("Python Basics", 4, 180.0, 8, 12);

		        // Demostracion de toString
		        System.out.println("Java Course: " + javaCourse.toString());

		        // Demostracion de equals
		        System.out.println("¿javaCourse es igual anotherJavaCourse? " + javaCourse.equals(anotherJavaCourse));
		        System.out.println("¿javaCourse es igual pythonCourse? " + javaCourse.equals(pythonCourse));

		        // Demostracion de hashCode
		        System.out.println("HashCode de javaCourse: " + javaCourse.hashCode());
		        System.out.println("HashCode de otroJavaCourse: " + anotherJavaCourse.hashCode());
		        System.out.println("HashCode de pythonCourse: " + pythonCourse.hashCode());
		    }
		}
