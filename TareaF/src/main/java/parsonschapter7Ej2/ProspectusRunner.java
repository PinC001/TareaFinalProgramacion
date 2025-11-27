package parsonschapter7Ej2;

public class ProspectusRunner {
    public static void main(String[] args) {
        // create some courses
        Course course1 = new Course("Software Testing", 5, 2025);
        course1.addModule(new Module("Unit Testing", 10, "Practicum"));
        course1.addModule(new Module("Acceptance Testing", 20, "Coursework"));

        Course course2 = new Course("Data Structures", 4, 2025);
        course2.addModule(new Module("Arrays", 10, "Exam"));
        course2.addModule(new Module("Linked Lists", 15, "Coursework"));

        // create prospectus
        Prospectus prospectus = new Prospectus();

        // add courses
        prospectus.addCourse(course1);
        prospectus.addCourse(course2);

        // view courses
        prospectus.viewCourses();

        // optional: show details of each course
        for (Course c : prospectus.getCourses()) {
            System.out.println("\nCourse: " + c.getName());
            System.out.println("Modules:");
            for (int i = 0; i < c.getModuleCount(); i++) {
                Module m = c.getModules()[i];
                System.out.println("  " + m.getName() + " (" + m.getCreditPoints() + " credits, Assessment: " + m.getAssessment() + ")");
            }
            System.out.println("Total credits = " + c.getTotalCredits());
        }
    }
}
