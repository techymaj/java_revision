/**
 * Question 4 — Multiplication Table
 *
 * Write a program that accepts an integer and generates its multiplication table
 * from 1 to 12.
 *
 * MultiplicationTable
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");

        String numberString = input.nextLine(); // 2, f

        int number = 0;

        try {
            number = Integer.parseInt(numberString); // int, boolean, double, wrapper classes
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("I cannot convert that!");
        }

        for (int i = 1; i < 13; i++) {
            int product = i * number;
            System.out.println(number + " * " + i + " = " + product);
        }
    }
}
