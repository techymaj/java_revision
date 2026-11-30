/**
 * Part 1: Java fundamentals
 * Level 1
 * Variables, data types and operators
 *
 * Question 1 — Student Information
 *
 * Write a Java program that stores and displays the following information about a student:
 * - Full name
 * - Age
 * - Registration number
 * - Course
 * - Current CGPA
 *
 * Variables
 */
public class Variables {

    public static void main(String[] args) {
        // DataType variableName = Value;
        // STORE
        String fullName = "Majaliwa Wilfried";
        int age = 32;
        String registrationNumber = "26/E/32173/PSA";
        String course = "Computer Science";
        double cgpa = 5.0;

        // DISPLAY
        System.out.print(fullName + "\n"); // ln = \n
        System.out.println(age);
        System.out.println(registrationNumber);
        System.out.println(course);
        System.out.println(cgpa);
    }
}
