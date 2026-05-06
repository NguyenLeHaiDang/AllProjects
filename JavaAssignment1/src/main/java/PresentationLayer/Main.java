/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package PresentationLayer;

import ServiceLayer.Service;
import java.util.Scanner;
import RepositoryLayer.Functionalities; 

/**
 * 
 * @author ADMIN
 */
public class Main {
    private static Service service = new Service();
    private static Scanner sc = new Scanner(System.in);
    private static Functionalities functionalities = new Functionalities();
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

    private static void handleDeleteSubMenu() {
        System.out.println("\nConfirm to delete a student?");
        System.out.println("1. Yes");
        System.out.println("2. Back to Main Menu");
        if (sc.nextInt() == 1) {
            functionalities.deleteStudentUI();
        }
    }
}
/*
Demonstration of how layers interact with each other:
Presentation Layer:
The interaction begins here. The Main class displays the menu and handles the user's choice. 
When the user chooses to add a student, Main calls functionalities.addStudentUI(). 
During this process, Validation.java is called to ensure that the inputs (like ID and Age) are valid integers, preventing runtime errors.
Repository Layer:
The Functionalities class captures the validated input from the user and instantiates the Domain Model. 
It creates a new Student(id, name, age, grade). 
This is where the Domain Layer (Student.java) first enters the workflow as a data carrier.
Service Layer:
While the Functionalities class currently manages its own list, Service.java class is designed to act as the intermediary for business logic. 
It receives the Student object and passes it down to the repository. 
This follows the Single Responsibility Principle, where the Service layer handles the rules of the application.
Repository Layer:
Finally, the Repository class receives the Student object and performs the actual storage operation using students.add(student) into an ArrayList.
This list resides in the Heap memory for global access during the application's runtime.
*/