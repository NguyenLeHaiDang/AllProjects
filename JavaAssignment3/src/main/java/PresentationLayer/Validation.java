/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PresentationLayer;

import DomainLayer.Book;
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
    public static int getUniqueId(Scanner scanner, String prompt, List<Book> bookList) {
    int id = getValidInt(scanner, prompt);
    while (true) {
        final int currentIdCheck = id;
        boolean isDuplicate = bookList.stream()
                .anyMatch(e -> e.getId() == currentIdCheck);
        if (!isDuplicate) {
            break; 
        }
        System.out.println("Error: Book ID " + id + " already exists. Please try again.");
        id = getValidInt(scanner, prompt); 
    }
    return id;
}
}
