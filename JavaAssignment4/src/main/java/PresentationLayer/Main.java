/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PresentationLayer;

import RepositoryLayer.Functionalities;
import ServiceLayer.Service;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Main {
    private static Service service = new Service();
    private static Functionalities functionalities = new Functionalities(service);
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            displayMainMenu();
            if (sc.hasNextInt()) {
                int choice = sc.nextInt();
                sc.nextLine(); 
                switch (choice) {
                    case 1 -> handleAddSubMenu();
                    case 2 -> handleListSubMenu();
                    case 3 -> handleSearchSubMenu();
                    case 4 -> handleDeleteSubMenu();
                    case 5 -> handleFilterSubMenu();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option.");
                }
            } else {
                System.out.println("Please enter a valid number.");
                sc.next(); 
            }
        }
    }

    private static void displayMainMenu() {
        System.out.println("\nStudent Management System");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Filter Student by Course");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private static void handleAddSubMenu() {
        System.out.println("\nConfirm to add a student?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.addStudentUI();
        }
    }

    private static void handleListSubMenu() {
        System.out.println("\nConfirm to list all students?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.listStudentsUI();
        }
    }

    private static void handleSearchSubMenu() {
        System.out.println("\nConfirm to search for a student?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.searchStudentUI();
        }
    }
    
    private static void handleFilterSubMenu() {
        System.out.println("\nConfirm to filter 11student by Course?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.showStudentNamesByCourseUI();
        }
    }

    private static void handleDeleteSubMenu() {
        System.out.println("\nConfirm to delete a student?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.deleteStudentUI();
        }
    }
}
    
