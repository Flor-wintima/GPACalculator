import java.util.ArrayList;
import java.util.Scanner;

public class GPACalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("How many courses do you have? ");
        int numberOfCourses = input.nextInt();
        input.nextLine();

        ArrayList<String> courseNames = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();
        ArrayList<Character> grades = new ArrayList<>();
        ArrayList<Double> gpaPoints = new ArrayList<>();

        double totalGradePoints = 0.0;

        for (int i = 0; i < numberOfCourses; i++) {

            System.out.println("\nCourse " + (i + 1));

            System.out.print("Course Name: ");
            String courseName = input.nextLine();

            System.out.print("Mark: ");
            int mark = input.nextInt();
            input.nextLine();

            char grade;
            double points;

            if (mark >= 80) {
                grade = 'A';
                points = 4.0;
            }
            else if (mark >= 70) {
                grade = 'B';
                points = 3.0;
            }
            else if (mark >= 60) {
                grade = 'C';
                points = 2.0;
            }
            else if (mark >= 50) {
                grade = 'D';
                points = 1.0;
            }
            else {
                grade = 'F';
                points = 0.0;
            }

            courseNames.add(courseName);
            marks.add(mark);
            grades.add(grade);
            gpaPoints.add(points);

            totalGradePoints += points;
        }

        double overallGPA = totalGradePoints / numberOfCourses;


        System.out.println("                 GPA SUMMARY");

        for (int i = 0; i < courseNames.size(); i++) {

            System.out.println(
                    "Course: " + courseNames.get(i)
                            + "  Mark: " + marks.get(i)
                            + "  Grade: " + grades.get(i)

            );
        }

        System.out.println("----------------------------------------------");
        System.out.printf("Overall GPA: %.2f%n", overallGPA);

        if (overallGPA >= 3.5) {
            System.out.println("Great job!");
        }

        input.close();
    }
}