/**
 * Question 2 — The Calculator
 *
 * Write a program that accepts two numbers and performs addition, subtraction,
 * multiplication, division and modulus operations.
 *
 * Guiding questions:
 * 1. What are arithmetic operators?
 * 2. What happens when you divide two integers?
 * 3. What is type casting?
 * 4. What is operator precedence?
 * 5. What happens when the second number is zero?
 *
 * Calculator
 */
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        int num1;
        int num2;

        double num3 = 5; // 5.0, implicitly widened

        // DataType variableName = Value;
        System.out.println(num3);
        Scanner input = new Scanner(System.in);

        // Activating the keyboard
        System.out.println("Enter first number: ");
        num1 = input.nextInt();

        System.out.println("Enter second number: ");
        num2 = input.nextInt();

        int addition = num1 + num2;
        int subtraction = num1 - num2;
        int multiplication = num1 * num2;
        double division = (double) num1 / (double) num2;
        int modulus = num1 % num2;

        System.out.println("Addition: " + addition);
        System.out.printf("Addition: %d\n", addition);
        System.out.println("Subtraction: " + subtraction);
        System.out.println("Multiplication: " + multiplication);
        System.out.println("Division: " + division); // 0
        System.out.println("Modulus: " + modulus); // 4
    }
}
