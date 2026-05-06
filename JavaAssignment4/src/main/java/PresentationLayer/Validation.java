/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PresentationLayer;

import DomainLayer.Student;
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
    public static int getUniqueId(Scanner scanner, String prompt, List<Student> studentList) {
    int id = getValidInt(scanner, prompt);
    while (true) {
        final int currentIdCheck = id;
        boolean isDuplicate = studentList.stream()
                .anyMatch(e -> e.getStudentId() == currentIdCheck);
        if (!isDuplicate) {
            break; 
        }
        System.out.println("Error: Student ID " + id + " already exists. Please try again.");
        id = getValidInt(scanner, prompt); 
    }
    return id;
}
    
    public static float getValidFloat(Scanner sc, String prompt) {
        float value = -1;
        boolean isValid = false;
        while (!isValid) {
            System.out.print(prompt);
            String input = sc.nextLine();
            try {
                value = Float.parseFloat(input);
                if (value < 0 || value > 4.0) {
                    System.out.println("Error: Please enter a valid GPA between 0.0 and 4.0.");
                } else {
                    isValid = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a numeric value.");
            }
        }
        return value;
    }
}
