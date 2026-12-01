/**
## Exercise 05 — Student Marks Manager

**Concepts:** Arrays, indexing, traversal and array manipulation.

Write a program that stores the marks of five students in an array.

Your program should calculate and display:

- All five marks.
- The total marks.
- The average mark.
- The highest mark.
- The lowest mark.
 */

import java.util.Scanner;

public class ExerciseFive {

    public static int count; // instance attribute

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] marks = new int[5];

        // ExerciseFive object = new ExerciseFive();
        // System.out.println(ExerciseFive.count);

        System.out.println("Enter marks for five students");

        System.out.println("Enter first mark:");
        marks[0] = input.nextInt();

        System.out.println("Enter second mark:");
        marks[1] = input.nextInt();

        System.out.println("Enter third mark:");
        marks[2] = input.nextInt();

        System.out.println("Enter fourth mark:");
        marks[3] = input.nextInt();

        System.out.println("Enter fifth mark:");
        marks[4] = input.nextInt();

        // index++ == index = index + 1
        for (int index = 0; index < marks.length; index = index + 1) {
            System.out.println(marks[index]);
        }

        int index = 0;
        int sum = 0;
        
        while (index < marks.length) {
            sum = sum + marks[index];
            index++;
        }

        System.out.println("The sum is: " + sum);

        // average = sum / number of elements

        int average = sum / marks.length;
        System.out.println("Average: " + average);

        int maximumMark = findMax(marks);
        System.out.printf("Maximum mark: %d\n", maximumMark);

        int minimumMark = findMin(marks);
        System.out.printf("Minimum mark: %d\n", minimumMark);


    }

    // static method. we need an instance
    public static int findMax(int[] marks) { // it is not static
        int index = 0;
        int max = marks[index];
        // 78, 88, 67, 89, 77

        do {
            if(marks[index] > max) {
                max = marks[index];
            }
            index++;
        } while(index < marks.length);

        return max;
    }

    public static int findMin(int[] marks) {
        int index = 0;
        int min = marks[index];
        // 78, 88, 67, 89, 77

        do {
            if(marks[index] < min) {
                min = marks[index];
            }
            index++;
        } while(index < marks.length);

        return min;
    }
    
}
