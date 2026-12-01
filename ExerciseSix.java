/*
## Exercise 06 — Reusable Calculator

**Concepts:** Methods, parameters, arguments, return types and method overloading.

Refactor Exercise 02 so that each arithmetic operation is implemented in its own method.

Your calculator should have separate methods for:

- Addition
- Subtraction
- Multiplication
- Division
- Modulus
*/

import java.util.Scanner;

public class ExerciseSix {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.println("Enter 2 numbers");

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        System.out.println(add(num1, num2));
        System.out.println(add(num1, num2, num2));
        System.out.println(sub(num1, num2));
        System.out.println(mul(num1, num2));
        System.out.println(div(num1, num2)); // 3 / 2 = 1.5
        System.out.println(mod(num1, num2)); // 3 % 2 = remainder is 1

    }

    public static int add(int x, int y) {
        return x + y;
    }
    
    // overloading. look at the signature = add(int, int)
    // overloading = compile time polymorphism
    // add(double, double)
    public static int add(double x, double y) {
        return 0;
    }

    public static int add(int x, int y, double z) {
        return x + y + (int) z;
    }

    public static int sub(int x, int y) {
        return x - y;
    }

    public static int mul(int x, int y) {
        return x * y;
    }

    public static int div(int x, int y) {
        return x / y;
    }

    public static int mod(int x, int y) {
        return x % y;
    }
}