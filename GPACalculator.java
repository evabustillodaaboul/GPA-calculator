import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * GPA Calculator: a credit-weighted GPA on a 4.0 scale.
 *
 * Compile:  javac GPACalculator.java
 * Run:      java GPACalculator
 */
public class GPACalculator {

    // Change these values if your school uses a different scale.
    private static final Map<String, Double> GRADE_POINTS = new LinkedHashMap<>();

    static {
        GRADE_POINTS.put("A+", 4.0);
        GRADE_POINTS.put("A", 4.0);
        GRADE_POINTS.put("A-", 3.7);
        GRADE_POINTS.put("B+", 3.3);
        GRADE_POINTS.put("B", 3.0);
        GRADE_POINTS.put("B-", 2.7);
        GRADE_POINTS.put("C+", 2.3);
        GRADE_POINTS.put("C", 2.0);
        GRADE_POINTS.put("C-", 1.7);
        GRADE_POINTS.put("D+", 1.3);
        GRADE_POINTS.put("D", 1.0);
        GRADE_POINTS.put("D-", 0.7);
        GRADE_POINTS.put("F", 0.0);
    }

    /** One course the user entered. */
    private static class Course {
        final String name;
        final double credits;
        final String grade;

        Course(String name, double credits, String grade) {
            this.name = name;
            this.credits = credits;
            this.grade = grade;
        }
    }

    /**
     * Returns the credit-weighted GPA, or -1 if there are no credits to average.
     */
    static double calculateGpa(List<Course> courses) {
        double totalPoints = 0.0;
        double totalCredits = 0.0;
        for (Course c : courses) {
            totalPoints += GRADE_POINTS.get(c.grade) * c.credits;
            totalCredits += c.credits;
        }
        if (totalCredits == 0) {
            return -1;
        }
        return totalPoints / totalCredits;
    }

    /** Keeps asking until the user types a positive number of credit hours. */
    private static double askCredits(Scanner in) {
        while (true) {
            System.out.print("  Credit hours: ");
            String raw = in.nextLine().trim();
            try {
                double credits = Double.parseDouble(raw);
                if (credits <= 0) {
                    System.out.println("  Credit hours must be greater than 0.");
                    continue;
                }
                return credits;
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a number, like 3 or 4.");
            }
        }
    }

    /** Keeps asking until the user types a valid letter grade. */
    private static String askGrade(Scanner in) {
        while (true) {
            System.out.print("  Letter grade (e.g. A, B+, C-): ");
            String grade = in.nextLine().trim().toUpperCase();
            if (GRADE_POINTS.containsKey(grade)) {
                return grade;
            }
            System.out.println("  Not a valid grade. Options: "
                    + String.join(", ", GRADE_POINTS.keySet()));
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<Course> courses = new ArrayList<>();

        System.out.println("GPA Calculator");
        System.out.println("Enter each course. Type 'done' as the course name when finished.\n");

        while (true) {
            System.out.print("Course name: ");
            String name = in.nextLine().trim();
            if (name.equalsIgnoreCase("done")) {
                break;
            }
            if (name.isEmpty()) {
                System.out.println("  Please type a course name (or 'done').");
                continue;
            }
            double credits = askCredits(in);
            String grade = askGrade(in);
            courses.add(new Course(name, credits, grade));
            System.out.println();
        }

        double gpa = calculateGpa(courses);
        if (gpa < 0) {
            System.out.println("No courses entered, so there is no GPA to calculate.");
            return;
        }

        double totalCredits = 0;
        System.out.println("\n--- Summary ---");
        for (Course c : courses) {
            System.out.println(c.name + ": " + c.credits + " credits, grade " + c.grade);
            totalCredits += c.credits;
        }
        System.out.println("Total credits: " + totalCredits);
        System.out.printf("GPA: %.2f%n", gpa);
    }
}
