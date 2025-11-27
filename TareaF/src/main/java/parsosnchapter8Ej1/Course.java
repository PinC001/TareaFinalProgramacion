package parsosnchapter8Ej1;

import java.util.Objects;

public class Course {
	
	private String name;
	private int numberOfDays;
	private double pricePerPerson;
	private int participants;
	private int maximumParticipants;
	public static final String TRAINING_COMPANY = "TechSkills Training";
	
	
	//Constructor default
	public Course() {
		this.name = "";
		this.numberOfDays = 0;
		this.pricePerPerson = 0;
		this.participants = 0;
		this.maximumParticipants = 0;
	}
	
	//Constructor sin maximumParticipants
	public Course(String name, int numberOfDays, double pricePerPerson, 
			int participants) {
		this.name = name;
		this.numberOfDays = numberOfDays;
		this.pricePerPerson = pricePerPerson;
		this.participants = participants;
		this.maximumParticipants = participants; //Siempre sera valido porque es participants
	}
	
	//Constructor con maximumParticipants
	public Course(String name, int numberOfDays, double pricePerPerson, 
			int participants, int maximumParticipants) {
		this.name = name;
		this.numberOfDays = numberOfDays;
		this.pricePerPerson = pricePerPerson;
		this.participants = participants;
		setMaximumParticipants(maximumParticipants);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNumberOfDays() {
		return numberOfDays;
	}

	public void setNumberOfDays(int numberOfDays) {
		this.numberOfDays = numberOfDays;
	}

	public double getPricePerPerson() {
		return pricePerPerson;
	}

	public void setPricePerPerson(double pricePerPerson) {
		this.pricePerPerson = pricePerPerson;
	}

	public int getParticipants() {
		return participants;
	}

	public void setParticipants(int participants) {
		if (participants <= maximumParticipants) {
            this.participants = participants;
		} else {
			System.out.println("Número de participantes excedido");
		}
	}

	public int getMaximumParticipants() {
		return maximumParticipants;
	}

	public void setMaximumParticipants(int maximumParticipants) {
		if (maximumParticipants < this.participants) {
			System.out.println("Número maximo de participantes "
					+ "no puede ser menor que el numero de participantes");
		}
		this.maximumParticipants = maximumParticipants;
	}
	
	public double discountedpricePerPerson(int percentDiscount) {
	    if (percentDiscount < 0 || percentDiscount > 100) {
	    	System.out.println("El descuento debe ser de 0-100");
	    }
	    double discountAmount = pricePerPerson * percentDiscount / 100.0;
        return pricePerPerson - discountAmount;
	}
	
	public static double flatRateCostPerHead(double flatRate, int numberOfParticipants) {
	    if (numberOfParticipants <= 0) {
	        System.out.println("El numero de participantes debe ser mayor que 0");
	    }
	    return flatRate / numberOfParticipants;
	}
	
		   public void printCourseInfo() {
		        System.out.println("Curso: " + name);
		        System.out.println("Numero de dias: " + numberOfDays);
		        System.out.println("Precio por persona: " + pricePerPerson);
		        System.out.println("Participantes: " + participants + "/" + maximumParticipants);
	}

		   @Override
		    public String toString() {
		        return "Course{" +
		                "name='" + name + '\'' +
		                ", numberOfDays=" + numberOfDays +
		                ", pricePerPerson=" + pricePerPerson +
		                ", participants=" + participants +
		                ", maximumParticipants=" + maximumParticipants +
		                '}';
		   }
		   @Override
		    public boolean equals(Object o) {
		        if (this == o) return true;
		        if (o == null || getClass() != o.getClass()) return false;
		        Course course = (Course) o;
		        return numberOfDays == course.numberOfDays &&
		                Double.compare(course.pricePerPerson, pricePerPerson) == 0 &&
		                participants == course.participants &&
		                maximumParticipants == course.maximumParticipants &&
		                Objects.equals(name, course.name);
		    }
		   @Override
		    public int hashCode() {
		        return Objects.hash(name, numberOfDays, pricePerPerson, participants, maximumParticipants);
		   } 
}
