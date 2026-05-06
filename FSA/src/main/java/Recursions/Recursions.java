/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Recursions;

/**
 *
 * @author ADMIN
 */
import java.util.Scanner;

public class Recursions {
    // Input Validation
    public static int Validate(Scanner sc, String message) {
        int value;
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) {
                value = sc.nextInt();
                if (value >= 0) {
                    return value;
                } else {
                    System.out.println("Invalid input. Please enter a non-negative integer.");
                }
            } else {
                System.out.println("Invalid input. Please enter a non-negative integer.");
                sc.next();
            }
        }
    }
    // Recursive factorial
    // factorial(n) = n * factorial(n - 1)
    // Base case: factorial(0) = 1
    public static long FactorialRecursive(int n) {
        if (n == 0) {          // Base case: stop recursion
            return 1;
        }
        return n * FactorialRecursive(n - 1); // Recursive call
    }
    // Recursive Fibonacci
    // fib(n) = fib(n - 1) + fib(n - 2)
    // Base cases: fib(0) = 0, fib(1) = 1
    public static int FibonacciRecursive(int n) {
        if (n <= 1) {          // Base case
            return n;
        }
        return FibonacciRecursive(n - 1) + FibonacciRecursive(n - 2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int FactorialInput = Validate(sc, "Enter n for factorial calculation: ");
        int FibonacciInput = Validate(sc, "Enter n for Fibonacci sequence: ");
        System.out.println("\nFactorial Calculation");
        System.out.println("Recursive result: " + FactorialRecursive(FactorialInput));
        System.out.println("\nFibonacci Calculation");
        System.out.println("Recursive result: " + FibonacciRecursive(FibonacciInput));
    }
}

