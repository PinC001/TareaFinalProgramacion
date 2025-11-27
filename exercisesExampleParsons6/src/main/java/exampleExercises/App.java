package exampleExercises;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Course javaCourse = new Course();
    	javaCourse.setName("Java");
    	javaCourse.setNumberOfDays(3);
    	javaCourse.setPricePerPerson(1000.0);
        System.out.println(javaCourse.getName() + 
        		" course lasts " + javaCourse.getNumberOfDays() + 
        		" days and costs " + javaCourse.getPricePerPerson());
        Die die1 = new Die();
        Die die2 = new Die();
        int diceTotal = die1.roll() + die2.roll();
        System.out.println("Total of 2 dice is :" + diceTotal);
    }
}
