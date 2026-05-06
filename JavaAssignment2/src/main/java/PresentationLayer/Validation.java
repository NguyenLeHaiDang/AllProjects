/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PresentationLayer;

import DomainLayer.Employee;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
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
    public static String getValidEmail(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String email = scanner.nextLine();
        while (!email.toLowerCase().endsWith("@gmail.com")) {
            System.out.println("Error: Invalid email format. Use @gmail.com.");
            System.out.print(prompt);
            email = scanner.nextLine();
        }
        return email;
    }
    public static int getUniqueId(Scanner scanner, String prompt, List<Employee> employeeList) {
    int id = getValidInt(scanner, prompt);
    while (true) {
        final int currentIdCheck = id;
        boolean isDuplicate = employeeList.stream()
                .anyMatch(e -> e.getId() == currentIdCheck);

        if (!isDuplicate) {
            break; 
        }

        System.out.println("Error: Employee ID " + id + " already exists. Please try again.");
        id = getValidInt(scanner, prompt); 
    }

    return id;
}
}
