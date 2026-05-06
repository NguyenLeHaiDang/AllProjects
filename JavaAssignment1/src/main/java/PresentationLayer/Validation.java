/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PresentationLayer;

/**
 *
 * @author ADMIN
 */
import java.util.Scanner;

public class Validation {

    public static int getValidInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Error: Invalid input. Please enter a positive integer.");
            scanner.next(); 
            System.out.print(prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine(); 
        return value;
    }
}
