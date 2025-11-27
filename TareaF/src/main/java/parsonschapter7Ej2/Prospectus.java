package parsonschapter7Ej2;

import java.util.ArrayList;

public class Prospectus {
    // aggregation of many courses
    private ArrayList<Course> courses;

    public Prospectus() {
        courses = new ArrayList<>();
    }

    // add a course to the prospectus
    public void addCourse(Course course) {
        courses.add(course);
    }

    // view all courses
    public void viewCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses in the prospectus.");
        } else {
            System.out.println("Prospectus contains the following courses:");
            for (Course c : courses) {
                System.out.println("- " + c.getName() + " (Total credits: " + c.getTotalCredits() + ")");
            }
        }
    }

    // getter for courses if needed
    public ArrayList<Course> getCourses() {
        return courses;
    }
}
