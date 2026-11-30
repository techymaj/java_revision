/**
 * Question 3 — Student Grading System

Write a program that accepts a student's mark and determines their grade.
 */

import java.util.Scanner;

public class Grading {

    public static void main(String[] args) {

        
        Scanner input = new Scanner(System.in);
        int[] marks = new int[3];
        
        System.out.println("Enter 3 marks");

        System.out.println("Enter first mark");
        marks[0] = input.nextInt();

        System.out.println("Enter second mark");
        marks[1] = input.nextInt();

        System.out.println("Enter third mark");
        marks[2] = input.nextInt();

        // Grading object = new Grading(); // creating an Object/instance

        for (int index = 0; index < marks.length; index++ ) {
            gradeMe(marks[index]);
        }
    }

    // static method
    public static void gradeMe(int mark) { // static 
        if (mark > 79) {
            System.out.println(mark + " is an A");
        } else if (mark > 74) {
            System.out.println(mark + " is a B");
        } else if (mark > 69) {
            System.out.println(mark + " is " + "a C");
        } else if (mark > 59) {
            System.out.println(mark + " is " + "a D");
        } else if (mark > 49) {
            System.out.println(mark + " is " + "an E");
        } else if (mark < 50) {
            System.out.println(mark + " is " + "an F");
        }
    }
}